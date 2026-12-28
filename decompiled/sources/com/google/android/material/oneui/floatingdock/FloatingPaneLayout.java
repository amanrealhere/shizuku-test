package com.google.android.material.oneui.floatingdock;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.SpringAnimation;
import bb.AbstractC1093b;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.C0190b;
import p012ab.C0193e;
import p012ab.C0194f;
import p012ab.C0214z;
import p012ab.InterfaceC0188a;
import p083d4.AbstractC3904q;
import p090db.C3987b;
import p163g0.C4946c;
import p315n4.C7476g;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12486kb;
import p578y9.AbstractC12522mb;

/* JADX INFO: loaded from: classes.dex */
public class FloatingPaneLayout extends FrameLayout implements InterfaceC0188a {

    /* JADX INFO: renamed from: v2 */
    public static final /* synthetic */ int f7117v2 = 0;

    /* JADX INFO: renamed from: H */
    public final Drawable f7118H;

    /* JADX INFO: renamed from: L */
    public final int f7119L;

    /* JADX INFO: renamed from: M */
    public final long f7120M;

    /* JADX INFO: renamed from: Q */
    public final long f7121Q;

    /* JADX INFO: renamed from: V1 */
    public final ImageView f7122V1;

    /* JADX INFO: renamed from: a */
    public final String f7123a;

    /* JADX INFO: renamed from: b */
    public C0214z f7124b;

    /* JADX INFO: renamed from: c */
    public int f7125c;

    /* JADX INFO: renamed from: d */
    public float f7126d;

    /* JADX INFO: renamed from: e */
    public float f7127e;

    /* JADX INFO: renamed from: f */
    public float f7128f;

    /* JADX INFO: renamed from: h2 */
    public final int f7129h2;

    /* JADX INFO: renamed from: i2 */
    public final int f7130i2;

    /* JADX INFO: renamed from: j2 */
    public Rect f7131j2;

    /* JADX INFO: renamed from: k2 */
    public final Drawable f7132k2;

    /* JADX INFO: renamed from: l2 */
    public final Point f7133l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f7134m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f7135n2;

    /* JADX INFO: renamed from: o2 */
    public final Rect f7136o2;

    /* JADX INFO: renamed from: p2 */
    public final AnimatorSet f7137p2;

    /* JADX INFO: renamed from: q2 */
    public final AnimatorSet f7138q2;

    /* JADX INFO: renamed from: r2 */
    public final ValueAnimator f7139r2;

    /* JADX INFO: renamed from: s */
    public boolean f7140s;

    /* JADX INFO: renamed from: s2 */
    public final SpringAnimation f7141s2;

    /* JADX INFO: renamed from: t2 */
    public final ValueAnimator f7142t2;

    /* JADX INFO: renamed from: u2 */
    public final ValueAnimator f7143u2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingPaneLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private static /* synthetic */ void getBlurMode$annotations() {
    }

    private final void setBlurDisableInternal(boolean z9) {
        boolean z11 = AbstractC3904q.f20478a;
        this.f7134m2 = z9;
    }

