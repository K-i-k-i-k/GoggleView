package org.opengoggleviewer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.app.AlertDialog;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.os.Environment;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;

import java.util.Locale;

public class MainActivity extends Activity implements SurfaceHolder.Callback {
    private static final String ACTION_PERMISSION = "org.opengoggleviewer.USB_PERMISSION";

    private final Handler ui = new Handler(Looper.getMainLooper());
    private UsbManager usb;
    private SurfaceView surfaceView;
    private TextView statusView;
    private VideoDecoder decoder;
    private VideoSource source;
    private final Mp4Recorder recorder = new Mp4Recorder();
    private SharedPreferences prefs;
    private Button recButton, modeButton;
    private long lastStatsMs;
    private long bytesWindow;
    private boolean receiversRegistered;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override public void onReceive(Context c, Intent i) {
            String action = i.getAction();
            if (ACTION_PERMISSION.equals(action)) {
                if (i.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)) {
                    connect();
                } else {
                    setStatus("USB permission denied");
                }
            } else if (UsbManager.ACTION_USB_ACCESSORY_DETACHED.equals(action)) {
                disconnect();
                setStatus("Accessory detached - waiting for goggles");
            }
        }
    };

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        usb = (UsbManager) getSystemService(Context.USB_SERVICE);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);
        surfaceView = new SurfaceView(this);
        surfaceView.getHolder().setFormat(PixelFormat.TRANSLUCENT);
        surfaceView.getHolder().addCallback(this);
        root.addView(surfaceView, new FrameLayout.LayoutParams(-1, -1));
        statusView = new TextView(this);
        statusView.setTextColor(Color.WHITE);
        statusView.setBackgroundColor(0x66000000);
        statusView.setPadding(24, 12, 24, 12);
        statusView.setTextSize(13);
        root.addView(statusView, new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.START));
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        recButton = new Button(this);
        recButton.setOnClickListener(v -> toggleRecording());
        modeButton = new Button(this);
        modeButton.setOnClickListener(v -> chooseSource());
        bar.addView(modeButton);
        bar.addView(recButton);
        root.addView(bar, new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.END));
        prefs = getSharedPreferences("settings", MODE_PRIVATE);
        refreshButtons();
        setContentView(root);

        decoder = new VideoDecoder(msg -> setStatus(msg));
        setStatus("Connect the goggles with a USB cable");
    }

    @Override protected void onResume() {
        super.onResume();
        hideSystemBars();
        IntentFilter f = new IntentFilter(ACTION_PERMISSION);
        f.addAction(UsbManager.ACTION_USB_ACCESSORY_DETACHED);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(receiver, f, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(receiver, f);
        }
        receiversRegistered = true;
        if (source == null) startSource();
    }

    @Override protected void onPause() {
        super.onPause();
        if (receiversRegistered) {
            unregisterReceiver(receiver);
            receiversRegistered = false;
        }
        disconnect();
        stopRecording();
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        decoder.release();
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (source == null) startSource();
    }

    private void hideSystemBars() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }

    @SuppressWarnings("deprecation")
    private UsbAccessory firstAccessory() {
        UsbAccessory fromIntent = getIntent() == null ? null
                : getIntent().getParcelableExtra(UsbManager.EXTRA_ACCESSORY);
        if (fromIntent != null) return fromIntent;
        UsbAccessory[] list = usb.getAccessoryList();
        return (list == null || list.length == 0) ? null : list[0];
    }

    private void findAndRequest() {
        UsbAccessory acc = firstAccessory();
        if (acc == null) {
            setStatus("Connect the goggles with a USB cable");
            return;
        }
        if (usb.hasPermission(acc)) {
            connect();
        } else {
            int flags = Build.VERSION.SDK_INT >= 31 ? PendingIntent.FLAG_MUTABLE : 0;
            Intent i = new Intent(ACTION_PERMISSION).setPackage(getPackageName());
            usb.requestPermission(acc, PendingIntent.getBroadcast(this, 0, i, flags));
            setStatus("Allow USB access to continue");
        }
    }

    private boolean networkMode() { return "net".equals(prefs.getString("mode", "usb")); }

    private void startSource() {
        if (networkMode()) connectNetwork(); else findAndRequest();
    }

    private SourceListener makeListener(final VideoSource[] self) {
        lastStatsMs = System.currentTimeMillis();
        bytesWindow = 0;
        return new SourceListener() {
            @Override public void onStatus(String m) { setStatus(m); }
            @Override public void onVideo(byte[] b, int o, int l) {
                decoder.onVideo(b, o, l);
                recorder.onVideo(b, o, l);
                long now = System.currentTimeMillis();
                bytesWindow += l;
                if (now - lastStatsMs >= 2000) {
                    double mbps = bytesWindow * 8.0 / ((now - lastStatsMs) * 1000.0);
                    setStatus(String.format(Locale.US, "%s  %.1f Mbit/s  dropped %d",
                            recorder.isRecording() ? "REC" : "LIVE", mbps, decoder.dropped()));
                    lastStatsMs = now;
                    bytesWindow = 0;
                }
            }
            @Override public void onClosed() { ui.post(() -> { if (source == self[0]) source = null; }); }
        };
    }

    private void connectNetwork() {
        if (source != null) return;
        String host = prefs.getString("host", "192.168.1.2");
        int port = prefs.getInt("port", 9100);
        final VideoSource[] self = new VideoSource[1];
        source = self[0] = new TcpSource(host, port, makeListener(self));
        source.start();
    }

    private void connect() {
        if (source != null) return;
        UsbAccessory acc = firstAccessory();
        if (acc == null) return;
        final VideoSource[] self = new VideoSource[1];
        source = self[0] = new UsbAccessorySource(usb, acc, makeListener(self));
        source.start();
    }

    private void chooseSource() {
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(prefs.getString("host", "192.168.1.2") + ":" + prefs.getInt("port", 9100));
        new AlertDialog.Builder(this)
                .setTitle("Video source")
                .setMessage("USB: goggles connected by cable.\nNetwork: H.264 over TCP, as host:port.")
                .setView(input)
                .setPositiveButton("Use network", (d, w) -> {
                    String t = input.getText().toString().trim();
                    int i = t.lastIndexOf(':');
                    try {
                        String host = i > 0 ? t.substring(0, i) : t;
                        int port = i > 0 ? Integer.parseInt(t.substring(i + 1)) : 9100;
                        prefs.edit().putString("mode", "net").putString("host", host).putInt("port", port).apply();
                    } catch (NumberFormatException e) {
                        setStatus("Invalid address");
                        return;
                    }
                    switchSource();
                })
                .setNeutralButton("Use USB", (d, w) -> {
                    prefs.edit().putString("mode", "usb").apply();
                    switchSource();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void switchSource() {
        disconnect();
        refreshButtons();
        startSource();
    }

    private void refreshButtons() {
        modeButton.setText(networkMode() ? "NET" : "USB");
        recButton.setText(recorder.isRecording() ? "STOP" : "REC");
    }

    private void toggleRecording() {
        if (recorder.isRecording()) {
            stopRecording();
        } else {
            File dir = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
            if (dir == null) { setStatus("No storage available"); return; }
            //noinspection ResultOfMethodCallIgnored
            dir.mkdirs();
            String name = "OpenGoggleViewer_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".mp4";
            recorder.start(new File(dir, name));
            setStatus("Recording armed, waiting for a keyframe -> " + name);
        }
        refreshButtons();
    }

    private void stopRecording() {
        if (!recorder.isRecording()) return;
        File f = recorder.stop();
        setStatus(f != null ? "Saved " + f.getAbsolutePath() : "Nothing recorded");
        if (recButton != null) refreshButtons();
    }

    private void disconnect() {
        if (source != null) {
            source.stop();
            source = null;
        }
    }

    private void setStatus(String msg) {
        ui.post(() -> statusView.setText(msg));
    }

    @Override public void surfaceCreated(SurfaceHolder h) { decoder.setSurface(h.getSurface()); }
    @Override public void surfaceChanged(SurfaceHolder h, int f, int w, int hh) { }
    @Override public void surfaceDestroyed(SurfaceHolder h) { decoder.setSurface(null); }
}
