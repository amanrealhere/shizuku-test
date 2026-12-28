package com.samsung.android.app.smartcapture.smartselect.view;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;

/* JADX INFO: loaded from: classes.dex */
public class PinResizableCropView extends ResizableCropView {

    /* JADX INFO: renamed from: I2 */
    public static final /* synthetic */ int f16252I2 = 0;

    /* JADX INFO: renamed from: G2 */
    public View f16253G2;

    /* JADX INFO: renamed from: H2 */
    public CropViewSelectListener f16254H2;

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: f */
    public final void mo7757f(Context context) {
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f16264M = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: g */
    public final void mo7758g() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    public Point getSelectionMinSize() {
        Point point = new Point();
        point.x = getResources().getDimensionPixelSize(R.dimen.pin_min_crop_size_width);
        point.y = getResources().getDimensionPixelSize(R.dimen.pin_min_crop_size_height);
        return point;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: j */
    public final void mo7760j() {
        super.mo7760j();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.pin_resizable_crop_view, (ViewGroup) null, false);
        addView(viewInflate, -1, -1);
        addView(this.f16146c.f13216a, -1, -1);
        this.f16146c.mo6524e();
        View viewFindViewById = viewInflate.findViewById(R.id.pin_confirm_button);
        this.f16253G2 = viewFindViewById;
        ViewHelper.m6760g(viewFindViewById, getResources().getDimensionPixelSize(R.dimen.crop_done_button_background_radius), getResources().getColor(R.color.crop_done_background_color, null));
        this.f16253G2.setSoundEffectsEnabled(false);
        this.f16253G2.setOnClickListener(new ViewOnClickListenerC0248f(19, this));
        m7784b();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mo7756c(canvas);
        m7786e(canvas);
        m7785d(canvas);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: q */
    public final void mo7762q() {
        super.mo7762q();
        Resources resources = getResources();
        int width = this.f16253G2.getWidth();
        int i11 = width / 2;
        int iCenterX = this.f16267d.centerX() - i11;
        int iCenterX2 = this.f16267d.centerX() + i11;
        Rect rect = this.f16276n2;
        int i12 = rect.left;
        if (iCenterX <= i12) {
            this.f16253G2.setX(i12);
        } else {
            int i13 = rect.right;
            if (iCenterX2 >= i13) {
                this.f16253G2.setX(i13 - width);
            } else {
                this.f16253G2.setX(iCenterX);
            }
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.crop_done_button_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.crop_done_button_height) + dimensionPixelSize;
        int i14 = this.f16276n2.bottom - dimensionPixelSize2;
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.crop_done_button_top_margin);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.crop_done_button_height) + dimensionPixelSize;
        if (!this.f16284u2 || this.f16285v2 != 0) {
            dimensionPixelSize3 = 0;
        }
        int i15 = dimensionPixelSize4 + dimensionPixelSize3;
        Rect rect2 = this.f16267d;
        int i16 = rect2.bottom;
        if (i16 <= i14) {
            this.f16253G2.setY(i16 + dimensionPixelSize);
            this.f16283t2 = 2;
            return;
        }
        int i17 = rect2.top;
        if (i17 >= i15) {
            this.f16253G2.setY(i17 - dimensionPixelSize2);
            this.f16283t2 = 1;
        } else if (this.f16283t2 == 1) {
            this.f16253G2.setY(i15 - resources.getDimensionPixelSize(R.dimen.crop_done_button_height));
        } else {
            this.f16253G2.setY(i16 - dimensionPixelSize2);
        }
    }
}
