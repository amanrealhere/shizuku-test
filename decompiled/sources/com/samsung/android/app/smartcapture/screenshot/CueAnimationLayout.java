package com.samsung.android.app.smartcapture.screenshot;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.screenshot.CueAnimationLayout;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
public class CueAnimationLayout extends MultiWindowAnimationLayout {

    /* JADX INFO: renamed from: M */
    public float f14667M;

    /* JADX INFO: renamed from: Q */
    public int f14668Q;

    /* JADX INFO: renamed from: V1 */
    public int f14669V1;

    /* JADX INFO: renamed from: h2 */
    public int f14670h2;

    /* JADX INFO: renamed from: i2 */
    public int f14671i2;

    /* JADX INFO: renamed from: j2 */
    public int f14672j2;

    /* JADX INFO: renamed from: k2 */
    public int f14673k2;

    /* JADX INFO: renamed from: l2 */
    public RectF f14674l2;

    /* JADX INFO: renamed from: m2 */
    public int f14675m2;

    /* JADX INFO: renamed from: n2 */
    public final Paint f14676n2;

    public static class WindowInfo {

        /* JADX INFO: renamed from: a */
        public int f14677a;

        /* JADX INFO: renamed from: b */
        public int f14678b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CueAnimationLayout(Context context) {
        super(context, null, 6, 0);
        AbstractC6405j.m14278f(context, "context");
        this.f14667M = 0.0f;
        this.f14668Q = 0;
        this.f14669V1 = 0;
        this.f14670h2 = 0;
        this.f14671i2 = 0;
        this.f14672j2 = 0;
        this.f14673k2 = 0;
        this.f14676n2 = new Paint();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m7270e(CueAnimationLayout cueAnimationLayout, int i11, float[][] fArr, int[][] iArr, boolean z9, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i12 = 0; i12 < i11; i12++) {
            View childAt = cueAnimationLayout.getChildAt(i12);
            childAt.setX((iArr[i12][0] * fFloatValue) + fArr[i12][0]);
            childAt.setY((iArr[i12][1] * fFloatValue) + fArr[i12][1]);
        }
        cueAnimationLayout.setBackgroundAlpha(z9 ? valueAnimator.getAnimatedFraction() : 1.0f - valueAnimator.getAnimatedFraction());
    }

    private void setBackgroundAlpha(float f11) {
        int i11 = this.f14675m2;
        this.f14676n2.setColor((((int) (f11 * (((-16777216) & i11) >>> 24))) << 24) | (i11 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK));
        invalidate();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: b */
    public final Bitmap mo7271b(View view) {
        Rect rect = (Rect) this.mMultiWindowRectList.get(((WindowInfo) view.getTag()).f14677a);
        return ImageUtils.m6470g(this.mScreenshotBitmap, rect, new Rect(0, 0, rect.width(), rect.height()));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: c */
    public final Rect mo7272c(View view) {
        return (Rect) this.mMultiWindowRectList.get(((WindowInfo) view.getTag()).f14677a);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: d */
    public final void mo7273d(Bitmap bitmap, List list) {
        ArrayList arrayList;
        int i11;
        int i12;
        super.mo7273d(bitmap, list);
        this.mGroupRect = MultiWindowAnimationLayout.m7325a(list);
        float fMax = Math.max(getScrollCaptureToolbarHeight() / this.mGroupRect.height(), getScrollCaptureToolbarWidth() / this.mGroupRect.width());
        Iterator it = ((ArrayList) list).iterator();
        int i13 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f14758f;
            if (!zHasNext) {
                break;
            }
            Rect rect = (Rect) it.next();
            int i14 = 1;
            if (rect.height() == this.mGroupRect.height()) {
                i11 = rect.right == this.mGroupRect.right ? 4 : 1;
            } else if (rect.width() == this.mGroupRect.width()) {
                i11 = rect.top == this.mGroupRect.top ? 2 : 8;
            } else {
                int i15 = rect.left;
                Rect rect2 = this.mGroupRect;
                if (i15 == rect2.left) {
                    i11 = rect.top == rect2.top ? 3 : 9;
                } else {
                    i11 = rect.top == rect2.top ? 6 : 12;
                }
            }
            if ((i11 & 1) == 1) {
                i12 = -1;
            } else {
                i12 = (i11 & 4) == 4 ? 1 : 0;
            }
            int i16 = this.f14670h2;
            int i17 = i12 * i16;
            if ((i11 & 2) == 2) {
                i14 = -1;
            } else if ((i11 & 8) != 8) {
                i14 = 0;
            }
            int i18 = i14 * i16;
            Rect rect3 = new Rect(((int) (rect.left * fMax)) + i17, ((int) (rect.top * fMax)) + i18, ((int) (rect.right * fMax)) + i17, ((int) (rect.bottom * fMax)) + i18);
            arrayList.add(rect3);
            Bitmap bitmapM6470g = ImageUtils.m6470g(bitmap, rect, new Rect(0, 0, rect3.width(), rect3.height()));
            Bitmap bitmapM6469f = ImageUtils.m6469f(bitmapM6470g, bitmapM6470g.getWidth(), bitmapM6470g.getHeight(), this.f14667M, this.f14668Q, this.f14669V1);
            int i19 = i13 + 1;
            WindowInfo windowInfo = new WindowInfo();
            windowInfo.f14677a = i13;
            windowInfo.f14678b = i11;
            ImageView imageView = new ImageView(getContext());
            addView(imageView);
            imageView.setImageBitmap(bitmapM6469f);
            imageView.setTag(windowInfo);
            i13 = i19;
        }
        Rect rect4 = (Rect) arrayList.get(0);
        int i21 = -rect4.left;
        int i22 = -rect4.top;
        if (i21 != 0 || i22 != 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Rect) it2.next()).offset(i21, i22);
            }
        }
        this.f14674l2 = new RectF(MultiWindowAnimationLayout.m7325a(arrayList));
        requestLayout();
    }