    private final void setBlurEffect(View view) {
        Object objM21995b;
        int i11 = AbstractC11782k8.m21089a(getContext()) ? 105 : MOCRLang.KANNADA;
        Float fValueOf = this.f7125c == 2 ? null : Float.valueOf(this.f7130i2);
        int i12 = this.f7125c;
        boolean z9 = AbstractC3904q.f20478a;
        AbstractC6405j.m14278f(view, "view");
        Context context = view.getContext();
        AbstractC6405j.m14275c(context);
        if (AbstractC3904q.m11328a(context, i12, 0) || (objM21995b = AbstractC12486kb.m21995b(i12)) == null) {
            return;
        }
        Method methodM21106e = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "setColorCurvePreset", Integer.TYPE);
        if (methodM21106e != null) {
            methodM21106e.setAccessible(true);
            AbstractC11804m6.m21109h(objM21995b, methodM21106e, Integer.valueOf(i11));
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            Method methodM21106e2 = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_setBackgroundCornerRadius", Float.TYPE);
            if (methodM21106e2 != null) {
                methodM21106e2.setAccessible(true);
                AbstractC11804m6.m21109h(objM21995b, methodM21106e2, Float.valueOf(fFloatValue));
            }
        }
        AbstractC12486kb.m21994a(view, objM21995b);
    }

    private final void setResizeByContentScrollEnabled(boolean z9) {
        AbstractC10659a.m20002c(this, "setResizeByContentScrollEnabled enabled=" + z9);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setResizeByContentScrollEnabled(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3718a(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 2) {
            AbstractC10659a.m20001b(this, "Should add R.id.result_layout_content on first");
            removeAllViews();
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.result_layout_content) {
            super.addView(this.f7122V1, 0, new FrameLayout.LayoutParams(-1, -1, 51));
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            C0214z c0214z = new C0214z(context, this);
            c0214z.setContentView(view);
            this.f7124b = c0214z;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 51;
            }
            super.addView(c0214z, 1, layoutParams);
            return;
        }
        if (id2 != R.id.result_layout_minimize) {
            AbstractC10659a.m20001b(this, "Should add R.id.result_layout_content on first");
            removeAllViews();
            return;
        }
        C0214z c0214z2 = this.f7124b;
        if (c0214z2 != null) {
            c0214z2.setMinimizeView(view);
        } else {
            AbstractC10659a.m20001b(this, "Should add R.id.result_layout_content on first");
            removeAllViews();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child) {
        AbstractC6405j.m14278f(child, "child");
        m3718a(child, (FrameLayout.LayoutParams) new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3719b() {
        Boolean boolValueOf;
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            boolValueOf = Boolean.valueOf(c0214z.f647o2.mo2752u() && c0214z.f647o2.f4897j2);
        } else {
            boolValueOf = null;
        }
        AbstractC10659a.m20002c(this, "isMinimizeView " + boolValueOf);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m3720c(Rect rect) {
        if (AbstractC6405j.m14274b(this.f7131j2, rect)) {
            return;
        }
        this.f7131j2 = rect;
        if (rect != null) {
            Drawable drawable = this.f7132k2;
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            int iWidth = (rect.width() / 2) + rect.left;
            Point point = this.f7133l2;
            point.x = iWidth;
            point.y = (rect.height() / 2) + rect.top;
        }
        ValueAnimator valueAnimator = this.f7139r2;
        if (rect == null) {
            valueAnimator.setFloatValues(1.0f, 0.0f);
            valueAnimator.start();
        } else if (!valueAnimator.isRunning() && this.f7126d == 0.0f) {
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.start();
        }
        if (this.f7126d <= 0.0f) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3721d(Rect rect, boolean z9) {
        AbstractC6405j.m14278f(rect, "rect");
        boolean z11 = this.f7135n2;
        Rect rect2 = this.f7136o2;
        if (z11 == z9 && rect2.equals(rect)) {
            return;
        }
        this.f7135n2 = z9;
        AnimatorSet animatorSet = this.f7137p2;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f7138q2;
        if (animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        rect2.set(rect);
        if (!z9) {
            animatorSet2.start();
            return;
        }
        int i11 = this.f7129h2;
        rect.inset(i11, i11);
        ImageView imageView = this.f7122V1;
        AbstractC12308ac.m21839c(rect, imageView);
        boolean z12 = AbstractC3904q.f20478a;
        if (this.f7134m2) {
            imageView.setBackgroundResource(R.drawable.sesl_floating_pane_pre_docking_effect_no_blur);
            Context context = imageView.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            imageView.setBackgroundTintList(ColorStateList.valueOf(context.getColor(AbstractC11782k8.m21089a(context) ? R.color.sesl_floating_pane_docking_effect_no_blur_color : R.color.sesl_floating_pane_docking_effect_no_blur_color_dark)));
            AbstractC12522mb.m22034e(imageView, null);
        } else {
            imageView.setBackgroundResource(R.drawable.sesl_floating_pane_pre_docking_effect);
            setBlurEffect(imageView);
        }
        animatorSet.start();
        C3987b.f20750a.m11434a(this, 41);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.dispatchDraw(canvas);
        float f11 = this.f7126d;
        if (f11 > 0.0f) {
            Drawable drawable = this.f7132k2;
            if (drawable != null) {
                drawable.setAlpha((int) (f11 * 255.0f));
            }
            if (drawable != null) {
                drawable.draw(canvas);
            }
            float f12 = this.f7128f;
            if (f12 > 0.0f) {
                float f13 = f12 * 0.001f;
                int i11 = this.f7119L;
                int i12 = (int) ((i11 / 2.0f) * f13);
                Drawable drawable2 = this.f7118H;
                if (drawable2 != null) {
                    drawable2.setBounds(new Rect(0, 0, i11, i11));
                }
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (this.f7127e * 255.0f));
                }
                canvas.save();
                Point point = this.f7133l2;
                float f14 = i12;
                canvas.translate(point.x - f14, point.y - f14);
                canvas.scale(f13, f13);
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
                canvas.restore();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3722e(Integer num) {
        AbstractC10659a.m20002c(this, "setResultHeight mode=" + ((Object) C0190b.m462a(1)) + ", height=" + num);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            AbstractC1093b abstractC1093bM490e = c0214z.m490e(1);
            abstractC1093bM490e.mo2756y(num);
            if (c0214z.getHeight() != num.intValue() && c0214z.m493i() && abstractC1093bM490e.equals(c0214z.f647o2)) {
                C0214z.m487p(c0214z, c0214z.f647o2.mo2740r(c0214z.f634a, true), 0L, 6);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3723f(boolean z9, boolean z11) {
        if (this.f7140s != z9) {
            this.f7140s = z9;
            ValueAnimator valueAnimator = this.f7143u2;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            long j11 = this.f7120M;
            SpringAnimation springAnimation = this.f7141s2;
            ValueAnimator valueAnimator2 = this.f7142t2;
            if (z9) {
                valueAnimator.setFloatValues(this.f7127e, 1.0f);
                valueAnimator.setDuration(z11 ? 0L : (long) ((1.0f - this.f7127e) * j11));
                if (valueAnimator2.isRunning()) {
                    valueAnimator2.cancel();
                    springAnimation.f1763b = this.f7128f;
                    springAnimation.f1764c = true;
                } else {
                    springAnimation.f1763b = 0.0f;
                    springAnimation.f1764c = true;
                }
                springAnimation.m1243k();
                C3987b.f20750a.m11434a(this, 49);
            } else {
                valueAnimator.setFloatValues(this.f7127e, 0.0f);
                valueAnimator.setDuration(z11 ? 0L : (long) (j11 * this.f7127e));
                boolean z12 = springAnimation.f1767f;
                long j12 = this.f7121Q;
                if (z12) {
                    springAnimation.mo1236c();
                    valueAnimator2.setFloatValues(this.f7128f, 0.0f);
                    valueAnimator2.setDuration(z11 ? 0L : (long) (j12 * this.f7128f));
                } else {
                    valueAnimator2.setFloatValues(1000.0f, 0.0f);
                    valueAnimator2.setDuration(z11 ? 0L : j12);
                }
                valueAnimator2.start();
            }
            valueAnimator.start();
        }
    }

    @Override // p458ta.InterfaceC9782a
    public String getLogTag() {
        return this.f7123a;
    }

    public final int getPaneMode() {
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            return c0214z.m22711getMode91QzYFA();
        }
        AbstractC10659a.m20003d(this, "Floating not added yet");
        return 1;
    }

    @Override // p012ab.InterfaceC0188a, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getPrefix() {
        return "ResultView";
    }

    @Override // p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        C0214z c0214z;
        super.onLayout(z9, i11, i12, i13, i14);
        if (!z9 || (c0214z = this.f7124b) == null) {
            return;
        }
        c0214z.m494j(i11, i12, i13, i14);
    }

    public final void setAllowModes(int i11) {
        AbstractC10659a.m20002c(this, "Custom allowed mode=" + ((Object) C0190b.m462a(i11)));
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.m22712setAllowedModeJ5JjPLc$material_release(i11);
        }
    }

    public final void setBlurDisable(boolean z9) {
        AbstractC10659a.m20002c(this, "setBlurDisable disable=" + z9);
        if (this.f7134m2 != z9) {
            setBlurDisableInternal(z9);
        }
    }

    public final void setBlurMode(int i11) {
        AbstractC10659a.m20002c(this, "setBlurMode " + i11);
        this.f7125c = i11;
    }

    public final void setBottomModeElevationEnabled(boolean z9) {
        AbstractC10659a.m20002c(this, "setBottomModeElevationEnabled enabled=" + z9);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setBottomModeElevationEnabled$material_release(z9);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    public final void setBottomModeTopRoundedCornerEnabled(boolean z9) {
        AbstractC10659a.m20002c(this, "setBottomModeTopRoundedCornerEnabled enabled=" + z9);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setBottomModeTopRoundedCornerEnabled$material_release(z9);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    public final void setContentView(View view) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC10659a.m20002c(this, "setContentView " + view);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setContentView(view);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    public final void setMinimizeBottomInset(int i11) {
        AbstractC10659a.m20002c(this, "setMinimizeBottomInset bottom=" + i11);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setMinimizeBottomInset(i11);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    public final void setMinimizeView(View view) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC10659a.m20002c(this, "setMinimizeView " + view);
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            c0214z.setMinimizeView(view);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    public final void setPaneMode(int i11) {
        AbstractC10659a.m20002c(this, "setPaneMode " + ((Object) C0190b.m462a(i11)));
        C0214z c0214z = this.f7124b;
        if (c0214z != null) {
            C0214z.m485b(c0214z, i11, !(c0214z != null ? c0214z.m493i() : false), 22);
        } else {
            AbstractC10659a.m20003d(this, "Floating not added yet");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingPaneLayout(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i11) {
        AbstractC6405j.m14278f(child, "child");
        addView(child);
    }

    public /* synthetic */ FloatingPaneLayout(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i11, int i12) {
        AbstractC6405j.m14278f(child, "child");
        m3718a(child, new ViewGroup.LayoutParams(i11, i12));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingPaneLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        AbstractC6405j.m14278f(context, "context");
        this.f7123a = "FloatingPaneLayout";
        final int i13 = 2;
        this.f7125c = 2;
        this.f7118H = context.getDrawable(R.drawable.sesl_floating_pane_minimized_icon);
        this.f7119L = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_minimized_size);
        this.f7120M = 150L;
        this.f7121Q = 250L;
        ImageView imageView = new ImageView(context);
        imageView.setBackgroundResource(R.drawable.sesl_floating_pane_pre_docking_effect);
        final int i14 = 1;
        imageView.setClipToOutline(true);
        imageView.setVisibility(8);
        this.f7122V1 = imageView;
        this.f7129h2 = getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_pre_docking_effect_padding);
        this.f7130i2 = getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_background_corner_radius);
        this.f7132k2 = context.getDrawable(R.drawable.sesl_floating_pane_resize_background);
        final int i15 = 0;
        this.f7133l2 = new Point(0, 0);
        this.f7136o2 = new Rect();
        AnimatorSet animatorSet = new AnimatorSet();
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R.animator.pre_docking_effect_show_anim);
        animatorLoadAnimator.setTarget(imageView);
        animatorSet.playTogether(animatorLoadAnimator);
        animatorSet.addListener(new C0194f(this, 1));
        this.f7137p2 = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, R.animator.pre_docking_effect_hide_anim);
        animatorLoadAnimator2.setTarget(imageView);
        animatorSet2.playTogether(animatorLoadAnimator2);
        animatorSet2.addListener(new C0194f(this, 0));
        this.f7138q2 = animatorSet2;
        boolean z9 = AbstractC3904q.f20478a;
        setBlurDisableInternal(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FloatingPaneLayout f563b;

            {
                this.f563b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i16 = i15;
                FloatingPaneLayout floatingPaneLayout = this.f563b;
                switch (i16) {
                    case 0:
                        int i17 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7126d = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    case 1:
                        int i18 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7128f = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    default:
                        int i19 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7127e = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                }
            }
        });
        this.f7139r2 = valueAnimatorOfFloat;
        SpringAnimation springAnimation = new SpringAnimation(new C4946c(4));
        C7476g c7476g = new C7476g();
        springAnimation.f1774u = c7476g;
        c7476g.m16001a(0.75f);
        springAnimation.f1774u.m16002b(256.0f);
        springAnimation.f1774u.f31288i = 1000.0f;
        springAnimation.f1769h = 0.0f;
        springAnimation.f1768g = 1000.0f;
        springAnimation.m1235b(new C0193e(this, 0));
        this.f7141s2 = springAnimation;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1000.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FloatingPaneLayout f563b;

            {
                this.f563b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i16 = i14;
                FloatingPaneLayout floatingPaneLayout = this.f563b;
                switch (i16) {
                    case 0:
                        int i17 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7126d = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    case 1:
                        int i18 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7128f = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    default:
                        int i19 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7127e = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                }
            }
        });
        this.f7142t2 = valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FloatingPaneLayout f563b;

            {
                this.f563b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i16 = i13;
                FloatingPaneLayout floatingPaneLayout = this.f563b;
                switch (i16) {
                    case 0:
                        int i17 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7126d = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    case 1:
                        int i18 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7128f = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                    default:
                        int i19 = FloatingPaneLayout.f7117v2;
                        floatingPaneLayout.f7127e = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        floatingPaneLayout.invalidate();
                        break;
                }
            }
        });
        this.f7143u2 = valueAnimatorOfFloat3;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        AbstractC6405j.m14278f(child, "child");
        AbstractC6405j.m14278f(params, "params");
        m3718a(child, params);
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i11, ViewGroup.LayoutParams params) {
        AbstractC6405j.m14278f(child, "child");
        AbstractC6405j.m14278f(params, "params");
        m3718a(child, params);
    }
}
