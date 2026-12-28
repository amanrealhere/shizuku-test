package com.samsung.android.app.smartcapture.baseutil.smartclip;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SmartClipAnimator {

    /* JADX INFO: renamed from: a */
    public final Context f13412a;

    /* JADX INFO: renamed from: b */
    public ObjectAnimator f13413b;

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f13414c;

    /* JADX INFO: renamed from: d */
    public final AnimatorSet f13415d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f13416e;

    /* JADX INFO: renamed from: f */
    public boolean f13417f = false;

    public SmartClipAnimator(Context context) {
        this.f13412a = context;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f13415d = animatorSet;
        this.f13416e = new ArrayList();
        animatorSet.setDuration(context.getResources().getInteger(R.integer.animation_effect_time));
    }

    /* JADX INFO: renamed from: a */
    public final void m6697a(final FrameLayout frameLayout, final FrameLayout frameLayout2, final ImageView imageView, Rect rect, final Point point, final boolean z9) {
        Context context = this.f13412a;
        final int i11 = DeviceUtils.m6311e0(context) ? -1 : 1;
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofInt(IParameterKey.SRC_WIDTH, frameLayout2.getWidth(), rect.width()), PropertyValuesHolder.ofInt(IParameterKey.SRC_HEIGHT, frameLayout2.getHeight(), rect.height())};
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setValues(propertyValuesHolderArr);
        final int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding) * 2;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cj.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue(IParameterKey.SRC_WIDTH)).intValue();
                int iIntValue2 = ((Integer) valueAnimator2.getAnimatedValue(IParameterKey.SRC_HEIGHT)).intValue();
                boolean z11 = z9;
                View view = frameLayout2;
                FrameLayout frameLayout3 = frameLayout;
                float x2 = (!z11 || view.getWidth() >= iIntValue) ? frameLayout3.getX() + (((view.getWidth() - iIntValue) * i11) / 2.0f) : frameLayout3.getX();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
                frameLayout3.setLayoutParams(layoutParams);
                frameLayout3.setX(x2);
                if (!z11 || (view.getWidth() >= iIntValue && view.getHeight() >= iIntValue2)) {
                    Point point2 = point;
                    int i12 = point2.x;
                    int i13 = dimensionPixelSize;
                    float f11 = ((point2.y - (iIntValue2 - i13)) * (-1.0f)) / 2.0f;
                    ImageView imageView2 = (ImageView) imageView;
                    imageView2.setScaleType(ImageView.ScaleType.MATRIX);
                    Matrix matrix = new Matrix();
                    matrix.postTranslate(((i12 - (iIntValue - i13)) * (-1.0f)) / 2.0f, f11);
                    imageView2.setImageMatrix(matrix);
                }
            }
        });
        this.f13416e.add(valueAnimator);
    }

    /* JADX INFO: renamed from: b */
    public final void m6698b(View view) {
        AnimatorSet animatorSet = this.f13415d;
        animatorSet.removeAllListeners();
        animatorSet.cancel();
        if (view != null) {
            view.clearAnimation();
        }
        this.f13416e.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m6699c(long j11) {
        this.f13415d.setDuration(j11);
    }

    /* JADX INFO: renamed from: d */
    public void m6700d(View view, float f11, float f12) {
        this.f13413b = ObjectAnimator.ofFloat(view, "x", f11);
        this.f13414c = ObjectAnimator.ofFloat(view, "y", f12);
        ObjectAnimator objectAnimator = this.f13413b;
        ArrayList arrayList = this.f13416e;
        arrayList.add(objectAnimator);
        arrayList.add(this.f13414c);
    }

    /* JADX INFO: renamed from: e */
    public final void m6701e(Animator.AnimatorListener animatorListener) {
        if (this.f13417f) {
            return;
        }
        AnimatorSet animatorSet = this.f13415d;
        if (animatorListener != null) {
            animatorSet.addListener(animatorListener);
        }
        animatorSet.playTogether(this.f13416e);
        animatorSet.start();
    }
}
