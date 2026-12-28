package com.samsung.android.app.smartcapture.screenwriter.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;

/* JADX INFO: loaded from: classes.dex */
public class CaptureEffectView extends View {

    /* JADX INFO: renamed from: a */
    public final Path f15655a;

    /* JADX INFO: renamed from: b */
    public final Paint f15656b;

    /* JADX INFO: renamed from: c */
    public final Context f15657c;

    /* JADX INFO: renamed from: d */
    public int f15658d;

    /* JADX INFO: renamed from: e */
    public float f15659e;

    /* JADX INFO: renamed from: f */
    public float f15660f;

    /* JADX INFO: renamed from: s */
    public float f15661s;

    public CaptureEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.f15656b = paint;
        paint.setColor(-16777216);
        this.f15655a = new Path();
        this.f15657c = context;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int i11 = this.f15658d;
        int i12 = width - i11;
        int i13 = height - i11;
        Path path = this.f15655a;
        path.reset();
        float f11 = i11;
        path.moveTo(f11, f11);
        path.addRoundRect(new RectF(f11, f11, i12, i13), this.f15659e, this.f15660f, Path.Direction.CW);
        path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
        canvas.drawPath(path, this.f15656b);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        if (getRootWindowInsets() != null) {
            WindowInsets rootWindowInsets = getRootWindowInsets();
            RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
            RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(3);
            if (roundedCorner != null && roundedCorner2 != null) {
                this.f15661s = Math.max(roundedCorner.getRadius(), roundedCorner2.getRadius());
            }
            Context context = this.f15657c;
            if (DeviceUtils.m6323k0(context) || DexUtils.m6355d(context)) {
                this.f15661s = context.getResources().getDimensionPixelSize(R.dimen.global_screenshot_effect_round_one_handed_mode);
            }
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    public void setEffectParams(int i11) {
        this.f15658d = i11;
        this.f15659e = Math.max(0.0f, this.f15661s - i11);
        this.f15660f = Math.max(0.0f, this.f15661s - this.f15658d);
    }
}
