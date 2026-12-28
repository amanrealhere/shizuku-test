package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.C0367i1;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p600z.C12935e;

/* JADX INFO: renamed from: androidx.fragment.app.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0479p {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f2027a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f2028b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f2029c;

    /* JADX INFO: renamed from: d */
    public boolean f2030d;

    /* JADX INFO: renamed from: e */
    public boolean f2031e;

    /* JADX INFO: renamed from: f */
    public boolean f2032f;

    public C0479p(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        this.f2027a = container;
        this.f2028b = new ArrayList();
        this.f2029c = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    public static void m1406f(C12935e c12935e, View view) {
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        String strM11274d = AbstractC3880h0.m11274d(view);
        if (strM11274d != null) {
            c12935e.put(strM11274d, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt.getVisibility() == 0) {
                    m1406f(c12935e, childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final C0479p m1407j(ViewGroup container, AbstractC0441f1 fragmentManager) {
        AbstractC6405j.m14278f(container, "container");
        AbstractC6405j.m14278f(fragmentManager, "fragmentManager");
        AbstractC6405j.m14277e(fragmentManager.m1286H(), "getSpecialEffectsControllerFactory(...)");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0479p) {
            return (C0479p) tag;
        }
        C0479p c0479p = new C0479p(container);
        container.setTag(R.id.special_effects_controller_view_tag, c0479p);
        return c0479p;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1408k(ArrayList arrayList) {
        boolean z9;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z9 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                C0470m2 c0470m2 = (C0470m2) it.next();
                if (!c0470m2.f1995k.isEmpty()) {
                    ArrayList arrayList2 = c0470m2.f1995k;
                    if (arrayList2 != null && arrayList2.isEmpty()) {
                        break;
                    }
                    Iterator it2 = arrayList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            break;
                        }
                    } while (((AbstractC0466l2) it2.next()).mo1361a());
                }
                z9 = false;
            }
        }
        if (z9) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                AbstractC7337t.m15788r(arrayList3, ((C0470m2) it3.next()).f1995k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m1409a(C0470m2 operation) {
        AbstractC6405j.m14278f(operation, "operation");
        if (operation.f1993i) {
            EnumC0486q2 enumC0486q2 = operation.f1985a;
            View viewRequireView = operation.f1987c.requireView();
            AbstractC6405j.m14277e(viewRequireView, "requireView(...)");
            enumC0486q2.m1429a(viewRequireView, this.f2027a);
            operation.f1993i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x043b A[LOOP:19: B:142:0x0435->B:144:0x043b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX INFO: renamed from: b */
    public final void m1410b(ArrayList arrayList, boolean z9) {
        Object next;
        Object objPrevious;
        ArrayList<C0439f> arrayList2;
        int i11;
        C0471n c0471n;
        boolean z11;
        Iterator it;
        Pair pair;
        int i12 = 2;
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            C0470m2 c0470m2 = (C0470m2) next;
            C0478o2 c0478o2 = EnumC0486q2.Companion;
            View mView = c0470m2.f1987c.mView;
            AbstractC6405j.m14277e(mView, "mView");
            c0478o2.getClass();
            EnumC0486q2 enumC0486q2M1404a = C0478o2.m1404a(mView);
            EnumC0486q2 enumC0486q2 = EnumC0486q2.VISIBLE;
            if (enumC0486q2M1404a == enumC0486q2 && c0470m2.f1985a != enumC0486q2) {
                break;
            }
        }
        C0470m2 c0470m3 = (C0470m2) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C0470m2 c0470m4 = (C0470m2) objPrevious;
            C0478o2 c0478o3 = EnumC0486q2.Companion;
            View mView2 = c0470m4.f1987c.mView;
            AbstractC6405j.m14277e(mView2, "mView");
            c0478o3.getClass();
            EnumC0486q2 enumC0486q2M1404a2 = C0478o2.m1404a(mView2);
            EnumC0486q2 enumC0486q3 = EnumC0486q2.VISIBLE;
            if (enumC0486q2M1404a2 != enumC0486q3 && c0470m4.f1985a == enumC0486q3) {
                break;
            }
        }
        C0470m2 c0470m5 = (C0470m2) objPrevious;
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Executing operations from " + c0470m3 + " to " + c0470m5);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Fragment fragment = ((C0470m2) AbstractC7332o.m15729Q(arrayList)).f1987c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C0432d0 c0432d0 = ((C0470m2) it3.next()).f1987c.mAnimationInfo;
            C0432d0 c0432d1 = fragment.mAnimationInfo;
            c0432d0.f1831b = c0432d1.f1831b;
            c0432d0.f1832c = c0432d1.f1832c;
            c0432d0.f1833d = c0432d1.f1833d;
            c0432d0.f1834e = c0432d1.f1834e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean z12 = false;
            int i13 = 1;
            if (!it4.hasNext()) {
                break;
            }
            C0470m2 c0470m6 = (C0470m2) it4.next();
            arrayList3.add(new C0439f(c0470m6, z9));
            if (z9) {
                if (c0470m6 == c0470m3) {
                    z12 = true;
                }
            } else if (c0470m6 == c0470m5) {
                z12 = true;
            }
            arrayList4.add(new C0475o(c0470m6, z9, z12));
            c0470m6.f1988d.add(new RunnableC0462k2(this, c0470m6, i13));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (!((C0475o) obj).m1336a()) {
                arrayList5.add(obj);
            }
        }
        ArrayList<C0475o> arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (((C0475o) obj2).m1387b() != null) {
                arrayList6.add(obj2);
            }
        }
        AbstractC0513y1 abstractC0513y1 = null;
        for (C0475o c0475o : arrayList6) {
            AbstractC0513y1 abstractC0513y1M1387b = c0475o.m1387b();
            if (abstractC0513y1 != null && abstractC0513y1M1387b != abstractC0513y1) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + c0475o.f1916a.f1987c + " returned Transition " + c0475o.f2019b + " which uses a different Transition type than other Fragments.").toString());
            }
            abstractC0513y1 = abstractC0513y1M1387b;
        }
        if (abstractC0513y1 == null) {
            arrayList2 = arrayList3;
            z11 = false;
            i11 = 2;
        } else {
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            C12935e c12935e = new C12935e(0);
            ArrayList<String> arrayList9 = new ArrayList<>();
            ArrayList<String> arrayList10 = new ArrayList<>();
            C12935e c12935e2 = new C12935e(0);
            C12935e c12935e3 = new C12935e(0);
            Iterator it5 = arrayList6.iterator();
            Object obj3 = null;
            while (it5.hasNext()) {
                Object obj4 = ((C0475o) it5.next()).f2021d;
                if (obj4 == null || c0470m3 == null) {
                    i12 = i12;
                    i12 = i12;
                    arrayList8 = arrayList8;
                } else {
                    i12 = i12;
                    Fragment fragment2 = c0470m3.f1987c;
                    if (c0470m5 != null) {
                        Fragment fragment3 = c0470m5.f1987c;
                        Object objMo1468y = abstractC0513y1.mo1468y(abstractC0513y1.mo1456h(obj4));
                        arrayList10 = fragment3.getSharedElementSourceNames();
                        AbstractC6405j.m14277e(arrayList10, "getSharedElementSourceNames(...)");
                        arrayList8 = arrayList8;
                        ArrayList<String> sharedElementSourceNames = fragment2.getSharedElementSourceNames();
                        AbstractC6405j.m14277e(sharedElementSourceNames, "getSharedElementSourceNames(...)");
                        ArrayList<String> sharedElementTargetNames = fragment2.getSharedElementTargetNames();
                        AbstractC6405j.m14277e(sharedElementTargetNames, "getSharedElementTargetNames(...)");
                        int size = sharedElementTargetNames.size();
                        C0470m2 c0470m7 = c0470m5;
                        int i14 = 0;
                        while (i14 < size) {
                            int i15 = size;
                            int iIndexOf = arrayList10.indexOf(sharedElementTargetNames.get(i14));
                            if (iIndexOf != -1) {
                                arrayList10.set(iIndexOf, sharedElementSourceNames.get(i14));
                            }
                            i14++;
                            size = i15;
                        }
                        arrayList9 = fragment3.getSharedElementTargetNames();
                        AbstractC6405j.m14277e(arrayList9, "getSharedElementTargetNames(...)");
                        if (z9) {
                            fragment2.getEnterTransitionCallback();
                            fragment3.getExitTransitionCallback();
                            pair = new Pair(null, null);
                        } else {
                            fragment2.getExitTransitionCallback();
                            fragment3.getEnterTransitionCallback();
                            pair = new Pair(null, null);
                        }
                        if (pair.f28131a != null) {
                            throw new ClassCastException();
                        }
                        if (pair.f28132b != null) {
                            throw new ClassCastException();
                        }
                        int size2 = arrayList10.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            String str = arrayList10.get(i16);
                            AbstractC6405j.m14277e(str, "get(...)");
                            String str2 = arrayList9.get(i16);
                            AbstractC6405j.m14277e(str2, "get(...)");
                            c12935e.put(str, str2);
                        }
                        if (AbstractC0441f1.m1276J(i12)) {
                            Log.v("FragmentManager", ">>> entering view names <<<");
                            Iterator<String> it6 = arrayList9.iterator();
                            AbstractC6405j.m14277e(it6, "iterator(...)");
                            while (it6.hasNext()) {
                                Log.v("FragmentManager", "Name: " + it6.next());
                            }
                            Log.v("FragmentManager", ">>> exiting view names <<<");
                            Iterator<String> it7 = arrayList10.iterator();
                            AbstractC6405j.m14277e(it7, "iterator(...)");
                            while (it7.hasNext()) {
                                Log.v("FragmentManager", "Name: " + it7.next());
                            }
                        }
                        View mView3 = fragment2.mView;
                        AbstractC6405j.m14277e(mView3, "mView");
                        m1406f(c12935e2, mView3);
                        c12935e2.m22425l(arrayList10);
                        c12935e.m22425l(c12935e2.keySet());
                        View mView4 = fragment3.mView;
                        AbstractC6405j.m14277e(mView4, "mView");
                        m1406f(c12935e3, mView4);
                        c12935e3.m22425l(arrayList9);
                        c12935e3.m22425l(c12935e.values());
                        C0507w1 c0507w1 = AbstractC0489r1.f2061a;
                        for (int i17 = c12935e.f47858c - 1; -1 < i17; i17--) {
                            if (!c12935e3.containsKey((String) c12935e.m22435i(i17))) {
                                c12935e.m22433g(i17);
                            }
                        }
                        Set setKeySet = c12935e.keySet();
                        Iterator it8 = ((C0367i1) c12935e2.entrySet()).iterator();
                        while (it8.hasNext()) {
                            it8.next();
                            View view = (View) ((Map.Entry) it8).getValue();
                            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                            if (!AbstractC7332o.m15710A(setKeySet, AbstractC3880h0.m11274d(view))) {
                                it8.remove();
                            }
                        }
                        Collection collectionValues = c12935e.values();
                        Iterator it9 = ((C0367i1) c12935e3.entrySet()).iterator();
                        while (it9.hasNext()) {
                            it9.next();
                            View view2 = (View) ((Map.Entry) it9).getValue();
                            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                            if (!AbstractC7332o.m15710A(collectionValues, AbstractC3880h0.m11274d(view2))) {
                                it9.remove();
                            }
                        }
                        if (c12935e.isEmpty()) {
                            StringBuilder sb2 = new StringBuilder("Ignoring shared elements transition ");
                            sb2.append(objMo1468y);
                            sb2.append(" between ");
                            sb2.append(c0470m3);
                            sb2.append(" and ");
                            c0470m5 = c0470m7;
                            sb2.append(c0470m5);
                            sb2.append(" as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                            Log.i("FragmentManager", sb2.toString());
                            arrayList7.clear();
                            arrayList8.clear();
                            obj3 = null;
                        } else {
                            obj3 = objMo1468y;
                            c0470m5 = c0470m7;
                        }
                    } else {
                        i12 = i12;
                        arrayList8 = arrayList8;
                    }
                }
            }
            arrayList2 = arrayList3;
            ArrayList arrayList11 = arrayList8;
            AbstractC0513y1 abstractC0513y2 = abstractC0513y1;
            i11 = i12;
            if (obj3 != null) {
                z11 = false;
                c0471n = new C0471n(arrayList6, c0470m3, c0470m5, abstractC0513y2, obj3, arrayList7, arrayList11, c12935e, arrayList9, arrayList10, c12935e2, c12935e3, z9);
                it = arrayList6.iterator();
                while (it.hasNext()) {
                    ((C0475o) it.next()).f1916a.f1994j.add(c0471n);
                }
            } else {
                if (!arrayList6.isEmpty()) {
                    Iterator it10 = arrayList6.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            if (((C0475o) it10.next()).f2019b != null) {
                                z11 = false;
                                c0471n = new C0471n(arrayList6, c0470m3, c0470m5, abstractC0513y2, obj3, arrayList7, arrayList11, c12935e, arrayList9, arrayList10, c12935e2, c12935e3, z9);
                                it = arrayList6.iterator();
                                while (it.hasNext()) {
                                    ((C0475o) it.next()).f1916a.f1994j.add(c0471n);
                                }
                            }
                        }
                    }
                }
                z11 = false;
            }
        }
        ArrayList<C0439f> arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Iterator it11 = arrayList2.iterator();
        while (it11.hasNext()) {
            AbstractC7337t.m15788r(arrayList13, ((C0439f) it11.next()).f1916a.f1995k);
        }
        boolean zIsEmpty = arrayList13.isEmpty();
        boolean z13 = z11;
        for (C0439f c0439f : arrayList2) {
            Context context = this.f2027a.getContext();
            C0470m2 c0470m8 = c0439f.f1916a;
            AbstractC6405j.m14275c(context);
            C0468m0 c0468m0M1274b = c0439f.m1274b(context);
            if (c0468m0M1274b != null) {
                if (((AnimatorSet) c0468m0M1274b.f1982d) == null) {
                    arrayList12.add(c0439f);
                } else {
                    Fragment fragment4 = c0470m8.f1987c;
                    if (c0470m8.f1995k.isEmpty()) {
                        if (c0470m8.f1985a == EnumC0486q2.GONE) {
                            c0470m8.f1993i = z11;
                        }
                        c0470m8.f1994j.add(new C0447h(c0439f));
                        z13 = true;
                    } else if (AbstractC0441f1.m1276J(i11)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment4 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (C0439f c0439f2 : arrayList12) {
            C0470m2 c0470m9 = c0439f2.f1916a;
            Fragment fragment5 = c0470m9.f1987c;
            if (zIsEmpty) {
                if (!z13) {
                    c0470m9.f1994j.add(new C0435e(c0439f2));
                } else if (AbstractC0441f1.m1276J(i11)) {
                    Log.v(r2, "Ignoring Animation set on " + fragment5 + " as Animations cannot run alongside Animators.");
                }
            } else if (AbstractC0441f1.m1276J(i11)) {
                Log.v(r2, "Ignoring Animation set on " + fragment5 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1411c(List operations) {
        AbstractC6405j.m14278f(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((C0470m2) it.next()).f1995k);
        }
        List listM15762v0 = AbstractC7332o.m15762v0(AbstractC7332o.m15711A0(arrayList));
        int size = listM15762v0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC0466l2) listM15762v0.get(i11)).mo1273c(this.f2027a);
        }
        int size2 = operations.size();
        for (int i12 = 0; i12 < size2; i12++) {
            m1409a((C0470m2) operations.get(i12));
        }
        List listM15762v1 = AbstractC7332o.m15762v0(operations);
        int size3 = listM15762v1.size();
        for (int i13 = 0; i13 < size3; i13++) {
            C0470m2 c0470m2 = (C0470m2) listM15762v1.get(i13);
            if (c0470m2.f1995k.isEmpty()) {
                c0470m2.m1380b();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1412d(EnumC0486q2 enumC0486q2, EnumC0474n2 enumC0474n2, C0477o1 c0477o1) {
        synchronized (this.f2028b) {
            try {
                Fragment fragment = c0477o1.f2024c;
                AbstractC6405j.m14277e(fragment, "getFragment(...)");
                C0470m2 c0470m2M1414g = m1414g(fragment);
                if (c0470m2M1414g == null) {
                    Fragment fragment2 = c0477o1.f2024c;
                    c0470m2M1414g = fragment2.mTransitioning ? m1415h(fragment2) : null;
                }
                if (c0470m2M1414g != null) {
                    c0470m2M1414g.m1382d(enumC0486q2, enumC0474n2);
                    return;
                }
                C0470m2 c0470m2 = new C0470m2(enumC0486q2, enumC0474n2, c0477o1);
                this.f2028b.add(c0470m2);
                c0470m2.f1988d.add(new RunnableC0462k2(this, c0470m2, 0));
                c0470m2.f1988d.add(new RunnableC0462k2(this, c0470m2, 2));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1413e() {
        boolean z9;
        if (this.f2032f) {
            return;
        }
        if (!this.f2027a.isAttachedToWindow()) {
            m1416i();
            this.f2031e = false;
            return;
        }
        synchronized (this.f2028b) {
            try {
                ArrayList<C0470m2> arrayListM15766x0 = AbstractC7332o.m15766x0(this.f2029c);
                this.f2029c.clear();
                Iterator it = arrayListM15766x0.iterator();
                while (true) {
                    z9 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    C0470m2 c0470m2 = (C0470m2) it.next();
                    if (this.f2028b.isEmpty() || !c0470m2.f1987c.mTransitioning) {
                        z9 = false;
                    }
                    c0470m2.f1991g = z9;
                }
                for (C0470m2 c0470m3 : arrayListM15766x0) {
                    if (this.f2030d) {
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + c0470m3);
                        }
                        c0470m3.m1380b();
                    } else {
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + c0470m3);
                        }
                        c0470m3.m1379a(this.f2027a);
                    }
                    this.f2030d = false;
                    if (!c0470m3.f1990f) {
                        this.f2029c.add(c0470m3);
                    }
                }
                if (!this.f2028b.isEmpty()) {
                    m1418m();
                    ArrayList arrayListM15766x1 = AbstractC7332o.m15766x0(this.f2028b);
                    if (arrayListM15766x1.isEmpty()) {
                        return;
                    }
                    this.f2028b.clear();
                    this.f2029c.addAll(arrayListM15766x1);
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    m1410b(arrayListM15766x1, this.f2031e);
                    boolean zM1408k = m1408k(arrayListM15766x1);
                    Iterator it2 = arrayListM15766x1.iterator();
                    boolean z11 = true;
                    while (it2.hasNext()) {
                        if (!((C0470m2) it2.next()).f1987c.mTransitioning) {
                            z11 = false;
                        }
                    }
                    if (!z11 || zM1408k) {
                        z9 = false;
                    }
                    this.f2030d = z9;
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zM1408k + " \ntransition = " + z11);
                    }
                    if (!z11) {
                        m1417l(arrayListM15766x1);
                        m1411c(arrayListM15766x1);
                    } else if (zM1408k) {
                        m1417l(arrayListM15766x1);
                        int size = arrayListM15766x1.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            m1409a((C0470m2) arrayListM15766x1.get(i11));
                        }
                    }
                    this.f2031e = false;
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final C0470m2 m1414g(Fragment fragment) {
        Object next;
        Iterator it = this.f2028b.iterator();
        while (it.hasNext()) {
            next = it.next();
            C0470m2 c0470m2 = (C0470m2) next;
            if (AbstractC6405j.m14274b(c0470m2.f1987c, fragment) && !c0470m2.f1989e) {
                return (C0470m2) next;
            }
        }
        next = null;
        return (C0470m2) next;
    }

    /* JADX INFO: renamed from: h */
    public final C0470m2 m1415h(Fragment fragment) {
        Object next;
        Iterator it = this.f2029c.iterator();
        while (it.hasNext()) {
            next = it.next();
            C0470m2 c0470m2 = (C0470m2) next;
            if (AbstractC6405j.m14274b(c0470m2.f1987c, fragment) && !c0470m2.f1989e) {
                return (C0470m2) next;
            }
        }
        next = null;
        return (C0470m2) next;
    }

    /* JADX INFO: renamed from: i */
    public final void m1416i() {
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f2027a.isAttachedToWindow();
        synchronized (this.f2028b) {
            try {
                m1418m();
                m1417l(this.f2028b);
                ArrayList<C0470m2> arrayListM15766x0 = AbstractC7332o.m15766x0(this.f2029c);
                Iterator it = arrayListM15766x0.iterator();
                while (it.hasNext()) {
                    ((C0470m2) it.next()).f1991g = false;
                }
                for (C0470m2 c0470m2 : arrayListM15766x0) {
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f2027a + " is not attached to window. ") + "Cancelling running operation " + c0470m2);
                    }
                    c0470m2.m1379a(this.f2027a);
                }
                ArrayList<C0470m2> arrayListM15766x1 = AbstractC7332o.m15766x0(this.f2028b);
                Iterator it2 = arrayListM15766x1.iterator();
                while (it2.hasNext()) {
                    ((C0470m2) it2.next()).f1991g = false;
                }
                for (C0470m2 c0470m3 : arrayListM15766x1) {
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f2027a + " is not attached to window. ") + "Cancelling pending operation " + c0470m3);
                    }
                    c0470m3.m1379a(this.f2027a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1417l(List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0470m2 c0470m2 = (C0470m2) list.get(i11);
            C0477o1 c0477o1 = c0470m2.f1996l;
            if (!c0470m2.f1992h) {
                c0470m2.f1992h = true;
                EnumC0474n2 enumC0474n2 = c0470m2.f1986b;
                if (enumC0474n2 == EnumC0474n2.ADDING) {
                    Fragment fragment = c0477o1.f2024c;
                    AbstractC6405j.m14277e(fragment, "getFragment(...)");
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.setFocusedView(viewFindFocus);
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                        }
                    }
                    View viewRequireView = c0470m2.f1987c.requireView();
                    AbstractC6405j.m14277e(viewRequireView, "requireView(...)");
                    if (viewRequireView.getParent() == null) {
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Adding fragment " + fragment + " view " + viewRequireView + " to container in onStart");
                        }
                        c0477o1.m1390b();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Making view " + viewRequireView + " INVISIBLE in onStart");
                        }
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Setting view alpha to " + fragment.getPostOnViewCreatedAlpha() + " in onStart");
                    }
                } else if (enumC0474n2 == EnumC0474n2.REMOVING) {
                    Fragment fragment2 = c0477o1.f2024c;
                    AbstractC6405j.m14277e(fragment2, "getFragment(...)");
                    View viewRequireView2 = fragment2.requireView();
                    AbstractC6405j.m14277e(viewRequireView2, "requireView(...)");
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView2.findFocus() + " on view " + viewRequireView2 + " for Fragment " + fragment2);
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((C0470m2) it.next()).f1995k);
        }
        List listM15762v0 = AbstractC7332o.m15762v0(AbstractC7332o.m15711A0(arrayList));
        int size2 = listM15762v0.size();
        for (int i12 = 0; i12 < size2; i12++) {
            AbstractC0466l2 abstractC0466l2 = (AbstractC0466l2) listM15762v0.get(i12);
            abstractC0466l2.getClass();
            ViewGroup container = this.f2027a;
            AbstractC6405j.m14278f(container, "container");
            if (!abstractC0466l2.f1974a) {
                abstractC0466l2.mo1334e(container);
            }
            abstractC0466l2.f1974a = true;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1418m() {
        for (C0470m2 c0470m2 : this.f2028b) {
            if (c0470m2.f1986b == EnumC0474n2.ADDING) {
                View viewRequireView = c0470m2.f1987c.requireView();
                AbstractC6405j.m14277e(viewRequireView, "requireView(...)");
                C0478o2 c0478o2 = EnumC0486q2.Companion;
                int visibility = viewRequireView.getVisibility();
                c0478o2.getClass();
                c0470m2.m1382d(C0478o2.m1405b(visibility), EnumC0474n2.NONE);
            }
        }
    }
}
