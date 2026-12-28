package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class RunningClipperStatus extends BaseClipperStatus {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: b */
    public final boolean mo8272b() {
        return false;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: f */
    public final int mo8276f() {
        return 3;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: g */
    public final String mo8277g() {
        return "RunningClipperStatus";
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: h */
    public final boolean mo8278h() {
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: i */
    public final boolean mo8279i() {
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: j */
    public final int mo8280j() {
        Log.d("RunningClipperStatus", "Touch is down but ImageClipper is still running!");
        return 1;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: k */
    public final boolean mo8281k() {
        Log.d("RunningClipperStatus", "Touch is moved but ImageClipper is still running!");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: n */
    public final boolean mo8284n() {
        Log.d("RunningClipperStatus", "Touch is up, but ImageClipper will be done!");
        return true;
    }
}
