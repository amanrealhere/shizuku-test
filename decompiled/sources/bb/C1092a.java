package bb;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p012ab.C0214z;
import p090db.C3986a;
import p257k3.AbstractC6317a;
import p315n4.C7476g;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11935x5;

/* JADX INFO: renamed from: bb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1092a extends AbstractC1093b {

    /* JADX INFO: renamed from: k2 */
    public final Context f4866k2;

    /* JADX INFO: renamed from: l2 */
    public final C0099k f4867l2;

    /* JADX INFO: renamed from: m2 */
    public final int f4868m2;

    /* JADX INFO: renamed from: n2 */
    public final String f4869n2;

    /* JADX INFO: renamed from: o2 */
    public final int f4870o2;

    /* JADX INFO: renamed from: p2 */
    public final int f4871p2;

    /* JADX INFO: renamed from: q2 */
    public Range f4872q2;

    /* JADX INFO: renamed from: r2 */
    public Range f4873r2;

    /* JADX INFO: renamed from: s2 */
    public Range f4874s2;

    /* JADX INFO: renamed from: t2 */
    public final int f4875t2;

    /* JADX INFO: renamed from: u2 */
    public int f4876u2;

    /* JADX INFO: renamed from: v2 */
    public final int f4877v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f4878w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f4879x2;

    /* JADX INFO: renamed from: y2 */
    public final int f4880y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092a(Context context, C3986a callBackNotifier, C0099k viewModel, int i11) {
        super(1, callBackNotifier);
        AbstractC6405j.m14278f(callBackNotifier, "callBackNotifier");
        AbstractC6405j.m14278f(viewModel, "viewModel");
        this.f4866k2 = context;
        this.f4867l2 = viewModel;
        this.f4868m2 = i11;
        this.f4869n2 = "BottomBehavior";
        Resources resources = context.getResources();
        this.f4870o2 = resources.getDimensionPixelSize(R.dimen.sesl_floating_pane_bottom_mode_max_height_top_padding);
        this.f4871p2 = resources.getDimensionPixelSize(R.dimen.sesl_floating_pane_bottom_mode_max_height_top_padding_small_screen);
        this.f4872q2 = new Range(-1, -1);
        this.f4873r2 = new Range(-1, -1);
        this.f4874s2 = new Range(-1, Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE));
        this.f4875t2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_bottom_mode_most_min_height);
        this.f4877v2 = resources.getDimensionPixelSize(R.dimen.sesl_floating_pane_background_corner_radius);
        this.f4878w2 = true;
        this.f4879x2 = true;
        this.f4892d = 0;
        this.f4895h2 = resources.getDimensionPixelSize(R.dimen.sesl_floating_pane_bottom_mode_minimize_default_height);
        this.f4886X = (int) (AbstractC11935x5.m21319b(context) * AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_bottom_mode_default_height, 0.45f));
        this.f4880y2 = -1;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: A */
    public final void mo2722A(Integer num) {
        AbstractC10659a.m20000a(this, "Custom Min Width can't change in this Mode");
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: B */
    public final void mo2723B(Integer num) {
        AbstractC10659a.m20000a(this, "Custom Width can't change in this Mode");
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: D */
    public final boolean mo2724D(C0214z c0214z, MotionEvent motionEvent) {
        return motionEvent.getY() < ((float) this.f4868m2);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: E */
    public final void mo2725E(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        int height = parent.getHeight();
        Context context = this.f4866k2;
        Configuration configuration = context.getResources().getConfiguration();
        AbstractC6405j.m14277e(configuration, "getConfiguration(...)");
        boolean z9 = configuration.screenWidthDp < 401 && configuration.screenHeightDp < 442;
        this.f4881H = height - (z9 ? this.f4871p2 : this.f4870o2);
        int iM21319b = (int) (AbstractC11935x5.m21319b(context) * AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_bottom_mode_default_height, 0.45f));
        this.f4886X = iM21319b;
        if (z9) {
            this.f4886X = this.f4881H;
        } else {
            int i11 = this.f4881H;
            int i12 = this.f4875t2;
            if (i11 < i12 || iM21319b >= i12) {
                this.f4886X = iM21319b;
            } else {
                this.f4886X = i12;
            }
        }
        int i13 = (height - this.f4895h2) - this.f4876u2;
        if (i13 < 0) {
            i13 = 0;
        }
        this.f4874s2 = new Range(Integer.valueOf(i13), Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE));
        int iIntValue = ((Number) this.f4874s2.getLower()).intValue() - this.f4895h2;
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        this.f4873r2 = new Range(Integer.valueOf(iIntValue), this.f4874s2.getLower());
        int i14 = (height - this.f4881H) + this.f4895h2;
        this.f4872q2 = new Range(0, Integer.valueOf(i14 >= 0 ? i14 : 0));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: F */
    public final void mo2726F(View divider, int i11) {
        AbstractC6405j.m14278f(divider, "divider");
        divider.setVisibility(0);
        if (this.f4878w2) {
            divider.setBackgroundResource(R.drawable.sesl_floating_pane_background_bottom_divider);
            ViewGroup.LayoutParams layoutParams = divider.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = this.f4877v2;
            layoutParams2.gravity = 48;
            divider.setLayoutParams(layoutParams2);
            return;
        }
        divider.setBackgroundResource(R.color.sesl_floating_pane_background_divider_color);
        ViewGroup.LayoutParams layoutParams3 = divider.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.width = -1;
        layoutParams4.height = i11;
        layoutParams4.gravity = 48;
        divider.setLayoutParams(layoutParams4);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: G */
    public final void mo2727G(View view) {
        AbstractC6405j.m14278f(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = this.f4880y2;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 80;
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: H */
    public final boolean mo2728H(C0214z c0214z) {
        if (!this.f4897j2) {
            if (this.f4881H <= 0) {
                Object parent = c0214z.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view != null && view.getHeight() > 0) {
                    mo2725E(view);
                }
            }
            int i11 = this.f4881H;
            int i12 = this.f4875t2;
            boolean z9 = i11 < i12;
            mo2743C(z9, c0214z);
            StringBuilder sb2 = new StringBuilder("updateMinimize maxHeight(");
            AbstractC6317a.m14178v(sb2, this.f4881H, ") < mostMinHeight(", i12, ") -> setMinimize(");
            sb2.append(z9);
            sb2.append(')');
            AbstractC10659a.m20000a(this, sb2.toString());
            return true;
        }
        return false;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: I */
    public final void mo2729I(C0214z c0214z, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        C0099k c0099k = this.f4867l2;
        if (action == 0) {
            c0099k.m305A(motionEvent.getY() < ((float) this.f4868m2) ? 3 : 1);
        }
        if (action == 1 || action == 3) {
            c0099k.m305A(1);
        }
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: a */
    public final int mo2730a() {
        boolean z9 = this.f4878w2;
        Context context = this.f4866k2;
        if (z9) {
            return AbstractC11782k8.m21089a(context) ? R.drawable.sesl_floating_pane_background_bottom : R.drawable.sesl_floating_pane_background_bottom_dark;
        }
        return AbstractC11782k8.m21089a(context) ? R.drawable.sesl_floating_pane_background_bottom_square : R.drawable.sesl_floating_pane_background_bottom_square_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: c */
    public final Integer mo2731c() {
        return null;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: d */
    public final Integer mo2732d() {
        return null;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: e */
    public final Integer mo2733e() {
        return null;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: g */
    public final SpringAnimation mo2734g(Context context, C0214z c0214z) {
        SpringAnimation springAnimation = new SpringAnimation(c0214z, DynamicAnimation.f1755n);
        C7476g c7476g = new C7476g();
        c7476g.m16001a(1.0f);
        c7476g.m16002b(361.0f);
        c7476g.f31288i = c0214z.getHeight();
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(0.0f);
        return springAnimation;
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return this.f4869n2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: i */
    public final int mo2735i() {
        return AbstractC11782k8.m21089a(this.f4866k2) ? R.layout.sesl_floating_pane_menu_bottom : R.layout.sesl_floating_pane_menu_bottom_dark;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: k */
    public final Rect mo2736k(Rect from, boolean z9) {
        AbstractC6405j.m14278f(from, "from");
        Rect rect = new Rect(from);
        if (!z9) {
            rect.top = rect.bottom - mo2749m();
            return rect;
        }
        Object lower = this.f4874s2.getLower();
        AbstractC6405j.m14277e(lower, "getLower(...)");
        rect.top = ((Number) lower).intValue();
        return rect;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: n */
    public final int mo2737n() {
        return this.f4880y2;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: o */
    public final int mo2738o() {
        return 13;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: q */
    public final SpringAnimation mo2739q(Context context, C0214z target) {
        AbstractC6405j.m14278f(target, "target");
        SpringAnimation springAnimation = new SpringAnimation(target, DynamicAnimation.f1755n);
        C7476g c7476g = new C7476g();
        c7476g.m16001a(1.0f);
        c7476g.m16002b(361.0f);
        c7476g.f31288i = 0.0f;
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(mo2749m());
        return springAnimation;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: r */
    public final Rect mo2740r(View view, boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        Rect rect = new Rect();
        rect.right = view.getWidth();
        int height = view.getHeight();
        rect.bottom = height;
        rect.top = height - (this.f4897j2 ? this.f4895h2 + this.f4876u2 : mo2749m());
        return rect;
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: t */
    public final boolean mo2741t(Rect newRect) {
        AbstractC6405j.m14278f(newRect, "newRect");
        return this.f4873r2.contains(Integer.valueOf(newRect.top));
    }

    @Override // bb.AbstractC1093b
    /* JADX INFO: renamed from: z */
    public final void mo2742z(Integer num) {
        AbstractC10659a.m20000a(this, "Custom Max Width can't change in this Mode");
    }
}
