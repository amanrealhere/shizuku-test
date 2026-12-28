package bb;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p012ab.C0191c;
import p012ab.C0214z;
import p090db.C3986a;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11935x5;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12614rd;
import p578y9.AbstractC12755zb;

/* JADX INFO: renamed from: bb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1094c extends AbstractC1093b {

    /* JADX INFO: renamed from: k2 */
    public final Context f4899k2;

    /* JADX INFO: renamed from: l2 */
    public final C0099k f4900l2;

    /* JADX INFO: renamed from: m2 */
    public final int f4901m2;

    /* JADX INFO: renamed from: n2 */
    public final String f4902n2;

    /* JADX INFO: renamed from: o2 */
    public final int f4903o2;

    /* JADX INFO: renamed from: p2 */
    public int f4904p2;

    /* JADX INFO: renamed from: q2 */
    public int f4905q2;

    public C1094c(Context context, C3986a c3986a, C0099k c0099k, int i11) {
        super(4, c3986a);
        this.f4899k2 = context;
        this.f4900l2 = c0099k;
        this.f4901m2 = i11;
        this.f4902n2 = "FloatingBehavior";
        this.f4903o2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_untouchable_area_padding);
        this.f4892d = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_floating_mode_min_width);
        this.f4893e = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_floating_mode_min_height);
        this.f4885V1 = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_minimize_default_width);
        this.f4896i2 = m2748l();
        this.f4895h2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_floating_mode_minimize_default_height);
        m2758K();
        this.f4904p2 = (AbstractC11935x5.m21320c(context) - mo2737n()) / 2;
        this.f4905q2 = (AbstractC11935x5.m21319b(context) - mo2749m()) / 2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: C */
    public final void mo2743C(boolean z9, C0214z c0214z) {
        super.mo2743C(z9, c0214z);
        boolean z11 = this.f4897j2;
        Context context = this.f4899k2;
        float dimension = z11 ? context.getResources().getDimension(R.dimen.sesl_floating_pane_minimized_background_corner_radius) : context.getResources().getDimension(R.dimen.sesl_floating_pane_background_corner_radius);
        Drawable background = c0214z.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(dimension);
        }
        AbstractC12614rd.m22143a(c0214z, context, dimension, AbstractC11782k8.m21089a(context));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: D */
    public final boolean mo2724D(C0214z c0214z, MotionEvent motionEvent) {
        if (this.f4897j2) {
            return false;
        }
        float y6 = motionEvent.getY();
        int i11 = this.f4901m2;
        float f11 = i11;
        return y6 < f11 || motionEvent.getY() > ((float) (c0214z.getHeight() - i11)) || motionEvent.getX() < f11 || motionEvent.getX() > ((float) (c0214z.getWidth() - i11));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: E */
    public final void mo2725E(View parent) {
        float dimension;
        AbstractC6405j.m14278f(parent, "parent");
        TypedValue typedValue = new TypedValue();
        int width = parent.getWidth();
        int height = parent.getHeight();
        m2758K();
        parent.getResources().getValue(R.dimen.sesl_floating_pane_floating_mode_max_width, typedValue, true);
        if (typedValue.type == 4) {
            dimension = typedValue.getFloat() * width;
        } else {
            dimension = parent.getResources().getDimension(R.dimen.sesl_floating_pane_floating_mode_max_width);
        }
        this.f4898s = (int) dimension;
        this.f4881H = height;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: G */
    public final void mo2727G(View view) {
        AbstractC6405j.m14278f(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 51;
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: I */
    public final void mo2729I(C0214z c0214z, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        C0099k c0099k = this.f4900l2;
        if (action == 0) {
            if (this.f4897j2) {
                c0099k.m305A(2);
            } else {
                float y6 = motionEvent.getY();
                int i11 = this.f4901m2;
                float f11 = i11;
                C0191c c0191c = y6 < f11 ? new C0191c(2) : null;
                if (motionEvent.getY() > c0214z.getHeight() - i11 || motionEvent.getX() > c0214z.getWidth() - i11 || motionEvent.getX() < f11) {
                    c0191c = new C0191c(3);
                }
                if (c0191c != null) {
                    c0099k.m305A(c0191c.f561a);
                }
            }
        }
        if (action == 1 || action == 3) {
            c0099k.m305A(1);
        }
    }

    /* JADX INFO: renamed from: J */
    public final Rect m2757J(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        Rect rect = new Rect();
        AbstractC12308ac.m21837a(rect, parent);
        int i11 = this.f4903o2;
        rect.inset(i11, i11);
        return rect;
    }

    /* JADX INFO: renamed from: K */
    public final void m2758K() {
        Number numberValueOf;
        TypedValue typedValue = new TypedValue();
        Context context = this.f4899k2;
        int iM21320c = AbstractC11935x5.m21320c(context);
        int iM21319b = AbstractC11935x5.m21319b(context);
        float fM21318a = AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_floating_mode_default_height, 0.48f);
        AbstractC6405j.m14278f(context, "<this>");
        context.getResources().getValue(R.dimen.sesl_floating_pane_floating_mode_default_width, typedValue, true);
        if (typedValue.type == 4) {
            numberValueOf = Float.valueOf(typedValue.getFloat() * iM21320c);
        } else {
            numberValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_floating_mode_default_width));
        }
        this.f4883M = numberValueOf.intValue();
        this.f4886X = (int) (iM21319b * fM21318a);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: a */
    public final int mo2730a() {
        return AbstractC11782k8.m21089a(this.f4899k2) ? R.drawable.sesl_floating_pane_background_floating : R.drawable.sesl_floating_pane_background_floating_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: f */
    public final AnimatorSet mo2745f(Context context, C0214z c0214z) {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R.animator.floating_hide_anim);
        animatorLoadAnimator.setTarget(c0214z);
        animatorSet.playTogether(animatorLoadAnimator);
        return animatorSet;
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return this.f4902n2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: i */
    public final int mo2735i() {
        return AbstractC11782k8.m21089a(this.f4899k2) ? R.layout.sesl_floating_pane_menu_floating : R.layout.sesl_floating_pane_menu_floating_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: k */
    public final Rect mo2736k(Rect from, boolean z9) {
        AbstractC6405j.m14278f(from, "from");
        Rect rect = new Rect(from);
        if (z9) {
            rect.right = m2748l() + from.left;
            rect.bottom = from.top + this.f4895h2;
            this.f4883M = from.width();
            this.f4886X = from.height();
            return rect;
        }
        rect.right = m2747j() + from.left;
        rect.bottom = this.f4893e + from.top;
        this.f4883M = m2747j();
        this.f4886X = this.f4893e;
        return rect;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: o */
    public final int mo2738o() {
        return 0;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: p */
    public final AnimatorSet mo2750p(Context context, C0214z target) {
        AbstractC6405j.m14278f(target, "target");
        AnimatorSet animatorSet = new AnimatorSet();
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R.animator.floating_show_anim);
        animatorLoadAnimator.setTarget(target);
        animatorSet.playTogether(animatorLoadAnimator);
        return animatorSet;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: r */
    public final Rect mo2740r(View view, boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        Rect rect = new Rect();
        rect.right = view.getWidth();
        rect.bottom = view.getHeight();
        int i11 = this.f4904p2;
        rect.left = i11;
        rect.top = this.f4905q2;
        rect.right = i11 + (this.f4897j2 ? m2748l() : mo2737n());
        rect.bottom = rect.top + (this.f4897j2 ? this.f4895h2 : mo2749m());
        if (z9) {
            AbstractC12755zb.m22256a(rect, m2757J(view));
        }
        return rect;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: s */
    public final void mo2751s(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        mo2725E(parent);
        this.f4904p2 = (parent.getWidth() - mo2737n()) / 2;
        this.f4905q2 = (parent.getHeight() - mo2749m()) / 2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: t */
    public final boolean mo2741t(Rect newRect) {
        AbstractC6405j.m14278f(newRect, "newRect");
        return newRect.width() <= m2747j() && newRect.height() <= this.f4893e;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: u */
    public final boolean mo2752u() {
        return true;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: v */
    public final boolean mo2753v(Context context) {
        int iM21320c = AbstractC11935x5.m21320c(context);
        float f11 = SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold;
        return iM21320c >= ((int) (Resources.getSystem().getDisplayMetrics().density * f11)) && AbstractC11935x5.m21319b(context) >= ((int) (f11 * Resources.getSystem().getDisplayMetrics().density));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: w */
    public final void mo2754w(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        float f11 = this.f4888Z;
        if (f11 != -1.0f && f11 != -1.0f && parent.getWidth() > 0 && parent.getHeight() > 0) {
            int iM2748l = this.f4897j2 ? m2748l() : mo2737n();
            int iMo2749m = this.f4897j2 ? this.f4895h2 : mo2749m();
            this.f4904p2 = (int) ((parent.getWidth() - iM2748l) * this.f4887Y);
            this.f4905q2 = (int) ((parent.getHeight() - iMo2749m) * this.f4888Z);
            return;
        }
        this.f4887Y = -1.0f;
        this.f4888Z = -1.0f;
        AbstractC10659a.m20001b(this, "loadState fail: posRatio=(" + this.f4887Y + ArcCommonLog.TAG_COMMA + this.f4888Z + ") parent=(" + parent.getWidth() + ArcCommonLog.TAG_COMMA + parent.getHeight() + ')');
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: x */
    public final void mo2755x(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        if (parent.getWidth() > 0 && parent.getHeight() > 0) {
            int iM2748l = this.f4897j2 ? m2748l() : mo2737n();
            int iMo2749m = this.f4897j2 ? this.f4895h2 : mo2749m();
            this.f4887Y = this.f4904p2 / (parent.getWidth() - iM2748l);
            this.f4888Z = this.f4905q2 / (parent.getHeight() - iMo2749m);
            return;
        }
        this.f4887Y = -1.0f;
        this.f4888Z = -1.0f;
        AbstractC10659a.m20001b(this, "saveState fail: parent size is wrong (" + parent.getWidth() + ArcCommonLog.TAG_COMMA + parent.getHeight() + ')');
    }
}
