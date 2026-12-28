package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.magnifier.PreventMagnifierController;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;

/* JADX INFO: loaded from: classes.dex */
public class OvalResizableCropView extends ResizableCropView {
    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: c */
    public final void mo7756c(Canvas canvas) {
        Rect rect = this.f16267d;
        RectF rectF = new RectF(rect.left, rect.top, rect.right, rect.bottom);
        Path path = new Path();
        path.reset();
        path.addOval(rectF, Path.Direction.CW);
        canvas.save();
        canvas.clipOutPath(path);
        canvas.drawColor(this.f16273k2);
        canvas.clipRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()));
        canvas.restore();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: f */
    public final void mo7757f(Context context) {
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f16264M = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: h */
    public final void mo7780h() {
        this.f16146c = new PreventMagnifierController(getContext());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.f16267d;
        canvas.drawOval(new RectF(rect.left, rect.top, rect.right, rect.bottom), this.f16266V1);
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
