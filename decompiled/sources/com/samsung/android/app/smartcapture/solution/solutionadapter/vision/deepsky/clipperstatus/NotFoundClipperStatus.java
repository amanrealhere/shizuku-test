package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus;

import android.util.Log;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: loaded from: classes.dex */
public class NotFoundClipperStatus extends BaseClipperStatus {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: f */
    public final int mo8276f() {
        return 4;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: g */
    public final String mo8277g() {
        return "NotFoundClipperStatus";
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: i */
    public final boolean mo8279i() {
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: l */
    public final boolean mo8282l() {
        Log.d("NotFoundClipperStatus", "Image Clipper result was not found.");
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus
    /* JADX INFO: renamed from: o */
    public final boolean mo8285o(int i11, boolean z9) {
        int i12 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        return (i12 == 3 || i12 == 1) && z9;
    }
}
