package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class RectanglePreviewActivity extends ShapePreviewActivity {
    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: C */
    public final void mo7683C(Canvas canvas, RectF rectF, Path path) {
        if (this.f15917O2) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            return;
        }
        this.f16059q3.reset();
        this.f16059q3.addRect(rectF, Path.Direction.CW);
        canvas.clipPath(this.f16059q3, Region.Op.DIFFERENCE);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: R */
    public final boolean mo7707R() {
        return ImageUtils.m6478o(this.f15934a);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: c0 */
    public final void mo7685c0() {
        Rect rect = this.f15937c;
        if (this.f15900A2) {
            int iM6340t = rect.left;
            if (DeviceUtils.m6287L(this.f15934a) && !DeviceUtils.m6294S(this.f15934a)) {
                iM6340t -= DeviceUtils.m6340t(this.f15934a);
            }
            this.f16047e3.setX(iM6340t);
            this.f16047e3.setY(rect.top);
        } else {
            Rect rectM6285J = DeviceUtils.m6285J(this, false);
            int iWidth = (rectM6285J.width() - this.f15937c.width()) / 2;
            int iHeight = (rectM6285J.height() - this.f15937c.height()) / 2;
            this.f16047e3.setX(iWidth);
            this.f16047e3.setY(iHeight);
        }
        Log.m6501a("RectanglePreviewActivity", "startPreviewCreateAnimation : adjustedCropRect =" + rect);
        this.f16047e3.setVisibility(0);
        this.f16052j3 = this.f16047e3.m7712e(this, this.f15937c.width(), this.f15937c.height(), this.f15929X2, this.f15938d);
        m7736b0();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: d */
    public final void mo7670d() {
        Log.m6501a("RectanglePreviewActivity", "drawOnSmartClipData()");
        m7723L("rectangle");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: d0 */
    public final void mo7686d0(String str) {
        super.mo7686d0("Rectangle");
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Log.m6501a("RectanglePreviewActivity", "onBackPressed()");
        m7729T(1, 0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity, com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == R.id.smart_select_preview_auto_shape_button) {
            if (m7692j()) {
                m7717F(1, 0);
                if (this.f15917O2) {
                    Log.m6502b("RectanglePreviewActivity", "Auto shape - duplicate execution");
                    return;
                } else {
                    this.f16034J3 = 2;
                    m7728S();
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.autoSelectBackBtn) {
            Log.m6501a("RectanglePreviewActivity", "auto select, back key pressed");
            m7717F(1, 0);
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3056");
        } else if (id2 == R.id.autoSelectDoneBtn) {
            Log.m6501a("RectanglePreviewActivity", "setImageAfterAutoSelect()");
            if (this.f16036L3) {
                m7717F(1, 0);
            } else {
                this.f16034J3 = 1;
                this.f16039O3 = "image/png";
                super.m7733X();
            }
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3057");
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.m6501a("RectanglePreviewActivity", "onCreate()");
        super.onCreate(bundle);
        if (isFinishing()) {
            Log.m6501a("RectanglePreviewActivity", "finish called from PreviewActivity");
        } else {
            this.f16039O3 = ImageUtils.m6478o(this.f15934a) ? "image/png" : "image/jpeg";
            m7727Q();
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: t */
    public final void mo7680t() {
        if (this.f15953s2 && this.f15917O2) {
            this.f15909I2 = "305";
        } else {
            this.f15909I2 = "303";
        }
        SmartCaptureSamsungAnalyticsUtils.m6200f(this.f15909I2);
    }
}
