package p546xa;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p484uq.C10397c;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xa.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewTreeObserverOnPreDrawListenerC11974f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45530a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12006v f45531b;

    public /* synthetic */ ViewTreeObserverOnPreDrawListenerC11974f(C12006v c12006v, int i11) {
        this.f45530a = i11;
        this.f45531b = c12006v;
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, java.util.Map] */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C12000s c12000s;
        String str;
        switch (this.f45530a) {
            case 0:
                C12006v c12006v = this.f45531b;
                InterfaceC11989m0 interfaceC11989m0 = c12006v.f45751n2;
                if (interfaceC11989m0 != null && !c12006v.f45725Q2.isEmpty()) {
                    List list = c12006v.f45725Q2;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(((C11972e) it.next()).f45526a);
                    }
                    ArrayList arrayListM21445f = c12006v.m21445f(interfaceC11989m0.mo21378a());
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListM21445f) {
                        if (linkedHashSet.contains(((C11972e) obj).f45526a)) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a)) {
                            StringBuilder sb2 = new StringBuilder("[");
                            sb2.append(enumC9711a.m18994b());
                            sb2.append("] ");
                            sb2.append("refreshPendingFallbackSlots provider dropped every pending id=" + linkedHashSet);
                            AbstractC10659a.m20000a(c12006v, sb2.toString());
                        }
                    } else {
                        c12006v.f45725Q2 = arrayList;
                    }
                }
                List list2 = c12006v.f45725Q2;
                boolean z9 = c12006v.f45726R2;
                LinkedHashSet linkedHashSet2 = c12006v.f45727S2;
                int[] iArr = new int[2];
                c12006v.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C11972e c11972e = (C11972e) it2.next();
                    List list3 = c11972e.f45527b;
                    Rect rect = c11972e.f45528c;
                    String str2 = c11972e.f45526a;
                    if (list3.isEmpty()) {
                        EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a2)) {
                            StringBuilder sb3 = new StringBuilder("[");
                            StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a2, sb3, "] ", "fallbackPath skip id=", str2);
                            sbM19447m.append(" reason=noRefViews");
                            sb3.append(sbM19447m.toString());
                            AbstractC10659a.m20000a(c12006v, sb3.toString());
                        }
                    } else {
                        ArrayList arrayListM21422L = C12006v.m21422L(c11972e, z9);
                        if (arrayListM21422L.isEmpty()) {
                            EnumC9711a enumC9711a3 = EnumC9711a.FLOATING_SLOT;
                            if (AbstractC11807m9.m21113a(enumC9711a3)) {
                                StringBuilder sb4 = new StringBuilder("[");
                                StringBuilder sbM19447m2 = AbstractC10177l0.m19447m(enumC9711a3, sb4, "] ", "fallbackPath skip id=", str2);
                                sbM19447m2.append(" reason=hidden->hide");
                                sb4.append(sbM19447m2.toString());
                                AbstractC10659a.m20000a(c12006v, sb4.toString());
                            }
                            c12006v.m21449l(c11972e);
                        } else {
                            if (!arrayListM21422L.isEmpty()) {
                                Iterator it3 = arrayListM21422L.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        View view = (View) it3.next();
                                        if (!view.isAttachedToWindow() || view.getWidth() <= 0 || view.getHeight() <= 0) {
                                            EnumC9711a enumC9711a4 = EnumC9711a.FLOATING_SLOT;
                                            if (AbstractC11807m9.m21113a(enumC9711a4)) {
                                                StringBuilder sb5 = new StringBuilder("[");
                                                sb5.append(enumC9711a4.m18994b());
                                                sb5.append("] ");
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Object obj2 : arrayListM21422L) {
                                                    View view2 = (View) obj2;
                                                    if (!view2.isAttachedToWindow() || view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                                if (arrayList2.isEmpty()) {
                                                    str = "size0";
                                                } else {
                                                    Iterator it4 = arrayList2.iterator();
                                                    while (true) {
                                                        if (!it4.hasNext()) {
                                                            str = "size0";
                                                        } else if (!((View) it4.next()).isAttachedToWindow()) {
                                                            str = "notAttached";
                                                        }
                                                    }
                                                }
                                                StringBuilder sbM17555p = AbstractC8471a.m17555p("fallbackPath skip id=", str2, " reason=", str, " refs=");
                                                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                                                Iterator it5 = arrayList2.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList3.add(AbstractC11819n9.m21124a((View) it5.next()));
                                                }
                                                sbM17555p.append(arrayList3);
                                                sb5.append(sbM17555p.toString());
                                                AbstractC10659a.m20000a(c12006v, sb5.toString());
                                            }
                                        }
                                    }
                                }
                            }
                            Iterator it6 = arrayListM21422L.iterator();
                            int iMax = Integer.MIN_VALUE;
                            Iterator it7 = it2;
                            int iMax2 = Integer.MIN_VALUE;
                            int iMin = Integer.MAX_VALUE;
                            int iMin2 = Integer.MAX_VALUE;
                            while (it6.hasNext()) {
                                Iterator it8 = it6;
                                View view3 = (View) it6.next();
                                C12006v.m21427j(view3, iArr2);
                                ArrayList arrayList4 = arrayListM21422L;
                                int i11 = iArr2[0] - iArr[0];
                                int i12 = iArr2[1] - iArr[1];
                                iMin2 = Math.min(iMin2, i11);
                                iMin = Math.min(iMin, i12);
                                iMax = Math.max(iMax, view3.getWidth() + i11);
                                iMax2 = Math.max(iMax2, view3.getHeight() + i12);
                                arrayListM21422L = arrayList4;
                                it6 = it8;
                            }
                            ArrayList arrayList5 = arrayListM21422L;
                            Rect rect2 = new Rect(iMin2 + (c12006v.getLayoutDirection() == 1 ? rect.right : rect.left), iMin + rect.top, iMax - (c12006v.getLayoutDirection() == 1 ? rect.left : rect.right), iMax2 - rect.bottom);
                            linkedHashMap.put(str2, rect2);
                            boolean z11 = linkedHashSet2.contains(str2) || c12006v.m21451n();
                            C12000s c12000sM21452r = c12006v.m21452r(str2, z11);
                            boolean zM14274b = AbstractC6405j.m14274b(c12006v.f45728T2.get(str2), rect2);
                            EnumC9711a enumC9711a5 = EnumC9711a.FLOATING_SLOT;
                            if (AbstractC11807m9.m21113a(enumC9711a5)) {
                                StringBuilder sb6 = new StringBuilder("[");
                                StringBuilder sbM19447m3 = AbstractC10177l0.m19447m(enumC9711a5, sb6, "] ", "fallbackPath id=", str2);
                                sbM19447m3.append(" rect=");
                                sbM19447m3.append(rect2);
                                sbM19447m3.append(" inset=");
                                sbM19447m3.append(rect);
                                sbM19447m3.append(" stable=");
                                sbM19447m3.append(zM14274b);
                                sbM19447m3.append(" immediate=");
                                sbM19447m3.append(z11);
                                sbM19447m3.append(" pending=");
                                sbM19447m3.append(linkedHashSet2.contains(str2));
                                sbM19447m3.append(" skipAnimation=");
                                sbM19447m3.append(c12006v.m21451n());
                                sbM19447m3.append(' ');
                                sbM19447m3.append(AbstractC11819n9.m21124a(c12006v));
                                sb6.append(sbM19447m3.toString());
                                AbstractC10659a.m20000a(c12006v, sb6.toString());
                                c12000s = c12000sM21452r;
                            } else {
                                c12000s = c12000sM21452r;
                            }
                            c12006v.m21443K(c12000s, rect2, arrayList5, z11, zM14274b);
                            if (c12000s.f45685s && zM14274b) {
                                linkedHashSet2.remove(str2);
                            }
                            it2 = it7;
                        }
                    }
                }
                if (linkedHashMap.equals(c12006v.f45728T2)) {
                    int i13 = c12006v.f45729U2 + 1;
                    c12006v.f45729U2 = i13;
                    if (i13 >= 3) {
                        EnumC9711a enumC9711a6 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a6)) {
                            StringBuilder sb7 = new StringBuilder("[");
                            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a6, sb7, "] ", "fallback predraw listener removed stableFrames=");
                            sbM19446l.append(c12006v.f45729U2);
                            sbM19446l.append(" slots=");
                            Set setEntrySet = c12006v.f45752o2.entrySet();
                            AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                            sbM19446l.append(AbstractC7332o.m15727O(setEntrySet, null, null, null, new C10397c(12), 31));
                            sb7.append(sbM19446l.toString());
                            AbstractC10659a.m20000a(c12006v, sb7.toString());
                        }
                        ViewTreeObserverOnPreDrawListenerC11974f viewTreeObserverOnPreDrawListenerC11974f = c12006v.f45723P2;
                        if (viewTreeObserverOnPreDrawListenerC11974f != null) {
                            c12006v.getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11974f);
                        }
                        c12006v.f45723P2 = null;
                    }
                } else {
                    c12006v.f45728T2 = linkedHashMap;
                    c12006v.f45729U2 = 0;
                }
                break;
            default:
                C12006v.m21424b(this.f45531b);
                break;
        }
        return true;
    }
}
