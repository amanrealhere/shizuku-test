package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

/* JADX INFO: loaded from: classes.dex */
public class ClipperStatusFactory {
    /* JADX INFO: renamed from: a */
    public static BaseClipperStatus m8287a(int i11) {
        switch (i11) {
            case 0:
                return new IdleClipperStatus();
            case 1:
                return new PrepareClipperStatus();
            case 2:
                return new CancelledClipperStatus();
            case 3:
                return new RunningClipperStatus();
            case 4:
                return new NotFoundClipperStatus();
            case 5:
                return new SelectedClipperStatus();
            case 6:
                return new DoneClipperStatus();
            default:
                return new UnsupportedClipperStatus();
        }
    }
}
