# USB link

## Identifiers
- Vendor ID `11427` (`0x2CA3`, DJI).
- `usb_device_filter.xml` matches product ID `4128` (`0x1020`); the service
  also holds a constant `GOGGLES_PID = 32` (`0x20`). Both appear in the app;
  which one a given goggles firmware enumerates with was not verified.
- The goggles must be set to the **"PC Sim"** source on-device; the app's
  status text says "Goggles reachable at PC Sim (<mac>)".

## Network layer
The app does not use Android's USB tethering. `RndisLink` talks RNDIS over
the CDC data interface's bulk-in/bulk-out endpoints (`RndisInterfaces.find`
locates control + data interfaces and the bulk pair).

| Item | Value |
|---|---|
| Host IP | `192.168.60.1` |
| Goggles IP | `192.168.60.2` |
| Host MAC | `02:44:4A:49:00:01` (locally administered) |
| Resolution | App sends ARP requests every 500 ms (up to 120 tries) until the goggles' MAC is learned from an ARP or IPv4 packet |
| ARP replies | The app answers ARP requests aimed at `192.168.60.1` |

IPv4 (`0x0800`) frames are handed to `UserTcpStack.onIpPacket`; `UserTcpSocket`
implements a TCP client in user space, so no root or VpnService is needed.
Default stream endpoint stored in prefs: `192.168.60.2:9100`
(connect timeout 3 s via `UsbNet.connect`).

## Lifecycle
- `ACTION_START` / `ACTION_STOP` intents drive the foreground service.
- A runtime USB-permission broadcast (`app.gogglesstream.USB_PERMISSION`) is
  requested; the service shuts down on device detach.
