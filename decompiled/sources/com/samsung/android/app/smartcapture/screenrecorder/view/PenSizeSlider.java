package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import p234j5.C6099a;

/* JADX INFO: loaded from: classes.dex */
public class PenSizeSlider extends View {

    /* JADX INFO: renamed from: H */
    public float f14628H;

    /* JADX INFO: renamed from: L */
    public float f14629L;

    /* JADX INFO: renamed from: M */
    public float f14630M;

    /* JADX INFO: renamed from: Q */
    public int f14631Q;

    /* JADX INFO: renamed from: V1 */
    public int f14632V1;

    /* JADX INFO: renamed from: a */
    public final Paint f14633a;

    /* JADX INFO: renamed from: b */
    public final Paint f14634b;

    /* JADX INFO: renamed from: c */
    public final RectF f14635c;

    /* JADX INFO: renamed from: d */
    public final Paint f14636d;

    /* JADX INFO: renamed from: e */
    public int f14637e;

    /* JADX INFO: renamed from: f */
    public int f14638f;

    /* JADX INFO: renamed from: h2 */
    public int f14639h2;

    /* JADX INFO: renamed from: i2 */
    public int f14640i2;

    /* JADX INFO: renamed from: j2 */
    public int f14641j2;

    /* JADX INFO: renamed from: k2 */
    public int f14642k2;

    /* JADX INFO: renamed from: l2 */
    public int f14643l2;

    /* JADX INFO: renamed from: m2 */
    public OnPenSizeChangeListener f14644m2;

    /* JADX INFO: renamed from: s */
    public float f14645s;

    public interface OnPenSizeChangeListener {
    }

