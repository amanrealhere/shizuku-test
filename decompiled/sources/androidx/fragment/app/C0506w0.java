package androidx.fragment.app;

import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p039c.AbstractC1258t;
import p039c.C1235a;

/* JADX INFO: renamed from: androidx.fragment.app.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0506w0 extends AbstractC1258t {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0441f1 f2089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0506w0(AbstractC0441f1 abstractC0441f1) {
        super(false);
        this.f2089d = abstractC0441f1;
    }

    @Override // p039c.AbstractC1258t
    /* JADX INFO: renamed from: a */
    public final void mo1446a() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        AbstractC0441f1 abstractC0441f1 = this.f2089d;
        if (zM1276J) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + abstractC0441f1);
        }
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + abstractC0441f1.f1877h);
        }
        C0419a c0419a = abstractC0441f1.f1877h;
        if (c0419a != null) {
            c0419a.f1795s = false;
            c0419a.m1252d();
            C0419a c0419a2 = abstractC0441f1.f1877h;
            RunnableC0502v runnableC0502v = new RunnableC0502v(4, abstractC0441f1);
            if (c0419a2.f1793q == null) {
                c0419a2.f1793q = new ArrayList();
            }
            c0419a2.f1793q.add(runnableC0502v);
            abstractC0441f1.f1877h.m1253e();
            abstractC0441f1.f1878i = true;
            abstractC0441f1.m1331z(true);
            abstractC0441f1.m1283D();
            abstractC0441f1.f1878i = false;
            abstractC0441f1.f1877h = null;
        }
    }

    @Override // p039c.AbstractC1258t
    /* JADX INFO: renamed from: b */
    public final void mo1447b() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        AbstractC0441f1 abstractC0441f1 = this.f2089d;
        if (zM1276J) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + abstractC0441f1);
        }
        C0506w0 c0506w0 = abstractC0441f1.f1879j;
        ArrayList arrayList = abstractC0441f1.f1883n;
        abstractC0441f1.f1878i = true;
        abstractC0441f1.m1331z(true);
        abstractC0441f1.f1878i = false;
        if (abstractC0441f1.f1877h == null) {
            if (c0506w0.f5230a) {
                if (AbstractC0441f1.m1276J(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                abstractC0441f1.m1291P();
                return;
            } else {
                if (AbstractC0441f1.m1276J(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                abstractC0441f1.f1876g.m2990c();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC0441f1.m1275E(abstractC0441f1.f1877h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = abstractC0441f1.f1877h.f1777a.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((C0485q1) it3.next()).f2050b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        for (C0479p c0479p : abstractC0441f1.m1311f(new ArrayList(Collections.singletonList(abstractC0441f1.f1877h)), 0, 1)) {
            ArrayList arrayList2 = c0479p.f2029c;
            if (AbstractC0441f1.m1276J(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            for (C0470m2 c0470m2 : AbstractC7332o.m15762v0(arrayList2)) {
                if (c0470m2.f1987c.mView == null) {
                    Log.w("FragmentManager", "SpecialEffectsController: Completing stale " + c0470m2 + " because its fragment no longer has a view");
                    c0470m2.f1993i = false;
                    c0470m2.m1380b();
                }
            }
            c0479p.m1417l(arrayList2);
            c0479p.m1411c(arrayList2);
        }
        Iterator it4 = abstractC0441f1.f1877h.f1777a.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = ((C0485q1) it4.next()).f2050b;
            if (fragment2 != null && fragment2.mContainer == null) {
                abstractC0441f1.m1312g(fragment2).m1399k();
            }
        }
        abstractC0441f1.f1877h = null;
        abstractC0441f1.m1310e0();
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + c0506w0.f5230a + " for  FragmentManager " + abstractC0441f1);
        }
    }

    @Override // p039c.AbstractC1258t
    /* JADX INFO: renamed from: c */
    public final void mo1448c(C1235a backEvent) {
        boolean zM1276J = AbstractC0441f1.m1276J(2);
        AbstractC0441f1 abstractC0441f1 = this.f2089d;
        if (zM1276J) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + abstractC0441f1);
        }
        if (abstractC0441f1.f1877h != null) {
            for (C0479p c0479p : abstractC0441f1.m1311f(new ArrayList(Collections.singletonList(abstractC0441f1.f1877h)), 0, 1)) {
                c0479p.getClass();
                AbstractC6405j.m14278f(backEvent, "backEvent");
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f5171c);
                }
                ArrayList arrayList = c0479p.f2029c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC7337t.m15788r(arrayList2, ((C0470m2) it.next()).f1995k);
                }
                List listM15762v0 = AbstractC7332o.m15762v0(AbstractC7332o.m15711A0(arrayList2));
                int size = listM15762v0.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((AbstractC0466l2) listM15762v0.get(i11)).mo1333d(backEvent, c0479p.f2027a);
                }
            }
            Iterator it2 = abstractC0441f1.f1883n.iterator();
            if (it2.hasNext()) {
                throw AbstractC2834b.m8490g(it2);
            }
        }
    }

    @Override // p039c.AbstractC1258t
    /* JADX INFO: renamed from: d */
    public final void mo1449d(C1235a c1235a) {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        AbstractC0441f1 abstractC0441f1 = this.f2089d;
        if (zM1276J) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + abstractC0441f1);
        }
        abstractC0441f1.m1328w();
        abstractC0441f1.m1329x(new C0437e1(abstractC0441f1), false);
    }
}
