package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CancelledClipperStatus extends BaseClipperStatus {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: a */
    public final boolean mo8271a() {
        Log.d("CancelledClipperStatus", "Release Image Clipper is cancelled. and send stored touch event");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: d */
    public final CancelledClipperStatus mo8274d() {
        return this;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: f */
    public final int mo8276f() {
        return 2;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: g */
    public final String mo8277g() {
        return "CancelledClipperStatus";
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: i */
    public final boolean mo8279i() {
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: m */
    public final int mo8283m() {
        return 2;
    }
}
