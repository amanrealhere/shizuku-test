package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p261kb.AnimationAnimationListenerC6342b;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
public class SeslTabRoundRectIndicator extends View {

    /* JADX INFO: renamed from: a */
    public AnimationSet f7168a;

    /* JADX INFO: renamed from: b */
    public final LinearInterpolator f7169b;

    /* JADX INFO: renamed from: c */
    public final PathInterpolator f7170c;

    public SeslTabRoundRectIndicator(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7169b = new LinearInterpolator();
        this.f7170c = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        Drawable drawable = context.getDrawable(AbstractC11782k8.m21089a(context) ? R.drawable.sesl_tablayout_subtab_indicator_background_light : R.drawable.sesl_tablayout_subtab_indicator_background_dark);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        setBackground(drawable);
    }

    /* JADX INFO: renamed from: a */
    public final void m3728a() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        startAnimation(alphaAnimation);
        setAlpha(0.0f);
    }

    /* JADX INFO: renamed from: b */
    public final void m3729b() {
        setAlpha(1.0f);
        AnimationSet animationSet = new AnimationSet(false);
        this.f7168a = animationSet;
        animationSet.setFillAfter(true);
        this.f7168a.setAnimationListener(new AnimationAnimationListenerC6342b(this));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.95f, 1.0f, 0.95f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(250L);
        scaleAnimation.setInterpolator(this.f7170c);
        scaleAnimation.setFillAfter(true);
        this.f7168a.addAnimation(scaleAnimation);
        if (!isSelected()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(100L);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setInterpolator(this.f7169b);
            this.f7168a.addAnimation(alphaAnimation);
        }
        startAnimation(this.f7168a);
    }

    /* JADX INFO: renamed from: c */
    public final void m3730c() {
        setAlpha(1.0f);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setFillAfter(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.0f, 0.95f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(350L);
        scaleAnimation.setInterpolator(this.f7170c);
        scaleAnimation.setFillAfter(true);
        animationSet.addAnimation(scaleAnimation);
        startAnimation(animationSet);
    }

    /* JADX INFO: renamed from: d */
    public final void m3731d() {
        setAlpha(1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        startAnimation(alphaAnimation);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 == 0 || isSelected()) {
            return;
        }
        m3728a();
    }

    public void setSelectedIndicatorColor(int i11) {
        if (getBackground() instanceof NinePatchDrawable) {
            return;
        }
        getBackground().setTint(i11);
        if (isSelected()) {
            return;
        }
        m3728a();
    }

    public SeslTabRoundRectIndicator(Context context) {
        this(context, null);
    }

    public SeslTabRoundRectIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeslTabRoundRectIndicator(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }
}
