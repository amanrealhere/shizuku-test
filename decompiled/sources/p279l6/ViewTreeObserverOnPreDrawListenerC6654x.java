package p279l6;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import androidx.collection.LongSparseArray;
import aq.C0726b0;
import java.util.ArrayList;
import java.util.Iterator;
import p600z.C12935e;

/* JADX INFO: renamed from: l6.x */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC6654x implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public AbstractC6651u f29032a;

    /* JADX INFO: renamed from: b */
    public ViewGroup f29033b;

    /* JADX WARN: Code duplicated, block: B:100:0x0209  */
    /* JADX WARN: Code duplicated, block: B:102:0x0217  */
    /* JADX WARN: Code duplicated, block: B:103:0x0223  */
    /* JADX WARN: Code duplicated, block: B:107:0x0235  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e1 A[EDGE_INSN: B:149:0x01e1->B:90:0x01e1 BREAK  A[LOOP:1: B:19:0x0085->B:89:0x01da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[LOOP:0: B:15:0x0050->B:17:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x02dd, please report this as an issue */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i11;
        C0726b0 c0726b0;
        C0726b0 c0726b1;
        C12935e c12935e;
        C12935e c12935e2;
        int i12;
        int[] iArr;
        boolean z9;
        int i13;
        int i14;
        C12935e c12935eM14728v;
        int i15;
        Animator animator;
        C6645o c6645o;
        C6627d0 c6627d0;
        C6627d0 c6627d1;
        int i16;
        boolean z11;
        int i17;
        View view;
        C6627d0 c6627d2;
        C12935e c12935e3;
        int i18;
        int i19;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i21;
        View view4;
        View view5;
        LongSparseArray longSparseArray;
        int size2;
        int i22;
        View view6;
        boolean z12;
        Iterator it;
        AbstractC6651u abstractC6651u = this.f29032a;
        ViewGroup viewGroup = this.f29033b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z13 = true;
        if (!AbstractC6655y.f29036c.remove(viewGroup)) {
            return true;
        }
        C12935e c12935eM14741b = AbstractC6655y.m14741b();
        ArrayList arrayList2 = (ArrayList) c12935eM14741b.get(viewGroup);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(abstractC6651u);
            abstractC6651u.m14732a(new C6653w(this, c12935eM14741b));
            i11 = 0;
            abstractC6651u.m14734i(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC6651u) it.next()).mo14689L(viewGroup);
                }
            }
            abstractC6651u.f29007Q = new ArrayList();
            abstractC6651u.f29009X = new ArrayList();
            c0726b0 = abstractC6651u.f29029s;
            c0726b1 = abstractC6651u.f29004H;
            c12935e = new C12935e((C12935e) c0726b0.f3519b);
            c12935e2 = new C12935e((C12935e) c0726b1.f3519b);
            i12 = 0;
            while (true) {
                iArr = abstractC6651u.f29006M;
                if (i12 < iArr.length) {
                    break;
                }
                i16 = iArr[i12];
                if (i16 != z13) {
                    z11 = z13;
                    for (i17 = c12935e.f47858c - 1; i17 >= 0; i17--) {
                        view = (View) c12935e.m22432f(i17);
                        if (view == null && abstractC6651u.m14729E(view) && (c6627d2 = (C6627d0) c12935e2.remove(view)) != null && abstractC6651u.m14729E(c6627d2.f28935b)) {
                            abstractC6651u.f29007Q.add((C6627d0) c12935e.m22433g(i17));
                            abstractC6651u.f29009X.add(c6627d2);
                        }
                    }
                } else if (i16 != 2) {
                    z11 = z13;
                    c12935e3 = (C12935e) c0726b0.f3522e;
                    C12935e c12935e4 = (C12935e) c0726b1.f3522e;
                    i18 = c12935e3.f47858c;
                    for (i19 = 0; i19 < i18; i19++) {
                        view2 = (View) c12935e3.m22435i(i19);
                        if (view2 == null && abstractC6651u.m14729E(view2) && (view3 = (View) c12935e4.get(c12935e3.m22432f(i19))) != null && abstractC6651u.m14729E(view3)) {
                            C6627d0 c6627d3 = (C6627d0) c12935e.get(view2);
                            C6627d0 c6627d4 = (C6627d0) c12935e2.get(view3);
                            if (c6627d3 != null && c6627d4 != null) {
                                abstractC6651u.f29007Q.add(c6627d3);
                                abstractC6651u.f29009X.add(c6627d4);
                                c12935e.remove(view2);
                                c12935e2.remove(view3);
                            }
                        }
                    }
                } else if (i16 != 3) {
                    if (i16 == 4) {
                        longSparseArray = (LongSparseArray) c0726b0.f3521d;
                        LongSparseArray longSparseArray2 = (LongSparseArray) c0726b1.f3521d;
                        size2 = longSparseArray.size();
                        i22 = i11;
                        while (i22 < size2) {
                            view6 = (View) longSparseArray.valueAt(i22);
                            if (view6 == null && abstractC6651u.m14729E(view6)) {
                                boolean z14 = z13;
                                View view7 = (View) longSparseArray2.get(longSparseArray.keyAt(i22));
                                if (view7 == null || !abstractC6651u.m14729E(view7)) {
                                    z12 = z14;
                                } else {
                                    C6627d0 c6627d5 = (C6627d0) c12935e.get(view6);
                                    z12 = z14;
                                    C6627d0 c6627d6 = (C6627d0) c12935e2.get(view7);
                                    if (c6627d5 != null && c6627d6 != null) {
                                        abstractC6651u.f29007Q.add(c6627d5);
                                        abstractC6651u.f29009X.add(c6627d6);
                                        c12935e.remove(view6);
                                        c12935e2.remove(view7);
                                    }
                                }
                            } else {
                                z12 = z13;
                            }
                            i22++;
                            z13 = z12;
                        }
                    }
                    z11 = z13;
                } else {
                    z11 = z13;
                    sparseArray = (SparseArray) c0726b0.f3520c;
                    SparseArray sparseArray2 = (SparseArray) c0726b1.f3520c;
                    size = sparseArray.size();
                    for (i21 = 0; i21 < size; i21++) {
                        view4 = (View) sparseArray.valueAt(i21);
                        if (view4 == null && abstractC6651u.m14729E(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i21))) != null && abstractC6651u.m14729E(view5)) {
                            C6627d0 c6627d7 = (C6627d0) c12935e.get(view4);
                            C6627d0 c6627d8 = (C6627d0) c12935e2.get(view5);
                            if (c6627d7 != null && c6627d8 != null) {
                                abstractC6651u.f29007Q.add(c6627d7);
                                abstractC6651u.f29009X.add(c6627d8);
                                c12935e.remove(view4);
                                c12935e2.remove(view5);
                            }
                        }
                    }
                }
                i12++;
                i11 = 0;
                z13 = z11;
            }
            z9 = z13;
            for (i13 = 0; i13 < c12935e.f47858c; i13++) {
                c6627d1 = (C6627d0) c12935e.m22435i(i13);
                if (abstractC6651u.m14729E(c6627d1.f28935b)) {
                    abstractC6651u.f29007Q.add(c6627d1);
                    abstractC6651u.f29009X.add(null);
                }
            }
            for (i14 = 0; i14 < c12935e2.f47858c; i14++) {
                c6627d0 = (C6627d0) c12935e2.m22435i(i14);
                if (abstractC6651u.m14729E(c6627d0.f28935b)) {
                    abstractC6651u.f29009X.add(c6627d0);
                    abstractC6651u.f29007Q.add(null);
                }
            }
            c12935eM14728v = AbstractC6651u.m14728v();
            int i23 = c12935eM14728v.f47858c;
            WindowId windowId = viewGroup.getWindowId();
            i15 = i23 - 1;
            while (i15 >= 0) {
                animator = (Animator) c12935eM14728v.m22432f(i15);
                if (animator == null && (c6645o = (C6645o) c12935eM14728v.get(animator)) != null) {
                    AbstractC6651u abstractC6651u2 = c6645o.f28984e;
                    View view8 = c6645o.f28980a;
                    if (view8 != null && windowId.equals(c6645o.f28983d)) {
                        C6627d0 c6627d9 = c6645o.f28982c;
                        boolean z15 = z9;
                        C6627d0 c6627d0M14739z = abstractC6651u.m14739z(view8, z15);
                        C6627d0 c6627d0M14737q = abstractC6651u.m14737q(view8, z15);
                        if (c6627d0M14739z == null && c6627d0M14737q == null) {
                            c6627d0M14737q = (C6627d0) ((C12935e) abstractC6651u.f29004H.f3519b).get(view8);
                        }
                        if ((c6627d0M14739z != null || c6627d0M14737q != null) && abstractC6651u2.mo14717C(c6627d9, c6627d0M14737q)) {
                            AbstractC6651u abstractC6651uM14738u = abstractC6651u2.m14738u();
                            ArrayList arrayList3 = abstractC6651u2.f29011Z;
                            if (abstractC6651uM14738u.f29027q2 != null) {
                                animator.cancel();
                                arrayList3.remove(animator);
                                c12935eM14728v.remove(animator);
                                if (arrayList3.size() == 0) {
                                    abstractC6651u2.m14730G(abstractC6651u2, InterfaceC6650t.f28997G0, false);
                                    if (!abstractC6651u2.f29020j2) {
                                        abstractC6651u2.f29020j2 = true;
                                        abstractC6651u2.m14730G(abstractC6651u2, InterfaceC6650t.f28996F0, false);
                                    }
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                c12935eM14728v.remove(animator);
                            }
                        }
                    }
                }
                i15--;
                z9 = true;
            }
            abstractC6651u.mo14706o(viewGroup, abstractC6651u.f29029s, abstractC6651u.f29004H, abstractC6651u.f29007Q, abstractC6651u.f29009X);
            if (abstractC6651u.f29027q2 == null) {
                abstractC6651u.mo14690M();
                return true;
            }
            abstractC6651u.mo14686I();
            C6648r c6648r = abstractC6651u.f29027q2;
            C6623b0 c6623b0 = c6648r.f28994g;
            long j11 = c6623b0.f29026p2 == 0 ? 1L : 0L;
            c6623b0.mo14691N(j11, c6648r.f28988a);
            c6648r.f28988a = j11;
            abstractC6651u.f29027q2.f28989b = true;
            return true;
        }
        arrayList2 = new ArrayList();
        c12935eM14741b.put(viewGroup, arrayList2);
        arrayList2.add(abstractC6651u);
        abstractC6651u.m14732a(new C6653w(this, c12935eM14741b));
        i11 = 0;
        abstractC6651u.m14734i(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC6651u) it.next()).mo14689L(viewGroup);
            }
        }
        abstractC6651u.f29007Q = new ArrayList();
        abstractC6651u.f29009X = new ArrayList();
        c0726b0 = abstractC6651u.f29029s;
        c0726b1 = abstractC6651u.f29004H;
        c12935e = new C12935e((C12935e) c0726b0.f3519b);
        c12935e2 = new C12935e((C12935e) c0726b1.f3519b);
        i12 = 0;
        while (true) {
            iArr = abstractC6651u.f29006M;
            if (i12 < iArr.length) {
                break;
                break;
            }
            i16 = iArr[i12];
            if (i16 != z13) {
                z11 = z13;
                while (i17 >= 0) {
                    view = (View) c12935e.m22432f(i17);
                    if (view == null) {
                    }
                }
            } else if (i16 != 2) {
                z11 = z13;
                c12935e3 = (C12935e) c0726b0.f3522e;
                C12935e c12935e5 = (C12935e) c0726b1.f3522e;
                i18 = c12935e3.f47858c;
                while (i19 < i18) {
                    view2 = (View) c12935e3.m22435i(i19);
                    if (view2 == null) {
                    }
                }
            } else if (i16 != 3) {
                if (i16 == 4) {
                    longSparseArray = (LongSparseArray) c0726b0.f3521d;
                    LongSparseArray longSparseArray3 = (LongSparseArray) c0726b1.f3521d;
                    size2 = longSparseArray.size();
                    i22 = i11;
                    while (i22 < size2) {
                        view6 = (View) longSparseArray.valueAt(i22);
                        if (view6 == null) {
                            z12 = z13;
                        } else {
                            z12 = z13;
                        }
                        i22++;
                        z13 = z12;
                    }
                }
                z11 = z13;
            } else {
                z11 = z13;
                sparseArray = (SparseArray) c0726b0.f3520c;
                SparseArray sparseArray3 = (SparseArray) c0726b1.f3520c;
                size = sparseArray.size();
                while (i21 < size) {
                    view4 = (View) sparseArray.valueAt(i21);
                    if (view4 == null) {
                    }
                }
            }
            i12++;
            i11 = 0;
            z13 = z11;
        }
        z9 = z13;
        while (i13 < c12935e.f47858c) {
            c6627d1 = (C6627d0) c12935e.m22435i(i13);
            if (abstractC6651u.m14729E(c6627d1.f28935b)) {
                abstractC6651u.f29007Q.add(c6627d1);
                abstractC6651u.f29009X.add(null);
            }
        }
        while (i14 < c12935e2.f47858c) {
            c6627d0 = (C6627d0) c12935e2.m22435i(i14);
            if (abstractC6651u.m14729E(c6627d0.f28935b)) {
                abstractC6651u.f29009X.add(c6627d0);
                abstractC6651u.f29007Q.add(null);
            }
        }
        c12935eM14728v = AbstractC6651u.m14728v();
        int i24 = c12935eM14728v.f47858c;
        WindowId windowId2 = viewGroup.getWindowId();
        i15 = i24 - 1;
        while (i15 >= 0) {
            animator = (Animator) c12935eM14728v.m22432f(i15);
            if (animator == null) {
            }
            i15--;
            z9 = true;
        }
        abstractC6651u.mo14706o(viewGroup, abstractC6651u.f29029s, abstractC6651u.f29004H, abstractC6651u.f29007Q, abstractC6651u.f29009X);
        if (abstractC6651u.f29027q2 == null) {
            abstractC6651u.mo14690M();
            return true;
        }
        abstractC6651u.mo14686I();
        C6648r c6648r2 = abstractC6651u.f29027q2;
        C6623b0 c6623b1 = c6648r2.f28994g;
        if (c6623b1.f29026p2 == 0) {
        }
        c6623b1.mo14691N(j11, c6648r2.f28988a);
        c6648r2.f28988a = j11;
        abstractC6651u.f29027q2.f28989b = true;
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f29033b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        AbstractC6655y.f29036c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) AbstractC6655y.m14741b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC6651u) it.next()).mo14689L(viewGroup);
            }
        }
        this.f29032a.m14735k(true);
    }
}