    public PenSizeSlider(Context context) {
        super(context);
        this.f14633a = new Paint(1);
        this.f14634b = new Paint(1);
        this.f14635c = new RectF();
        this.f14636d = new Paint(1);
        this.f14642k2 = 100;
        this.f14643l2 = 1;
        m7263a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m7263a(Context context) {
        Resources resources = context.getResources();
        this.f14637e = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_track_height);
        this.f14638f = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_track_radius);
        this.f14645s = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_dot_min_radius);
        this.f14628H = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_dot_max_radius);
        this.f14629L = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_thumb_radius);
        this.f14630M = resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_thumb_border);
        this.f14631Q = context.getColor(R.color.screen_recorder_pen_slider_track_bg);
        this.f14632V1 = context.getColor(R.color.screen_recorder_pen_slider_dot);
        this.f14639h2 = context.getColor(R.color.screen_recorder_pen_slider_thumb_bg);
        this.f14640i2 = context.getColor(R.color.screen_recorder_pen_slider_thumb_border);
        this.f14641j2 = context.getColor(R.color.screen_recorder_pen_slider_thumb_text);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f14636d;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f14630M);
        paint.setColor(this.f14640i2);
        Paint.Align align = Paint.Align.CENTER;
        Paint paint2 = this.f14634b;
        paint2.setTextAlign(align);
        paint2.setColor(this.f14641j2);
        paint2.setTextSize(resources.getDimensionPixelSize(R.dimen.screen_recorder_pen_slider_thumb_text_size));
        setClickable(true);
    }

    /* JADX INFO: renamed from: b */
    public final void m7264b(int i11, boolean z9) {
        OnPenSizeChangeListener onPenSizeChangeListener;
        int iMax = Math.max(1, Math.min(this.f14642k2, i11));
        int i12 = this.f14643l2;
        if (iMax == i12) {
            if (!z9 || (onPenSizeChangeListener = this.f14644m2) == null) {
                return;
            }
            FloatingButtonView floatingButtonView = (FloatingButtonView) ((C6099a) onPenSizeChangeListener).f27184b;
            floatingButtonView.m7258v(i12);
            ScreenRecorderSharePreference.f14444c.m7193f(floatingButtonView.f14538a, i12, "pen_size");
            ScreenRecorderController screenRecorderController = (ScreenRecorderController) floatingButtonView.f14533X2;
            screenRecorderController.getClass();
            Log.m7178d("ScreenRecorderController", "onPenSizeChanged() : " + i12);
            screenRecorderController.f13924d.m7216d(i12);
            floatingButtonView.m7236L(i12);
            return;
        }
        this.f14643l2 = iMax;
        invalidate();
        OnPenSizeChangeListener onPenSizeChangeListener2 = this.f14644m2;
        if (onPenSizeChangeListener2 != null) {
            int i13 = this.f14643l2;
            FloatingButtonView floatingButtonView2 = (FloatingButtonView) ((C6099a) onPenSizeChangeListener2).f27184b;
            floatingButtonView2.m7258v(i13);
            ScreenRecorderSharePreference.f14444c.m7193f(floatingButtonView2.f14538a, i13, "pen_size");
            ScreenRecorderController screenRecorderController2 = (ScreenRecorderController) floatingButtonView2.f14533X2;
            screenRecorderController2.getClass();
            Log.m7178d("ScreenRecorderController", "onPenSizeChanged() : " + i13);
            screenRecorderController2.f13924d.m7216d(i13);
            floatingButtonView2.m7236L(i13);
        }
    }

    public int getValue() {
        return this.f14643l2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft() + this.f14629L;
        float width = (getWidth() - getPaddingRight()) - this.f14629L;
        float height = getHeight() / 2.0f;
        boolean z9 = getLayoutDirection() == 1;
        int i11 = this.f14631Q;
        Paint paint = this.f14633a;
        paint.setColor(i11);
        float f11 = this.f14629L;
        float f12 = this.f14637e / 2.0f;
        RectF rectF = this.f14635c;
        rectF.set(paddingLeft - f11, height - f12, f11 + width, f12 + height);
        float f13 = this.f14638f;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        paint.setColor(this.f14632V1);
        float f14 = width - paddingLeft;
        float f15 = (this.f14628H - this.f14645s) / 10.0f;
        for (int i12 = 0; i12 < 11; i12++) {
            float f16 = i12;
            float f17 = (f14 * f16) / 10.0f;
            canvas.drawCircle(z9 ? width - f17 : f17 + paddingLeft, height, z9 ? this.f14628H - (f16 * f15) : this.f14645s + (f16 * f15), paint);
        }
        float f18 = f14 * ((this.f14643l2 - 1) / (this.f14642k2 - 1));
        float f19 = z9 ? width - f18 : f18 + paddingLeft;
        paint.setColor(this.f14639h2);
        canvas.drawCircle(f19, height, this.f14629L, paint);
        canvas.drawCircle(f19, height, this.f14629L - (this.f14630M / 2.0f), this.f14636d);
        Paint paint2 = this.f14634b;
        canvas.drawText(String.valueOf(this.f14643l2), f19, height - ((paint2.ascent() + paint2.descent()) / 2.0f), paint2);
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i11), View.resolveSize(getPaddingBottom() + getPaddingTop() + Math.max(this.f14637e, (int) (this.f14629L * 2.0f)), i12));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 2) {
            return super.onTouchEvent(motionEvent);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        float x2 = motionEvent.getX();
        float paddingLeft = getPaddingLeft() + this.f14629L;
        float width = (getWidth() - getPaddingRight()) - this.f14629L;
        float f11 = width - paddingLeft;
        if (f11 <= 0.0f) {
            return true;
        }
        m7264b(Math.round(Math.max(0.0f, Math.min(1.0f, getLayoutDirection() == 1 ? (width - x2) / f11 : (x2 - paddingLeft) / f11)) * (this.f14642k2 - 1)) + 1, true);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public void setMax(int i11) {
        int iMax = Math.max(1, i11);
        this.f14642k2 = iMax;
        this.f14643l2 = Math.max(1, Math.min(iMax, this.f14643l2));
        invalidate();
    }

    public void setOnPenSizeChangeListener(OnPenSizeChangeListener onPenSizeChangeListener) {
        this.f14644m2 = onPenSizeChangeListener;
    }

    public void setValue(int i11) {
        m7264b(i11, false);
    }

    public void setValueFromUser(int i11) {
        m7264b(i11, true);
    }

    public PenSizeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14633a = new Paint(1);
        this.f14634b = new Paint(1);
        this.f14635c = new RectF();
        this.f14636d = new Paint(1);
        this.f14642k2 = 100;
        this.f14643l2 = 1;
        m7263a(context);
    }

    public PenSizeSlider(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14633a = new Paint(1);
        this.f14634b = new Paint(1);
        this.f14635c = new RectF();
        this.f14636d = new Paint(1);
        this.f14642k2 = 100;
        this.f14643l2 = 1;
        m7263a(context);
    }
}
