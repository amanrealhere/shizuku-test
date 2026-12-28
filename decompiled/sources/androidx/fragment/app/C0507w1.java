package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import j20.C6010m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0507w1 extends AbstractC0513y1 {
    /* JADX INFO: renamed from: z */
    public static boolean m1450z(Transition transition) {
        return (AbstractC0513y1.m1475k(transition.getTargetIds()) && AbstractC0513y1.m1475k(transition.getTargetNames()) && AbstractC0513y1.m1475k(transition.getTargetTypes())) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public final void m1451A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i11 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                m1451A(transitionSet.getTransitionAt(i11), arrayList, arrayList2);
                i11++;
            }
            return;
        }
        if (m1450z(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i11 < size) {
            transition.addTarget((View) arrayList2.get(i11));
            i11++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: a */
    public final void mo1452a(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: b */
    public final void mo1453b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i11 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                mo1453b(transitionSet.getTransitionAt(i11), arrayList);
                i11++;
            }
            return;
        }
        if (m1450z(transition) || !AbstractC0513y1.m1475k(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i11 < size) {
            transition.addTarget((View) arrayList.get(i11));
            i11++;
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: e */
    public final void mo1454e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: g */
    public final boolean mo1455g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: h */
    public final Object mo1456h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: l */
    public final boolean mo1457l() {
        if (!AbstractC0441f1.m1276J(4)) {
            return false;
        }
        Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: m */
    public final boolean mo1458m(Object obj) {
        if (!AbstractC0441f1.m1276J(2)) {
            return false;
        }
        Log.v("FragmentManager", "Predictive back not available for framework transition " + obj + ". Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: n */
    public final Object mo1459n(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: o */
    public final Object mo1460o(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: p */
    public final void mo1461p(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new C0497t1(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: q */
    public final void mo1462q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new C0501u1(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: s */
    public final void mo1463s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            AbstractC0513y1.m1474j(rect, view);
            ((Transition) obj).setEpicenterCallback(new C0493s1(0, rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: t */
    public final void mo1464t(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new C0493s1(1, rect));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: u */
    public final void mo1465u(Fragment fragment, Object obj, C6010m c6010m, Runnable runnable) {
        ((Transition) obj).addListener(new C0504v1(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: w */
    public final void mo1466w(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0513y1.m1473f((View) arrayList.get(i11), targets);
        }
        targets.add(view);
        arrayList.add(view);
        mo1453b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: x */
    public final void mo1467x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m1451A(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0513y1
    /* JADX INFO: renamed from: y */
    public final Object mo1468y(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }
}
