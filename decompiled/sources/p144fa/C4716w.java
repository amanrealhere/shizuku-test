package p144fa;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.AbstractC0585b0;
import androidx.recyclerview.widget.C0610o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p205i.C5543b;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import p546xa.AbstractC12005u0;
import p546xa.EnumC11979h0;

/* JADX INFO: renamed from: fa.w */
/* JADX INFO: loaded from: classes.dex */
public final class C4716w implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23027b;

    public /* synthetic */ C4716w(int i11, Object obj) {
        this.f23026a = i11;
        this.f23027b = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m12188a(Animator animator) {
    }

    /* JADX INFO: renamed from: b */
    private final void m12189b(Animator animator) {
    }

    /* JADX INFO: renamed from: c */
    private final void m12190c(Animator animator) {
    }

    /* JADX INFO: renamed from: d */
    private final void m12191d(Animator animator) {
    }

    /* JADX INFO: renamed from: e */
    private final void m12192e(Animator animator) {
    }

    /* JADX INFO: renamed from: f */
    private final void m12193f(Animator animator) {
    }

    /* JADX INFO: renamed from: g */
    private final void m12194g(Animator animator) {
    }

    /* JADX INFO: renamed from: h */
    private final void m12195h(Animator animator) {
    }

    /* JADX INFO: renamed from: i */
    private final void m12196i(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        switch (this.f23026a) {
            case 0:
            default:
                AbstractC6405j.m14278f(animation, "animation");
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                AbstractC6405j.m14278f(animation, "animation");
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f23027b;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "alphaVI cancel alpha=");
                    sbM19446l.append(abstractC12005u0.getAlpha());
                    sbM19446l.append(" target=");
                    sbM19446l.append(abstractC12005u0.f45569c);
                    sbM19446l.append(' ');
                    sbM19446l.append(AbstractC11819n9.m21124a(abstractC12005u0));
                    sb2.append(sbM19446l.toString());
                    AbstractC10659a.m20000a(abstractC12005u0, sb2.toString());
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        View childAt;
        EnumC11979h0 enumC11979h0;
        switch (this.f23026a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                return;
            case 1:
                ((C5543b) this.f23027b).m13087a(((Float) ((ValueAnimator) animation).getAnimatedValue()).floatValue());
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.f23027b;
                recyclerView.f2836t3 = null;
                recyclerView.f2840u3 = false;
                recyclerView.f2844v3 = false;
                AbstractC0585b0 itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator instanceof C0610o) {
                    ((C0610o) itemAnimator).f3039p = 0;
                }
                recyclerView.invalidate();
                return;
            case 3:
                ViewPager2 viewPager2 = (ViewPager2) this.f23027b;
                if (viewPager2.f3392Q == null || (childAt = viewPager2.f3391M.getChildAt(0)) == null) {
                    return;
                }
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
                childAt.setRotationY(0.0f);
                return;
            case 4:
                AbstractC6405j.m14278f(animation, "animation");
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f23027b;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "alphaVI end alpha=");
                    sbM19446l.append(abstractC12005u0.getAlpha());
                    sbM19446l.append(" target=");
                    sbM19446l.append(abstractC12005u0.f45569c);
                    sbM19446l.append(' ');
                    sbM19446l.append(AbstractC11819n9.m21124a(abstractC12005u0));
                    sb2.append(sbM19446l.toString());
                    AbstractC10659a.m20000a(abstractC12005u0, sb2.toString());
                }
                EnumC11979h0 enumC11979h1 = EnumC11979h0.STATE_NONE;
                Iterator it = abstractC12005u0.f45570d.iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    float alpha = abstractC12005u0.getAlpha();
                    if (alpha == 0.0f) {
                        enumC11979h0 = EnumC11979h0.STATE_HIDE;
                    } else {
                        enumC11979h0 = alpha == 1.0f ? EnumC11979h0.STATE_SHOW : EnumC11979h0.STATE_SHOW;
                    }
                    if (enumC11979h0 != enumC11979h1) {
                        EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_VISIBILITY;
                        if (AbstractC11807m9.m21113a(enumC9711a2)) {
                            StringBuilder sb3 = new StringBuilder("[");
                            sb3.append(enumC9711a2.m18994b());
                            sb3.append("] ");
                            sb3.append("updateVisibleLayoutState " + enumC11979h1 + " -> " + enumC11979h0 + " alpha=" + abstractC12005u0.getAlpha() + ' ' + AbstractC11819n9.m21124a(abstractC12005u0));
                            AbstractC10659a.m20000a(abstractC12005u0, sb3.toString());
                        }
                        throw null;
                    }
                }
                return;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) this.f23027b;
                Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
                if (toolbar$material_release != null) {
                    toolbar$material_release.f1220x2 = floatingToolbarLayout.getAlpha() == 1.0f;
                }
                ActionBarContextView actionModeBarView = floatingToolbarLayout.getActionModeBarView();
                if (actionModeBarView != null) {
                    boolean z9 = !(floatingToolbarLayout.getAlpha() == 1.0f);
                    if (actionModeBarView.f939q2 == z9) {
                        return;
                    }
                    actionModeBarView.f939q2 = z9;
                    return;
                }
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        switch (this.f23026a) {
            case 0:
            case 4:
            default:
                AbstractC6405j.m14278f(animation, "animation");
                break;
            case 1:
            case 2:
            case 3:
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.f23026a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                Object target = ((ObjectAnimator) this.f23027b).getTarget();
                View view = target instanceof View ? (View) target : null;
                if (view != null) {
                    view.setVisibility(0);
                }
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                AbstractC6405j.m14278f(animation, "animation");
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f23027b;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "alphaVI start alpha=");
                    sbM19446l.append(abstractC12005u0.getAlpha());
                    sbM19446l.append(" -> ");
                    sbM19446l.append(abstractC12005u0.f45569c);
                    sbM19446l.append(' ');
                    sbM19446l.append(AbstractC11819n9.m21124a(abstractC12005u0));
                    sb2.append(sbM19446l.toString());
                    AbstractC10659a.m20000a(abstractC12005u0, sb2.toString());
                }
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                break;
        }
    }
}
