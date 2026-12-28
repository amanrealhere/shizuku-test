package p279l6;

import ac.C0222h;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.AbstractC0513y1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.RunnableC0467m;
import androidx.fragment.app.RunnableC0502v;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import j20.C6010m;
import java.util.ArrayList;

/* JADX INFO: renamed from: l6.m */
/* JADX INFO: loaded from: classes.dex */
public class C6643m extends AbstractC0513y1 {
    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: a */
    public final void mo1452a(View view, Object obj) {
        ((AbstractC6651u) obj).mo14701b(view);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: b */
    public final void mo1453b(Object obj, ArrayList arrayList) {
        AbstractC6651u abstractC6651u = (AbstractC6651u) obj;
        if (abstractC6651u == null) {
            return;
        }
        int i11 = 0;
        if (abstractC6651u instanceof C6623b0) {
            C6623b0 c6623b0 = (C6623b0) abstractC6651u;
            int size = c6623b0.f28928w2.size();
            while (i11 < size) {
                mo1453b(c6623b0.m14700X(i11), arrayList);
                i11++;
            }
            return;
        }
        if (AbstractC0513y1.m1475k(abstractC6651u.f29016e) && AbstractC0513y1.m1475k(abstractC6651u.f29017f)) {
            int size2 = arrayList.size();
            while (i11 < size2) {
                abstractC6651u.mo14701b((View) arrayList.get(i11));
                i11++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: c */
    public final void mo1476c(Object obj) {
        C6648r c6648r = (C6648r) ((InterfaceC6656z) obj);
        c6648r.m14725h();
        c6648r.f28991d.m1242j(c6648r.f28994g.f29026p2 + 1);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: d */
    public final void mo1477d(Object obj, RunnableC0467m runnableC0467m) {
        C6648r c6648r = (C6648r) ((InterfaceC6656z) obj);
        c6648r.f28993f = runnableC0467m;
        c6648r.m14725h();
        c6648r.f28991d.m1242j(0.0f);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: e */
    public final void mo1454e(ViewGroup viewGroup, Object obj) {
        AbstractC6655y.m14740a(viewGroup, (AbstractC6651u) obj);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: g */
    public final boolean mo1455g(Object obj) {
        return obj instanceof AbstractC6651u;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: h */
    public final Object mo1456h(Object obj) {
        if (obj != null) {
            return ((AbstractC6651u) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: i */
    public final Object mo1478i(ViewGroup viewGroup, Object obj) {
        AbstractC6651u abstractC6651u = (AbstractC6651u) obj;
        ArrayList arrayList = AbstractC6655y.f29036c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return null;
        }
        if (!abstractC6651u.mo14684B()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        AbstractC6651u abstractC6651uClone = abstractC6651u.clone();
        C6623b0 c6623b0 = new C6623b0();
        c6623b0.m14699W(abstractC6651uClone);
        AbstractC6655y.m14742c(viewGroup, c6623b0);
        viewGroup.setTag(R.id.transition_current_scene, null);
        ViewTreeObserverOnPreDrawListenerC6654x viewTreeObserverOnPreDrawListenerC6654x = new ViewTreeObserverOnPreDrawListenerC6654x();
        viewTreeObserverOnPreDrawListenerC6654x.f29032a = c6623b0;
        viewTreeObserverOnPreDrawListenerC6654x.f29033b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC6654x);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC6654x);
        viewGroup.invalidate();
        C6648r c6648r = new C6648r(c6623b0);
        c6623b0.f29027q2 = c6648r;
        c6623b0.m14732a(c6648r);
        return c6623b0.f29027q2;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: l */
    public final boolean mo1457l() {
        return true;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: m */
    public final boolean mo1458m(Object obj) {
        boolean zMo14684B = ((AbstractC6651u) obj).mo14684B();
        if (!zMo14684B) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zMo14684B;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: n */
    public final Object mo1459n(Object obj, Object obj2, Object obj3) {
        AbstractC6651u abstractC6651u = (AbstractC6651u) obj;
        AbstractC6651u abstractC6651u2 = (AbstractC6651u) obj2;
        AbstractC6651u abstractC6651u3 = (AbstractC6651u) obj3;
        if (abstractC6651u != null && abstractC6651u2 != null) {
            C6623b0 c6623b0 = new C6623b0();
            c6623b0.m14699W(abstractC6651u);
            c6623b0.m14699W(abstractC6651u2);
            c6623b0.f28929x2 = false;
            abstractC6651u = c6623b0;
        } else if (abstractC6651u == null) {
            abstractC6651u = abstractC6651u2 != null ? abstractC6651u2 : null;
        }
        if (abstractC6651u3 == null) {
            return abstractC6651u;
        }
        C6623b0 c6623b1 = new C6623b0();
        if (abstractC6651u != null) {
            c6623b1.m14699W(abstractC6651u);
        }
        c6623b1.m14699W(abstractC6651u3);
        return c6623b1;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: o */
    public final Object mo1460o(Object obj, Object obj2) {
        C6623b0 c6623b0 = new C6623b0();
        if (obj != null) {
            c6623b0.m14699W((AbstractC6651u) obj);
        }
        c6623b0.m14699W((AbstractC6651u) obj2);
        return c6623b0;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: p */
    public final void mo1461p(Object obj, View view, ArrayList arrayList) {
        ((AbstractC6651u) obj).m14732a(new C6638j(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: q */
    public final void mo1462q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((AbstractC6651u) obj).m14732a(new C6640k(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: r */
    public final void mo1479r(Object obj, float f11) {
        C6648r c6648r = (C6648r) ((InterfaceC6656z) obj);
        boolean z9 = c6648r.f28989b;
        if (z9) {
            C6623b0 c6623b0 = c6648r.f28994g;
            long j11 = c6623b0.f29026p2;
            long j12 = (long) (f11 * j11);
            if (j12 == 0) {
                j12 = 1;
            }
            if (j12 == j11) {
                j12 = j11 - 1;
            }
            if (c6648r.f28991d != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j13 = c6648r.f28988a;
            if (j12 == j13 || !z9) {
                return;
            }
            if (!c6648r.f28990c) {
                if (j12 == 0 && j13 > 0) {
                    j12 = -1;
                } else if (j12 == j11 && j13 < j11) {
                    j12 = j11 + 1;
                }
                if (j12 != j13) {
                    c6623b0.mo14691N(j12, j13);
                    c6648r.f28988a = j12;
                }
            }
            C0222h c0222h = c6648r.f28992e;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i11 = (c0222h.f676b + 1) % 20;
            c0222h.f676b = i11;
            ((long[]) c0222h.f677c)[i11] = jCurrentAnimationTimeMillis;
            ((float[]) c0222h.f678d)[i11] = j12;
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: s */
    public final void mo1463s(View view, Object obj) {
        if (view != null) {
            AbstractC0513y1.m1474j(new Rect(), view);
            ((AbstractC6651u) obj).mo14693P(new C6636i());
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: t */
    public final void mo1464t(Object obj, Rect rect) {
        ((AbstractC6651u) obj).mo14693P(new C6636i());
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: u */
    public final void mo1465u(Fragment fragment, Object obj, C6010m c6010m, Runnable runnable) {
        mo1480v(obj, c6010m, null, runnable);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: v */
    public final void mo1480v(Object obj, C6010m c6010m, RunnableC0502v runnableC0502v, Runnable runnable) {
        AbstractC6651u abstractC6651u = (AbstractC6651u) obj;
        C3058g c3058g = new C3058g(runnableC0502v, abstractC6651u, runnable, 3);
        synchronized (c6010m) {
            while (c6010m.f26906b) {
                try {
                    try {
                        c6010m.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (((C3058g) c6010m.f26907c) != c3058g) {
                c6010m.f26907c = c3058g;
                if (c6010m.f26905a) {
                    Runnable runnable2 = (Runnable) c3058g.f18460b;
                    AbstractC6651u abstractC6651u2 = (AbstractC6651u) c3058g.f18461c;
                    Runnable runnable3 = (Runnable) c3058g.f18462d;
                    if (runnable2 == null) {
                        abstractC6651u2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        abstractC6651u.m14732a(new C6642l(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: w */
    public final void mo1466w(Object obj, View view, ArrayList arrayList) {
        C6623b0 c6623b0 = (C6623b0) obj;
        ArrayList arrayList2 = c6623b0.f29017f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0513y1.m1473f((View) arrayList.get(i11), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        mo1453b(c6623b0, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: x */
    public final void mo1467x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C6623b0 c6623b0 = (C6623b0) obj;
        if (c6623b0 != null) {
            ArrayList arrayList3 = c6623b0.f29017f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            m14721z(c6623b0, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: y */
    public final Object mo1468y(Object obj) {
        if (obj == null) {
            return null;
        }
        C6623b0 c6623b0 = new C6623b0();
        c6623b0.m14699W((AbstractC6651u) obj);
        return c6623b0;
    }

    /* JADX INFO: renamed from: z */
    public final void m14721z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC6651u abstractC6651u = (AbstractC6651u) obj;
        int i11 = 0;
        if (abstractC6651u instanceof C6623b0) {
            C6623b0 c6623b0 = (C6623b0) abstractC6651u;
            int size = c6623b0.f28928w2.size();
            while (i11 < size) {
                m14721z(c6623b0.m14700X(i11), arrayList, arrayList2);
                i11++;
            }
            return;
        }
        if (AbstractC0513y1.m1475k(abstractC6651u.f29016e)) {
            ArrayList arrayList3 = abstractC6651u.f29017f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i11 < size2) {
                    abstractC6651u.mo14701b((View) arrayList2.get(i11));
                    i11++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    abstractC6651u.mo14688K((View) arrayList.get(size3));
                }
            }
        }
    }
}
