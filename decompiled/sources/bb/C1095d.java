package bb;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p012ab.C0214z;
import p090db.C3986a;
import p315n4.C7476g;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11935x5;

/* JADX INFO: renamed from: bb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1095d extends AbstractC1093b {

    /* JADX INFO: renamed from: k2 */
    public final Context f4906k2;

    /* JADX INFO: renamed from: l2 */
    public final C0099k f4907l2;

    /* JADX INFO: renamed from: m2 */
    public final int f4908m2;

    /* JADX INFO: renamed from: n2 */
    public final String f4909n2;

    /* JADX INFO: renamed from: o2 */
    public final int f4910o2;

    /* JADX INFO: renamed from: p2 */
    public final int f4911p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f4912q2;

    public C1095d(Context context, C3986a c3986a, C0099k c0099k, int i11) {
        super(2, c3986a);
        this.f4906k2 = context;
        this.f4907l2 = c0099k;
        this.f4908m2 = i11;
        this.f4909n2 = "SideBehavior";
        this.f4910o2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_side_mode_most_min_width);
        this.f4883M = (int) (AbstractC11935x5.m21320c(context) * AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_side_mode_default_width, 0.45f));
        this.f4911p2 = -1;
        this.f4912q2 = true;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: D */
    public final boolean mo2724D(C0214z c0214z, MotionEvent motionEvent) {
        return motionEvent.getY() < ((float) this.f4908m2) || m2759J(c0214z, motionEvent);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: E */
    public final void mo2725E(View parent) {
        float dimension;
        AbstractC6405j.m14278f(parent, "parent");
        TypedValue typedValue = new TypedValue();
        int width = parent.getWidth();
        Context context = this.f4906k2;
        int iM21320c = AbstractC11935x5.m21320c(context);
        TypedValue typedValue2 = new TypedValue();
        parent.getResources().getValue(R.dimen.sesl_floating_pane_side_mode_min_width, typedValue2, true);
        float f11 = typedValue2.type == 4 ? typedValue2.getFloat() : 0.3f;
        this.f4883M = (int) (AbstractC11935x5.m21320c(context) * AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_side_mode_default_width, 0.45f));
        this.f4892d = (int) (iM21320c * f11);
        int iM2747j = m2747j();
        int i11 = this.f4910o2;
        if (iM2747j < i11) {
            this.f4892d = i11;
        }
        parent.getResources().getValue(R.dimen.sesl_floating_pane_side_mode_max_width, typedValue, true);
        if (typedValue.type == 4) {
            dimension = typedValue.getFloat() * width;
        } else {
            dimension = parent.getResources().getDimension(R.dimen.sesl_floating_pane_side_mode_max_width);
        }
        this.f4898s = (int) dimension;
        this.f4912q2 = !(parent.getLayoutDirection() == 1);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: F */
    public final void mo2726F(View divider, int i11) {
        AbstractC6405j.m14278f(divider, "divider");
        divider.setVisibility(0);
        divider.setBackgroundResource(R.color.sesl_floating_pane_background_divider_color);
        ViewGroup.LayoutParams layoutParams = divider.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = i11;
        layoutParams2.height = -1;
        layoutParams2.gravity = 8388611;
        divider.setLayoutParams(layoutParams2);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: G */
    public final void mo2727G(View view) {
        AbstractC6405j.m14278f(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = this.f4911p2;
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
        C0099k c0099k = this.f4907l2;
        if (action == 0) {
            c0099k.m305A(m2759J(c0214z, motionEvent) ? 3 : 1);
        }
        if (action == 1 || action == 3) {
            c0099k.m305A(1);
        }
    }

    /* JADX INFO: renamed from: J */
    public final boolean m2759J(C0214z c0214z, MotionEvent motionEvent) {
        boolean z9 = this.f4912q2;
        int i11 = this.f4908m2;
        if (z9) {
            return motionEvent.getX() < ((float) i11);
        }
        return motionEvent.getX() > ((float) (c0214z.getWidth() - i11));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: a */
    public final int mo2730a() {
        if (AbstractC11782k8.m21089a(this.f4906k2)) {
            return this.f4912q2 ? R.drawable.sesl_floating_pane_background_side_right : R.drawable.sesl_floating_pane_background_side_left;
        }
        return this.f4912q2 ? R.drawable.sesl_floating_pane_background_side_right_dark : R.drawable.sesl_floating_pane_background_side_left_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: b */
    public final Integer mo2744b() {
        return null;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: g */
    public final SpringAnimation mo2734g(Context context, C0214z c0214z) {
        SpringAnimation springAnimation = new SpringAnimation(c0214z, DynamicAnimation.f1754m);
        C7476g c7476g = new C7476g();
        c7476g.m16001a(1.0f);
        c7476g.m16002b(361.0f);
        c7476g.f31288i = this.f4912q2 ? c0214z.getWidth() : -c0214z.getWidth();
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(0.0f);
        return springAnimation;
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return this.f4909n2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: i */
    public final int mo2735i() {
        return AbstractC11782k8.m21089a(this.f4906k2) ? R.layout.sesl_floating_pane_menu_side : R.layout.sesl_floating_pane_menu_side_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: m */
    public final int mo2749m() {
        return this.f4911p2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: o */
    public final int mo2738o() {
        return (this.f4912q2 ? 4 : 1) | 10;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: q */
    public final SpringAnimation mo2739q(Context context, C0214z target) {
        AbstractC6405j.m14278f(target, "target");
        SpringAnimation springAnimation = new SpringAnimation(target, DynamicAnimation.f1754m);
        C7476g c7476g = new C7476g();
        c7476g.m16001a(1.0f);
        c7476g.m16002b(361.0f);
        c7476g.f31288i = 0.0f;
        springAnimation.f1774u = c7476g;
        boolean z9 = this.f4912q2;
        float fMo2737n = mo2737n();
        if (!z9) {
            fMo2737n = -fMo2737n;
        }
        springAnimation.m1240h(fMo2737n);
        return springAnimation;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: r */
    public final Rect mo2740r(View view, boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        Rect rect = new Rect();
        rect.right = view.getWidth();
        rect.bottom = view.getHeight();
        if (this.f4912q2) {
            rect.left = view.getWidth() - mo2737n();
            return rect;
        }
        rect.right = mo2737n();
        return rect;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: y */
    public final void mo2756y(Integer num) {
        AbstractC10659a.m20000a(this, "custom Height can't change in this Mode");
    }
}
