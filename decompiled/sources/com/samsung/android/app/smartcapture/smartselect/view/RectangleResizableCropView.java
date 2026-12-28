package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.Context;
import android.graphics.Canvas;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;

/* JADX INFO: loaded from: classes.dex */
public class RectangleResizableCropView extends ResizableCropView {
    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: f */
    public final void mo7757f(Context context) {
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f16264M = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: j */
    public final void mo7760j() {
        super.mo7760j();
        addView(this.f16146c.f13216a, -1, -1);
        this.f16146c.mo6524e();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mo7756c(canvas);
        m7786e(canvas);
        m7785d(canvas);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: p */
    public final void mo7781p() {
        SmartCaptureSamsungAnalyticsUtils.m6195a("304", "3041");
        SmartCaptureSamsungAnalyticsUtils.m6196b("304", "3042", DeviceUtils.m6277B(getContext()).getPackageName());
    }
}
