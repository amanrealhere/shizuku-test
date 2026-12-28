package p546xa;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingTopLayout$FloatingTopBehavior;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p183h3.AbstractC5299c;
import p183h3.C5302f;
import p453t3.EnumC9711a;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p579ya.C12760a;

/* JADX INFO: renamed from: xa.u0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12005u0 extends AbstractC11977g0 {

    /* JADX INFO: renamed from: d3 */
    public static final /* synthetic */ int f45699d3 = 0;

    /* JADX INFO: renamed from: Z2 */
    public boolean f45700Z2;

    /* JADX INFO: renamed from: a3 */
    public List f45701a3;

    /* JADX INFO: renamed from: b3 */
    public final LinkedHashMap f45702b3;

    /* JADX INFO: renamed from: c3 */
    public boolean f45703c3;

    public AbstractC12005u0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f45700Z2 = true;
        this.f45701a3 = C7339v.f30921a;
        this.f45702b3 = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: v */
    public static void m21419v(FloatingToolbarLayout floatingToolbarLayout, int i11, int i12, String str) {
        C12760a floatingScrollableManager$material_release = floatingToolbarLayout.getFloatingScrollableManager$material_release();
        floatingScrollableManager$material_release.getClass();
        AbstractC10659a.m20000a(floatingScrollableManager$material_release, "applyAvailBound tag=" + str + " topSize=" + i11 + " bottomSize=" + i12 + " dispatchFakeScroll=true");
        LinkedHashMap linkedHashMap = floatingScrollableManager$material_release.f47194e;
        if (linkedHashMap.containsKey(str) && i11 == -1 && i12 == -1) {
        }
        floatingScrollableManager$material_release.m22261e(true);
    }

    /* JADX INFO: renamed from: w */
    public static void m21420w(AbstractC12005u0 abstractC12005u0, boolean z9, int i11) {
        boolean z11 = (i11 & 2) != 0;
        if (abstractC12005u0.f45700Z2) {
            if (abstractC12005u0.f45537A2) {
                abstractC12005u0.m21395q(z9, z11);
                return;
            }
            float f11 = z9 ? 1.0f : 0.0f;
            abstractC12005u0.getProjectionView$material_release().m21440H(true);
            abstractC12005u0.getProjectionView$material_release().m21439G(f11, !z11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        boolean z9 = event.getActionMasked() == 10;
        if (z9 || getAlpha() != 0.0f) {
            this.f45703c3 = !z9;
            return super.dispatchHoverEvent(event);
        }
        if (this.f45703c3) {
            this.f45703c3 = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(event);
            motionEventObtain.setAction(10);
            super.dispatchHoverEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return false;
    }

    @Override // p546xa.AbstractC11977g0, p183h3.InterfaceC5298b
    public AbstractC5299c getBehavior() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new FloatingTopLayout$FloatingTopBehavior(context, getAttrs());
    }

    @Override // p546xa.AbstractC11977g0, p297m.InterfaceC7031a
    public /* bridge */ /* synthetic */ View getBlurTargetView() {
        return null;
    }

    public final boolean getEnablePrjAlphaTransition$material_release() {
        return this.f45700Z2;
    }

    @Override // p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public String getLogTag() {
        return "FloatingTopLayout";
    }

    @Override // p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getPrefix() {
        return "";
    }

    public final List<Integer> getTransparentAppBarStates() {
        return this.f45701a3;
    }

    @Override // p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    @Override // p546xa.AbstractC11977g0, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AppBarLayout appBarLayout;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        C5302f c5302f = layoutParams instanceof C5302f ? (C5302f) layoutParams : null;
        AbstractC5299c abstractC5299c = c5302f != null ? c5302f.f24552a : null;
        FloatingTopLayout$FloatingTopBehavior floatingTopLayout$FloatingTopBehavior = abstractC5299c instanceof FloatingTopLayout$FloatingTopBehavior ? (FloatingTopLayout$FloatingTopBehavior) abstractC5299c : null;
        if (floatingTopLayout$FloatingTopBehavior != null) {
            C12003t0 c12003t0 = floatingTopLayout$FloatingTopBehavior.f7114c;
            if (c12003t0 != null && (appBarLayout = floatingTopLayout$FloatingTopBehavior.f7112a) != null) {
                EnumC9711a category = EnumC9711a.APPBAR_API;
                AbstractC6405j.m14278f(category, "category");
                if (AbstractC11807m9.m21113a(category)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(category.m18994b());
                    sb2.append("] ");
                    int i11 = AppBarLayout.f6851U2;
                    sb2.append("seslRemoveAppBarStateChangedListener(listener=" + c12003t0 + ")");
                    Log.d("AppBarLayout", sb2.toString());
                }
                ArrayList arrayList = appBarLayout.f6869O2;
                if (arrayList != null) {
                    arrayList.remove(c12003t0);
                }
            }
            floatingTopLayout$FloatingTopBehavior.f7114c = null;
            floatingTopLayout$FloatingTopBehavior.f7112a = null;
            floatingTopLayout$FloatingTopBehavior.f7113b = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // p546xa.AbstractC11977g0, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        if (z9) {
            mo3711d();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i11) {
        AbstractC6405j.m14278f(changedView, "changedView");
        super.onVisibilityChanged(changedView, i11);
        if (changedView.equals(this)) {
            mo3711d();
        }
    }

    public final void setEnablePrjAlphaTransition$material_release(boolean z9) {
        this.f45700Z2 = z9;
    }

    public final void setTransparentOnAppBarStates(List<Integer> appBarStates) {
        AbstractC6405j.m14278f(appBarStates, "appBarStates");
        AbstractC10659a.m20002c(this, "setTransparentOnAppBarStates appBarStates:" + appBarStates);
        if (AbstractC6405j.m14274b(this.f45701a3, appBarStates)) {
            return;
        }
        this.f45701a3 = AbstractC7332o.m15762v0(appBarStates);
        if (appBarStates.isEmpty()) {
            setAlpha(1.0f);
            return;
        }
        AppBarLayout appBarLayout$material_release = getAppBarLayout$material_release();
        if (appBarLayout$material_release != null) {
            setAlpha(appBarStates.contains(Integer.valueOf(appBarLayout$material_release.f6872Q2.f22831b)) ? 0.0f : 1.0f);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m21421x(int i11, boolean z9) {
        if (!this.f45701a3.isEmpty()) {
            float f11 = this.f45701a3.contains(Integer.valueOf(i11)) ? 0.0f : 1.0f;
            animate().cancel();
            if (!z9 || getSkipAnimation$material_release()) {
                setAlpha(f11);
            } else {
                animate().alpha(f11).setDuration(f11 == 0.0f ? getCurrentAnimationConfig$material_release().f45511e : getCurrentAnimationConfig$material_release().f45509c).setInterpolator(getCurrentAnimationConfig$material_release().f45510d).start();
            }
        }
        LinkedHashMap linkedHashMap = this.f45702b3;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            View viewFindViewById = findViewById(iIntValue);
            if (viewFindViewById != null) {
                float f12 = list.contains(Integer.valueOf(i11)) ? 0.0f : 1.0f;
                viewFindViewById.animate().cancel();
                if (!z9 || getSkipAnimation$material_release()) {
                    viewFindViewById.setAlpha(f12);
                } else {
                    viewFindViewById.animate().alpha(f12).setDuration(f12 == 0.0f ? getCurrentAnimationConfig$material_release().f45511e : getCurrentAnimationConfig$material_release().f45509c).setInterpolator(getCurrentAnimationConfig$material_release().f45510d).start();
                }
            }
        }
    }
}
