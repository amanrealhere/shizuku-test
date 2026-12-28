package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class EdgeDotLineLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public ImageView f15854H;

    /* JADX INFO: renamed from: a */
    public DashPathEffect[] f15855a;

    /* JADX INFO: renamed from: b */
    public Paint f15856b;

    /* JADX INFO: renamed from: c */
    public Paint f15857c;

    /* JADX INFO: renamed from: d */
    public int f15858d;

    /* JADX INFO: renamed from: e */
    public int f15859e;

    /* JADX INFO: renamed from: f */
    public int f15860f;

    /* JADX INFO: renamed from: s */
    public int f15861s;

    public EdgeDotLineLayout(Context context) {
        super(context);
        this.f15855a = null;
        m7662b();
    }

    /* JADX INFO: renamed from: a */
    public final void m7661a(ImageView imageView, Rect rect, Rect rect2) {
        Log.m6501a("EdgeDotLineLayout", "mCropRect.getWidth() :" + rect.width() + " mCropRect.getHeight() :" + rect.height() + " mBlackStrokeWidth :" + this.f15858d);
        this.f15854H = imageView;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i11 = this.f15858d * 2;
        int iWidth2 = i11 + iWidth;
        int iHeight2 = i11 + iHeight;
        if (iWidth2 > rect2.width()) {
            iWidth2 = rect2.width();
            iWidth = rect2.width() - (this.f15858d * 2);
            iHeight = (int) (iHeight * (iWidth / rect.width()));
            iHeight2 = (this.f15858d * 2) + iHeight;
        }
        if (iHeight2 > rect2.height()) {
            iHeight2 = rect2.height();
            iHeight = rect2.height() - (this.f15858d * 2);
            iWidth = (int) (iWidth * (iHeight / rect.height()));
            iWidth2 = (this.f15858d * 2) + iWidth;
        }
        addView(imageView, iWidth, iHeight);
        int i12 = this.f15858d;
        this.f15860f = iWidth + i12;
        this.f15861s = iHeight + i12;
        imageView.setX(i12);
        imageView.setY(this.f15858d);
        setLayoutParams(new FrameLayout.LayoutParams(iWidth2, iHeight2));
    }

    /* JADX INFO: renamed from: b */
    public final void m7662b() {
        this.f15858d = (int) getResources().getDimension(R.dimen.black_stroke_width);
        this.f15859e = (int) getResources().getDimension(R.dimen.white_stroke_width);
        this.f15855a = new DashPathEffect[4];
        for (int i11 = 0; i11 < 4; i11++) {
            this.f15855a[i11] = new DashPathEffect(new float[]{8.0f, 8.0f}, i11 * 4);
        }
        Paint paint = new Paint(1);
        this.f15856b = paint;
        paint.setColor(-1);
        Paint paint2 = this.f15856b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f15856b.setStrokeWidth(this.f15859e);
        Paint paint3 = new Paint(1);
        this.f15857c = paint3;
        paint3.setColor(-16777216);
        this.f15857c.setStyle(style);
        this.f15857c.setStrokeWidth(this.f15858d);
    }

    /* JADX INFO: renamed from: c */
    public final void m7663c(Rect rect, Rect rect2) {
        if (this.f15854H == null) {
            Log.m6502b("EdgeDotLineLayout", "gif view is null!");
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i11 = this.f15858d * 2;
        int iWidth2 = i11 + iWidth;
        int iHeight2 = i11 + iHeight;
        if (iWidth2 > rect2.width()) {
            int iWidth3 = rect2.width();
            int iWidth4 = rect2.width() - (this.f15858d * 2);
            int iHeight3 = (int) (rect.height() * (iWidth4 / rect.width()));
            int i12 = (this.f15858d * 2) + iHeight3;
            if (i12 > rect2.height()) {
                int iHeight4 = rect2.height();
                int iHeight5 = rect2.height() - (this.f15858d * 2);
                int iWidth5 = (int) (rect.width() * (iHeight5 / rect.height()));
                iHeight2 = iHeight4;
                iWidth2 = (this.f15858d * 2) + iWidth5;
                iWidth = iWidth5;
                iHeight = iHeight5;
            } else {
                iWidth2 = iWidth3;
                iWidth = iWidth4;
                iHeight = iHeight3;
                iHeight2 = i12;
            }
        } else if (iHeight2 > rect2.height()) {
            iHeight2 = rect2.height();
            iHeight = rect2.height() - (this.f15858d * 2);
            iWidth = (int) (rect.width() * (iHeight / rect.height()));
            iWidth2 = (this.f15858d * 2) + iWidth;
            if (iWidth2 > rect2.width()) {
                iWidth2 = rect2.width();
                iWidth = rect2.width() - (this.f15858d * 2);
                iHeight = (int) (rect.height() * (iWidth / rect.width()));
                iHeight2 = (this.f15858d * 2) + iHeight;
            }
        }
        ViewGroup.LayoutParams layoutParams = this.f15854H.getLayoutParams();
        layoutParams.width = iWidth;
        layoutParams.height = iHeight;
        this.f15854H.setLayoutParams(layoutParams);
        int i13 = this.f15858d;
        this.f15860f = iWidth + i13;
        this.f15861s = iHeight + i13;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams2.width = iWidth2;
        layoutParams2.height = iHeight2;
        setLayoutParams(layoutParams2);
    }

    public int getEdgeDotLineWidth() {
        return this.f15858d;
    }

    public int getStrokeWidth() {
        return this.f15858d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f15856b == null || !DeviceUtils.m6321j0(getContext())) {
            canvas2 = canvas;
        } else {
            int i11 = this.f15859e;
            canvas2 = canvas;
            canvas2.drawRect(i11, i11, this.f15860f + i11, this.f15861s + i11, this.f15856b);
        }
        super.onDraw(canvas2);
    }

    public EdgeDotLineLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15855a = null;
        m7662b();
    }
}
