package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class FlexBoundaryView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public RectF f14491a;

    /* JADX INFO: renamed from: b */
    public Paint f14492b;

    /* JADX INFO: renamed from: c */
    public Paint f14493c;

    /* JADX INFO: renamed from: d */
    public Path f14494d;

    /* JADX INFO: renamed from: e */
    public float f14495e;

    /* JADX INFO: renamed from: f */
    public float f14496f;

    public FlexBoundaryView(Context context) {
        super(context);
        m7222a();
    }

    /* JADX INFO: renamed from: a */
    public final void m7222a() {
        this.f14495e = getResources().getDimensionPixelSize(R.dimen.screen_recorder_flex_boundary_width);
        Paint paint = new Paint();
        this.f14492b = paint;
        paint.setAntiAlias(true);
        this.f14492b.setColor(getContext().getColor(R.color.screen_recorder_flex_boundary_color));
        this.f14491a = new RectF();
        Paint paint2 = new Paint();
        this.f14493c = paint2;
        paint2.setAntiAlias(true);
        this.f14493c.setColor(getContext().getColor(android.R.color.transparent));
        this.f14493c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f14494d = new Path();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        RectF rectF = this.f14491a;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        float f11 = width;
        rectF.right = f11;
        float f12 = height;
        rectF.bottom = f12;
        this.f14494d.reset();
        float f13 = this.f14496f;
        float[] fArr = {f13, f13, f13, f13, 0.0f, 0.0f, 0.0f, 0.0f};
        Path path = this.f14494d;
        float f14 = this.f14495e;
        path.moveTo(f14, f14);
        Path path2 = this.f14494d;
        float f15 = this.f14495e;
        path2.addRoundRect(f15, f15, f11 - f15, f12 - f15, fArr, Path.Direction.CW);
        this.f14494d.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawRect(this.f14491a, this.f14492b);
        canvas.drawPath(this.f14494d, this.f14493c);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        WindowInsets rootWindowInsets = getRootWindowInsets();
        RoundedCorner roundedCorner = rootWindowInsets != null ? rootWindowInsets.getRoundedCorner(0) : null;
        if (roundedCorner != null) {
            this.f14496f = roundedCorner.getRadius();
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    public FlexBoundaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7222a();
    }

    public FlexBoundaryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m7222a();
    }
}
