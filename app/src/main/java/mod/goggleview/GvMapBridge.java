package mod.goggleview;
public final class GvMapBridge {

    public GvMapBridge()
    {
        return;
    }

    public void fs(boolean p1)
    {
        if (!p1) {
            mod.goggleview.RepPop.closeAll();
        }
        mod.goggleview.GvMap.setFs(p1);
        return;
    }

    public boolean hasClip()
    {
        return mod.goggleview.GvRec.has();
    }

    public boolean live()
    {
        int v0_0 = mod.goggleview.GvRec.live();
        if (v0_0 != 0) {
            v0_0 = (mod.goggleview.GvRec.pin ^ 1);
        }
        return v0_0;
    }

    public String loadMap()
    {
        return mod.goggleview.GvMap.loadMap();
    }

    public String pbfRead(String p2, long p3, int p5)
    {
        return mod.goggleview.PbfFs.read(p2, p3, p5);
    }

    public long pbfSize(String p3)
    {
        return mod.goggleview.PbfFs.size(p3);
    }

    public String phone()
    {
        return mod.goggleview.PhoneLoc.snapshot();
    }

    public String pos()
    {
        return mod.goggleview.DumlProbe.snapshot();
    }

    public void replay()
    {
        mod.goggleview.GvRec.replay();
        return;
    }

    public void saveMap(String p1)
    {
        mod.goggleview.GvMap.saveMap(p1);
        return;
    }

    public void unpin()
    {
        mod.goggleview.GvRec.unpin();
        return;
    }

    public void unsave()
    {
        mod.goggleview.GvMap.unsave();
        return;
    }
}
