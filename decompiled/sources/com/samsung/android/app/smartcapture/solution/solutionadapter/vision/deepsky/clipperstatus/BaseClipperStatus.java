package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseClipperStatus {
    /* JADX INFO: renamed from: a */
    public boolean mo8271a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo8272b() {
        Log.d(mo8277g(), "Because View's status isn't set for Clipper, so Image Clipper is not working now.");
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo8273c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public CancelledClipperStatus mo8274d() {
        Log.d(mo8277g(), "Touch event is moved, then, Cancelled Image Clipper");
        return new CancelledClipperStatus();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo8275e(boolean z9) {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo8276f();

    /* JADX INFO: renamed from: g */
    public abstract String mo8277g();

    /* JADX INFO: renamed from: h */
    public boolean mo8278h() {
        return this instanceof NotFoundClipperStatus;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo8279i();

    /* JADX INFO: renamed from: j */
    public int mo8280j() {
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo8281k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo8282l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public int mo8283m() {
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo8284n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo8285o(int i11, boolean z9) {
        return this instanceof CancelledClipperStatus;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo8286p() {
        return this instanceof DoneClipperStatus;
    }
}
