package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: androidx.fragment.app.m2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0470m2 {

    /* JADX INFO: renamed from: a */
    public EnumC0486q2 f1985a;

    /* JADX INFO: renamed from: b */
    public EnumC0474n2 f1986b;

    /* JADX INFO: renamed from: c */
    public final Fragment f1987c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f1988d;

    /* JADX INFO: renamed from: e */
    public boolean f1989e;

    /* JADX INFO: renamed from: f */
    public boolean f1990f;

    /* JADX INFO: renamed from: g */
    public boolean f1991g;

    /* JADX INFO: renamed from: h */
    public boolean f1992h;

    /* JADX INFO: renamed from: i */
    public boolean f1993i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f1994j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f1995k;

    /* JADX INFO: renamed from: l */
    public final C0477o1 f1996l;

    public C0470m2(EnumC0486q2 finalState, EnumC0474n2 lifecycleImpact, C0477o1 c0477o1) {
        AbstractC6405j.m14278f(finalState, "finalState");
        AbstractC6405j.m14278f(lifecycleImpact, "lifecycleImpact");
        Fragment fragment = c0477o1.f2024c;
        AbstractC6405j.m14277e(fragment, "getFragment(...)");
        AbstractC6405j.m14278f(finalState, "finalState");
        AbstractC6405j.m14278f(lifecycleImpact, "lifecycleImpact");
        AbstractC6405j.m14278f(fragment, "fragment");
        this.f1985a = finalState;
        this.f1986b = lifecycleImpact;
        this.f1987c = fragment;
        this.f1988d = new ArrayList();
        this.f1993i = true;
        ArrayList arrayList = new ArrayList();
        this.f1994j = arrayList;
        this.f1995k = arrayList;
        this.f1996l = c0477o1;
    }

    /* JADX INFO: renamed from: a */
    public final void m1379a(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        this.f1992h = false;
        if (this.f1989e) {
            return;
        }
        this.f1989e = true;
        if (this.f1994j.isEmpty()) {
            m1380b();
            return;
        }
        for (AbstractC0466l2 abstractC0466l2 : AbstractC7332o.m15762v0(this.f1995k)) {
            abstractC0466l2.getClass();
            if (!abstractC0466l2.f1975b) {
                abstractC0466l2.mo1272b(container);
            }
            abstractC0466l2.f1975b = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1380b() {
        this.f1992h = false;
        if (!this.f1990f) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1990f = true;
            Iterator it = this.f1988d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f1987c.mTransitioning = false;
        this.f1996l.m1399k();
    }

    /* JADX INFO: renamed from: c */
    public final void m1381c(AbstractC0466l2 effect) {
        AbstractC6405j.m14278f(effect, "effect");
        ArrayList arrayList = this.f1994j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            m1380b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1382d(EnumC0486q2 finalState, EnumC0474n2 lifecycleImpact) {
        AbstractC6405j.m14278f(finalState, "finalState");
        AbstractC6405j.m14278f(lifecycleImpact, "lifecycleImpact");
        int i11 = AbstractC0490r2.f2063a[lifecycleImpact.ordinal()];
        Fragment fragment = this.f1987c;
        if (i11 == 1) {
            if (this.f1985a == EnumC0486q2.REMOVED) {
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f1986b + " to ADDING.");
                }
                this.f1985a = EnumC0486q2.VISIBLE;
                this.f1986b = EnumC0474n2.ADDING;
                this.f1993i = true;
                return;
            }
            return;
        }
        if (i11 == 2) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f1985a + " -> REMOVED. mLifecycleImpact  = " + this.f1986b + " to REMOVING.");
            }
            this.f1985a = EnumC0486q2.REMOVED;
            this.f1986b = EnumC0474n2.REMOVING;
            this.f1993i = true;
            return;
        }
        if (i11 != 3) {
            throw new C0436e0(7);
        }
        if (this.f1985a != EnumC0486q2.REMOVED) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f1985a + " -> " + finalState + '.');
            }
            this.f1985a = finalState;
        }
    }

    public final String toString() {
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbM8501r.append(this.f1985a);
        sbM8501r.append(" lifecycleImpact = ");
        sbM8501r.append(this.f1986b);
        sbM8501r.append(" fragment = ");
        sbM8501r.append(this.f1987c);
        sbM8501r.append('}');
        return sbM8501r.toString();
    }
}