    /* JADX INFO: renamed from: f */
    public final void m7274f(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f14760a);
        this.f14667M = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f14668Q = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.f14669V1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f14670h2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -((int) this.f14667M));
        this.f14671i2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.f14675m2 = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.f14676n2.setColor(this.f14668Q);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: g */
    public final void m7275g(int i11, int i12, int i13, PathInterpolator pathInterpolator, final boolean z9) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i11);
        valueAnimatorOfFloat.setStartDelay(i12);
        valueAnimatorOfFloat.setDuration(i13);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        final int childCount = getChildCount();
        final float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, childCount, 2);
        final int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            int i15 = ((WindowInfo) childAt.getTag()).f14678b;
            fArr[i14][0] = childAt.getX();
            fArr[i14][1] = childAt.getY();
            int[] iArr2 = iArr[i14];
            int i16 = -1;
            iArr2[0] = (i15 & 1) == 1 ? -1 : (i15 & 4) == 4 ? 1 : 0;
            if ((i15 & 2) != 2) {
                i16 = (i15 & 8) == 8 ? 1 : 0;
            }
            iArr2[1] = i16;
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tj.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CueAnimationLayout.m7270e(this.f40211a, childCount, fArr, iArr, z9, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.f14674l2;
        int i11 = this.f14669V1;
        canvas.drawRoundRect(rectF, i11, i11, this.f14676n2);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int i15 = this.f14672j2 / 2;
        int i16 = this.f14673k2 / 2;
        this.f14674l2.offset(i15, i16);
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            Rect rect = (Rect) this.f14758f.get(i17);
            int i18 = rect.top + i16;
            childAt.layout(rect.left + i15, i18, rect.right + i15, rect.height() + i18);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            int i14 = ((WindowInfo) getChildAt(i13).getTag()).f14678b;
            if ((i14 & 5) > 0) {
                this.f14672j2 = this.f14671i2;
            }
            if ((i14 & 10) > 0) {
                this.f14673k2 = this.f14671i2;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) this.f14674l2.width()) + this.f14672j2, 1073741824), View.MeasureSpec.makeMeasureSpec(((int) this.f14674l2.height()) + this.f14673k2, 1073741824));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    public void setOnCueClickListener(View.OnClickListener onClickListener) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).setOnClickListener(onClickListener);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    public void setOnCueLongClickListener(View.OnLongClickListener onLongClickListener) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).setOnLongClickListener(onLongClickListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CueAnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        AbstractC6405j.m14278f(context, "context");
        this.f14667M = 0.0f;
        this.f14668Q = 0;
        this.f14669V1 = 0;
        this.f14670h2 = 0;
        this.f14671i2 = 0;
        this.f14672j2 = 0;
        this.f14673k2 = 0;
        this.f14676n2 = new Paint();
        m7274f(context, attributeSet);
    }

    public CueAnimationLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14667M = 0.0f;
        this.f14668Q = 0;
        this.f14669V1 = 0;
        this.f14670h2 = 0;
        this.f14671i2 = 0;
        this.f14672j2 = 0;
        this.f14673k2 = 0;
        this.f14676n2 = new Paint();
        m7274f(context, attributeSet);
    }
}
