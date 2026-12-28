package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

import android.util.Log;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: loaded from: classes.dex */
public class PrepareClipperStatus extends BaseClipperStatus {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: a */
    public final boolean mo8271a() {
        Log.d("PrepareClipperStatus", "Release Image Clipper is prepared");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: c */
    public final boolean mo8273c() {
        Log.d("PrepareClipperStatus", "Need to start Long Press");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: e */
    public final boolean mo8275e(boolean z9) {
        if (!z9) {
            return false;
        }
        Log.d("PrepareClipperStatus", "Touch event was out of touch slop area, then image clipper is canceled now");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: f */
    public final int mo8276f() {
        return 1;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: g */
    public final String mo8277g() {
        return "PrepareClipperStatus";
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: i */
    public final boolean mo8279i() {
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: m */
    public final int mo8283m() {
        return 1;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: o */
    public final boolean mo8285o(int i11, boolean z9) {
        return (i11 & ScoverState.TYPE_NFC_SMART_COVER) == 0;
    }
}
