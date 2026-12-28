package androidx.fragment.app;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import j20.C6010m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.RunnableC0127e;
import p039c.C1235a;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3901o0;
import p083d4.ViewTreeObserverOnPreDrawListenerC3897n;
import p600z.C12935e;

/* JADX INFO: renamed from: androidx.fragment.app.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0471n extends AbstractC0466l2 {

    /* JADX INFO: renamed from: c */
    public final ArrayList f1997c;

    /* JADX INFO: renamed from: d */
    public final C0470m2 f1998d;

    /* JADX INFO: renamed from: e */
    public final C0470m2 f1999e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0513y1 f2000f;

    /* JADX INFO: renamed from: g */
    public final Object f2001g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f2002h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f2003i;

    /* JADX INFO: renamed from: j */
    public final C12935e f2004j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f2005k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f2006l;

    /* JADX INFO: renamed from: m */
    public final C12935e f2007m;

    /* JADX INFO: renamed from: n */
    public final C12935e f2008n;

    /* JADX INFO: renamed from: o */
    public final boolean f2009o;

    /* JADX INFO: renamed from: p */
    public final C6010m f2010p = new C6010m();

    /* JADX INFO: renamed from: q */
    public Object f2011q;

    /* JADX INFO: renamed from: r */
    public boolean f2012r;

    public C0471n(ArrayList arrayList, C0470m2 c0470m2, C0470m2 c0470m3, AbstractC0513y1 abstractC0513y1, Object obj, ArrayList arrayList2, ArrayList arrayList3, C12935e c12935e, ArrayList arrayList4, ArrayList arrayList5, C12935e c12935e2, C12935e c12935e3, boolean z9) {
        this.f1997c = arrayList;
        this.f1998d = c0470m2;
        this.f1999e = c0470m3;
        this.f2000f = abstractC0513y1;
        this.f2001g = obj;
        this.f2002h = arrayList2;
        this.f2003i = arrayList3;
        this.f2004j = c12935e;
        this.f2005k = arrayList4;
        this.f2006l = arrayList5;
        this.f2007m = c12935e2;
        this.f2008n = c12935e3;
        this.f2009o = z9;
    }

    /* JADX INFO: renamed from: f */
    public static void m1383f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i11 = AbstractC3901o0.f20468a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            if (childAt.getVisibility() == 0) {
                m1383f(childAt, arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: a */
    public final boolean mo1361a() {
        AbstractC0513y1 abstractC0513y1 = this.f2000f;
        if (!abstractC0513y1.mo1457l()) {
            return false;
        }
        ArrayList arrayList = this.f1997c;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object obj = ((C0475o) it.next()).f2019b;
                if (obj == null || !abstractC0513y1.mo1458m(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.f2001g;
        return obj2 == null || abstractC0513y1.mo1458m(obj2);
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: b */
    public final void mo1272b(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        this.f2010p.m13776a();
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: c */
    public final void mo1273c(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList<C0475o> arrayList = this.f1997c;
        if (!zIsLaidOut || this.f2012r) {
            for (C0475o c0475o : arrayList) {
                C0470m2 c0470m2 = c0475o.f1916a;
                if (AbstractC0441f1.m1276J(2)) {
                    if (this.f2012r) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + c0470m2);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + c0470m2);
                    }
                }
                c0475o.f1916a.m1381c(this);
            }
            this.f2012r = false;
            return;
        }
        Object obj = this.f2011q;
        AbstractC0513y1 abstractC0513y1 = this.f2000f;
        C0470m2 c0470m3 = this.f1999e;
        C0470m2 c0470m4 = this.f1998d;
        if (obj != null) {
            abstractC0513y1.mo1476c(obj);
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + c0470m4 + " to " + c0470m3);
                return;
            }
            return;
        }
        Pair pairM1384g = m1384g(container, c0470m3, c0470m4);
        ArrayList arrayList2 = (ArrayList) pairM1384g.f28131a;
        Object obj2 = pairM1384g.f28132b;
        ArrayList<C0470m2> arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C0475o) it.next()).f1916a);
        }
        for (C0470m2 c0470m5 : arrayList3) {
            abstractC0513y1.mo1465u(c0470m5.f1987c, obj2, this.f2010p, new RunnableC0455j(c0470m5, this, 1));
        }
        m1386i(arrayList2, container, new C0463l(this, container, obj2));
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + c0470m4 + " to " + c0470m3);
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: d */
    public final void mo1333d(C1235a backEvent, ViewGroup container) {
        AbstractC6405j.m14278f(backEvent, "backEvent");
        AbstractC6405j.m14278f(container, "container");
        Object obj = this.f2011q;
        if (obj != null) {
            this.f2000f.mo1479r(obj, backEvent.f5171c);
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: e */
    public final void mo1334e(ViewGroup container) {
        Object obj;
        AbstractC6405j.m14278f(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList arrayList = this.f1997c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0470m2 c0470m2 = ((C0475o) it.next()).f1916a;
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + c0470m2);
                }
            }
            return;
        }
        boolean zM1385h = m1385h();
        C0470m2 c0470m3 = this.f1999e;
        C0470m2 c0470m4 = this.f1998d;
        if (zM1385h && (obj = this.f2001g) != null && !mo1361a()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + c0470m4 + " and " + c0470m3 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (mo1361a() && m1385h()) {
            C6415t c6415t = new C6415t();
            Pair pairM1384g = m1384g(container, c0470m3, c0470m4);
            ArrayList arrayList2 = (ArrayList) pairM1384g.f28131a;
            Object obj2 = pairM1384g.f28132b;
            ArrayList<C0470m2> arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C0475o) it2.next()).f1916a);
            }
            for (C0470m2 c0470m5 : arrayList3) {
                RunnableC0502v runnableC0502v = new RunnableC0502v(1, c6415t);
                Fragment fragment = c0470m5.f1987c;
                this.f2000f.mo1480v(obj2, this.f2010p, runnableC0502v, new RunnableC0455j(c0470m5, this, 0));
            }
            m1386i(arrayList2, container, new C0459k(this, container, obj2, c6415t, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0189  */
    /* JADX WARN: Code duplicated, block: B:52:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0197  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ba A[LOOP:2: B:56:0x01b4->B:58:0x01ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ff A[LOOP:3: B:62:0x01f9->B:64:0x01ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x021c A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0197, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01ba, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x01ff, please report this as an issue */
    /* JADX INFO: renamed from: g */
    public final Pair m1384g(ViewGroup viewGroup, C0470m2 c0470m2, C0470m2 c0470m3) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        AbstractC0513y1 abstractC0513y1;
        Object obj2;
        ArrayList arrayList3;
        Iterator it;
        Iterator it2;
        c0470m2 = c0470m2;
        c0470m3 = c0470m3;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList4 = this.f1997c;
        Iterator it3 = arrayList4.iterator();
        View view2 = null;
        boolean z9 = false;
        while (true) {
            boolean zHasNext = it3.hasNext();
            arrayList = this.f2003i;
            arrayList2 = this.f2002h;
            obj = this.f2001g;
            abstractC0513y1 = this.f2000f;
            if (!zHasNext) {
                break;
            }
            if (((C0475o) it3.next()).f2021d != null && c0470m3 != null && c0470m2 != null && !this.f2004j.isEmpty() && obj != null) {
                Fragment inFragment = c0470m2.f1987c;
                Fragment outFragment = c0470m3.f1987c;
                C0507w1 c0507w1 = AbstractC0489r1.f2061a;
                AbstractC6405j.m14278f(inFragment, "inFragment");
                AbstractC6405j.m14278f(outFragment, "outFragment");
                if (this.f2009o) {
                    outFragment.getEnterTransitionCallback();
                } else {
                    inFragment.getEnterTransitionCallback();
                }
                ViewTreeObserverOnPreDrawListenerC3897n.m11314a(viewGroup, new RunnableC0127e(c0470m2, c0470m3, this, 3));
                C12935e c12935e = this.f2007m;
                arrayList2.addAll(c12935e.values());
                ArrayList arrayList5 = this.f2006l;
                if (!arrayList5.isEmpty()) {
                    Object obj3 = arrayList5.get(0);
                    AbstractC6405j.m14277e(obj3, "get(...)");
                    View view3 = (View) c12935e.get((String) obj3);
                    abstractC0513y1.mo1463s(view3, obj);
                    view2 = view3;
                }
                C12935e c12935e2 = this.f2008n;
                arrayList.addAll(c12935e2.values());
                ArrayList arrayList6 = this.f2005k;
                if (!arrayList6.isEmpty()) {
                    Object obj4 = arrayList6.get(0);
                    AbstractC6405j.m14277e(obj4, "get(...)");
                    View view4 = (View) c12935e2.get((String) obj4);
                    if (view4 != null) {
                        ViewTreeObserverOnPreDrawListenerC3897n.m11314a(viewGroup, new RunnableC0467m(abstractC0513y1, view4, rect));
                        z9 = true;
                    }
                }
                abstractC0513y1.mo1466w(obj, view, arrayList2);
                Object obj5 = this.f2001g;
                abstractC0513y1.mo1462q(obj5, null, null, obj5, arrayList);
            }
            arrayList4 = arrayList4;
            it3 = it3;
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        Object objMo1460o = null;
        Object objMo1460o2 = null;
        while (it4.hasNext()) {
            C0475o c0475o = (C0475o) it4.next();
            it4 = it4;
            C0470m2 c0470m4 = c0475o.f1916a;
            z9 = z9;
            Object objMo1456h = abstractC0513y1.mo1456h(c0475o.f2019b);
            if (objMo1456h != null) {
                ArrayList arrayList8 = arrayList2;
                ArrayList arrayList9 = new ArrayList();
                Object obj6 = obj;
                Fragment fragment = c0470m4.f1987c;
                Object obj7 = objMo1460o2;
                View view5 = fragment.mView;
                if (view5 != null) {
                    m1383f(view5, arrayList9);
                }
                if (obj6 != null && (c0470m4 == c0470m3 || c0470m4 == c0470m2)) {
                    if (c0470m4 == c0470m3) {
                        arrayList9.removeAll(AbstractC7332o.m15711A0(arrayList8));
                    } else {
                        arrayList9.removeAll(AbstractC7332o.m15711A0(arrayList));
                    }
                }
                if (arrayList9.isEmpty()) {
                    abstractC0513y1.mo1452a(view, objMo1456h);
                    obj2 = objMo1456h;
                    arrayList3 = arrayList9;
                } else {
                    abstractC0513y1.mo1453b(objMo1456h, arrayList9);
                    abstractC0513y1.mo1462q(objMo1456h, objMo1456h, arrayList9, null, null);
                    obj2 = objMo1456h;
                    arrayList3 = arrayList9;
                    if (c0470m4.f1985a == EnumC0486q2.GONE) {
                        c0470m4.f1993i = false;
                        ArrayList arrayList10 = new ArrayList(arrayList3);
                        arrayList10.remove(fragment.mView);
                        abstractC0513y1.mo1461p(obj2, fragment.mView, arrayList10);
                        ViewTreeObserverOnPreDrawListenerC3897n.m11314a(viewGroup, new RunnableC0502v(3, arrayList3));
                    }
                    if (c0470m4.f1985a == EnumC0486q2.VISIBLE) {
                        arrayList7.addAll(arrayList3);
                        if (z9) {
                            abstractC0513y1.mo1464t(obj2, rect);
                        }
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + obj2);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            it2 = arrayList3.iterator();
                            AbstractC6405j.m14277e(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                AbstractC6405j.m14277e(next, "next(...)");
                                Log.v("FragmentManager", "View: " + ((View) next));
                            }
                        }
                    } else {
                        abstractC0513y1.mo1463s(view2, obj2);
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + obj2);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            it = arrayList3.iterator();
                            AbstractC6405j.m14277e(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next2 = it.next();
                                AbstractC6405j.m14277e(next2, "next(...)");
                                Log.v("FragmentManager", "View: " + ((View) next2));
                            }
                        }
                    }
                    if (c0475o.f2020c) {
                        objMo1460o = abstractC0513y1.mo1460o(objMo1460o, obj2);
                        arrayList2 = arrayList8;
                        obj = obj6;
                        objMo1460o2 = obj7;
                    } else {
                        objMo1460o2 = abstractC0513y1.mo1460o(obj7, obj2);
                        arrayList2 = arrayList8;
                        obj = obj6;
                    }
                }
                if (c0470m4.f1985a == EnumC0486q2.VISIBLE) {
                    arrayList7.addAll(arrayList3);
                    if (z9) {
                        abstractC0513y1.mo1464t(obj2, rect);
                    }
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        it2 = arrayList3.iterator();
                        AbstractC6405j.m14277e(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            Object next3 = it2.next();
                            AbstractC6405j.m14277e(next3, "next(...)");
                            Log.v("FragmentManager", "View: " + ((View) next3));
                        }
                    }
                } else {
                    abstractC0513y1.mo1463s(view2, obj2);
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        it = arrayList3.iterator();
                        AbstractC6405j.m14277e(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next4 = it.next();
                            AbstractC6405j.m14277e(next4, "next(...)");
                            Log.v("FragmentManager", "View: " + ((View) next4));
                        }
                    }
                }
                if (c0475o.f2020c) {
                    objMo1460o = abstractC0513y1.mo1460o(objMo1460o, obj2);
                    arrayList2 = arrayList8;
                    obj = obj6;
                    objMo1460o2 = obj7;
                } else {
                    objMo1460o2 = abstractC0513y1.mo1460o(obj7, obj2);
                    arrayList2 = arrayList8;
                    obj = obj6;
                }
            }
        }
        Object objMo1459n = abstractC0513y1.mo1459n(objMo1460o, objMo1460o2, obj);
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Final merged transition: " + objMo1459n + " for container " + viewGroup);
        }
        return new Pair(arrayList7, objMo1459n);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1385h() {
        ArrayList arrayList = this.f1997c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C0475o) it.next()).f1916a.f1987c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m1386i(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
        AbstractC0489r1.m1430a(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f2003i;
        int size = arrayList3.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList3.get(i11);
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            arrayList2.add(AbstractC3880h0.m11274d(view));
            AbstractC3880h0.m11280j(view, null);
        }
        boolean zM1276J = AbstractC0441f1.m1276J(2);
        ArrayList arrayList4 = this.f2002h;
        if (zM1276J) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it = arrayList4.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC6405j.m14277e(next, "next(...)");
                View view2 = (View) next;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view2);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                sb2.append(AbstractC3880h0.m11274d(view2));
                Log.v("FragmentManager", sb2.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            Iterator it2 = arrayList3.iterator();
            AbstractC6405j.m14277e(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                AbstractC6405j.m14277e(next2, "next(...)");
                View view3 = (View) next2;
                StringBuilder sb3 = new StringBuilder("View: ");
                sb3.append(view3);
                sb3.append(" Name: ");
                WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
                sb3.append(AbstractC3880h0.m11274d(view3));
                Log.v("FragmentManager", sb3.toString());
            }
        }
        function0.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i12 = 0; i12 < size2; i12++) {
            View view4 = (View) arrayList4.get(i12);
            WeakHashMap weakHashMap4 = AbstractC3898n0.f20462a;
            String strM11274d = AbstractC3880h0.m11274d(view4);
            arrayList5.add(strM11274d);
            if (strM11274d != null) {
                AbstractC3880h0.m11280j(view4, null);
                String str = (String) this.f2004j.get(strM11274d);
                for (int i13 = 0; i13 < size2; i13++) {
                    if (str.equals(arrayList2.get(i13))) {
                        AbstractC3880h0.m11280j((View) arrayList3.get(i13), strM11274d);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC3897n.m11314a(viewGroup, new RunnableC0510x1(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        AbstractC0489r1.m1430a(0, arrayList);
        this.f2000f.mo1467x(this.f2001g, arrayList4, arrayList3);
    }
}
