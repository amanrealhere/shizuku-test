package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Bitmap;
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
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class OvalPreviewActivity extends ShapePreviewActivity {
    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: C */
    public final void mo7683C(Canvas canvas, RectF rectF, Path path) {
        if (this.f15917O2) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            return;
        }
        this.f16059q3.reset();
        this.f16059q3.addOval(rectF, Path.Direction.CW);
        canvas.clipPath(this.f16059q3, Region.Op.DIFFERENCE);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: c0 */
    public final void mo7685c0() {
        Rect rect = this.f15937c;
        int iM6340t = rect.left;
        if (this.f15900A2 && DeviceUtils.m6287L(this.f15934a) && !DeviceUtils.m6294S(this.f15934a)) {
            iM6340t -= DeviceUtils.m6340t(this.f15934a);
        }
        this.f16047e3.setX(iM6340t);
        this.f16047e3.setY(rect.top);
        Log.m6501a("OvalPreviewActivity", "startPreviewCreateAnimation : adjustedCropRect =" + rect);
        this.f16047e3.setVisibility(0);
        Bitmap bitmap = this.f16068z3;
        if (bitmap == null) {
            Log.m6501a("OvalPreviewActivity", "mOriginalBitmap is null.");
        } else {
            this.f16052j3 = this.f16047e3.m7712e(this, bitmap.getWidth() - 6, this.f16068z3.getHeight() - 6, this.f15929X2, this.f15938d);
            m7736b0();
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: d */
    public final void mo7670d() {
        Log.m6501a("OvalPreviewActivity", "drawOnSmartClipData()");
        m7723L("oval");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity
    /* JADX INFO: renamed from: d0 */
    public final void mo7686d0(String str) {
        super.mo7686d0("Oval");
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Log.m6501a("OvalPreviewActivity", "onBackPressed()");
        m7729T(0, 2);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity, com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == R.id.smart_select_preview_auto_shape_button) {
            if (m7692j()) {
                m7717F(0, 2);
                if (this.f15917O2) {
                    Log.m6502b("OvalPreviewActivity", "Auto shape - duplicate execution");
                    return;
                } else {
                    this.f16034J3 = 1;
                    m7728S();
                    return;
                }
            }
            return;
        }
        if (id2 == R.id.autoSelectBackBtn) {
            Log.m6501a("OvalPreviewActivity", "auto select, back key pressed");
            m7717F(0, 2);
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3056");
        } else if (id2 == R.id.autoSelectDoneBtn) {
            Log.m6501a("OvalPreviewActivity", "setImageAfterAutoSelect()");
            if (this.f16036L3) {
                m7717F(0, 2);
            } else {
                this.f16034J3 = 0;
                super.m7733X();
            }
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3057");
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.m6501a("OvalPreviewActivity", "onCreate()");
        super.onCreate(bundle);
        if (isFinishing()) {
            Log.m6501a("OvalPreviewActivity", "finish called from PreviewActivity");
        } else {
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
