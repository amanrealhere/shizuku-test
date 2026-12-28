package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class LassoPreviewActivity extends ShapePreviewActivity {
    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: C */
    public final void mo7683C(Canvas canvas, RectF rectF, Path path) {
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: O */
    public final PointF mo7684O(int i11, int i12, float f11, Point point) {
        float f12;
        int iM6735a = 0;
        this.f16047e3.measure(0, 0);
        float measuredWidth = this.f16047e3.getMeasuredWidth() * f11;
        float f13 = 12.0f * f11;
        float f14 = 6.0f * f11;
        if (this.f15917O2) {
            f14 = 3.0f * f11;
            f12 = f14;
        } else {
            f12 = 0.0f;
        }
        if (NavigationBarUtils.m6737c(this.f15934a) && !NavigationBarUtils.m6739e(this.f15934a) && DeviceUtils.m6316h(this.f15934a) == 8 && NavigationBarUtils.m6736b(this.f15934a) == 1) {
            iM6735a = NavigationBarUtils.m6735a(this.f15934a);
        }
        return new PointF(((((point.x - i12) - measuredWidth) + f14) - f13) + iM6735a, (i11 - f12) + f13);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: c0 */
    public final void mo7685c0() {
        Rect rect = this.f15937c;
        int iM6340t = rect.left + 12;
        if (this.f15900A2 && DeviceUtils.m6287L(this.f15934a) && !DeviceUtils.m6294S(this.f15934a)) {
            iM6340t -= DeviceUtils.m6340t(this.f15934a);
        }
        this.f16047e3.setX(iM6340t);
        this.f16047e3.setY(rect.top + 12);
        Log.m6501a("LassoPreviewActivity", "startPreviewCreateAnimation : adjustedCropRect =" + rect);
        this.f16047e3.setVisibility(0);
        Bitmap bitmap = this.f16068z3;
        if (bitmap == null) {
            Log.m6501a("LassoPreviewActivity", "mOriginalBitmap is null.");
        } else {
            this.f16052j3 = this.f16047e3.m7712e(this, bitmap.getWidth() - 6, this.f16068z3.getHeight() - 6, this.f15929X2, this.f15938d);
            m7736b0();
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: d */
    public final void mo7670d() {
        Log.m6501a("LassoPreviewActivity", "drawOnSmartClipData()");
        m7723L("lasso");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: d0 */
    public final void mo7686d0(String str) {
        super.mo7686d0("Lasso");
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Log.m6501a("LassoPreviewActivity", "onBackPressed()");
        m7729T(0, 0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity, com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == R.id.smart_select_preview_auto_shape_button) {
            if (m7692j()) {
                m7717F(0, 0);
                if (this.f15917O2) {
                    Log.m6502b("LassoPreviewActivity", "Auto shape - duplicate execution");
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
            Log.m6501a("LassoPreviewActivity", "auto select, back key pressed");
            m7717F(0, 0);
            this.f15944k2.setVisibility(0);
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3056");
            return;
        }
        if (id2 == R.id.autoSelectDoneBtn) {
            Log.m6501a("LassoPreviewActivity", "setImageAfterAutoSelect()");
            if (this.f16036L3) {
                m7717F(0, 0);
            } else {
                this.f16034J3 = 0;
                super.m7733X();
            }
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3057");
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.m6501a("LassoPreviewActivity", "onCreate()");
        super.onCreate(bundle);
        if (isFinishing()) {
            Log.m6501a("LassoPreviewActivity", "finish called from PreviewActivity");
        } else {
            m7727Q();
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: t */
    public final void mo7680t() {
        if (this.f15917O2) {
            this.f15909I2 = "305";
        } else {
            this.f15909I2 = "303";
        }
        SmartCaptureSamsungAnalyticsUtils.m6200f(this.f15909I2);
    }
}
