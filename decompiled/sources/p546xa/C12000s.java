package p546xa;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import ng.C7548a;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p191hb.C5380l;
import p242jj.RunnableC6151c;
import p414r3.InterfaceC8834a;
import p434ry.C9275a1;
import p527wj.RunnableC11458c;
import ua.C10332d;
import ua.C10334f;
import ua.C10336h;

/* JADX INFO: renamed from: xa.s */
/* JADX INFO: loaded from: classes.dex */
public final class C12000s {

    /* JADX INFO: renamed from: A */
    public Boolean f45661A;

    /* JADX INFO: renamed from: B */
    public int f45662B;

    /* JADX INFO: renamed from: C */
    public final C10332d f45663C;

    /* JADX INFO: renamed from: D */
    public final C10334f f45664D;

    /* JADX INFO: renamed from: E */
    public final C10336h f45665E;

    /* JADX INFO: renamed from: F */
    public final C10336h f45666F;

    /* JADX INFO: renamed from: a */
    public final C12009w0 f45667a;

    /* JADX INFO: renamed from: b */
    public final Map f45668b;

    /* JADX INFO: renamed from: c */
    public final AbstractC11977g0 f45669c;

    /* JADX INFO: renamed from: d */
    public final String f45670d;

    /* JADX INFO: renamed from: e */
    public final Map f45671e;

    /* JADX INFO: renamed from: f */
    public final Rect f45672f;

    /* JADX INFO: renamed from: g */
    public Object f45673g;

    /* JADX INFO: renamed from: h */
    public C11990n f45674h;

    /* JADX INFO: renamed from: i */
    public final C5380l f45675i;

    /* JADX INFO: renamed from: j */
    public C11990n f45676j;

    /* JADX INFO: renamed from: k */
    public Object f45677k;

    /* JADX INFO: renamed from: l */
    public boolean f45678l;

    /* JADX INFO: renamed from: m */
    public Object f45679m;

    /* JADX INFO: renamed from: n */
    public boolean f45680n;

    /* JADX INFO: renamed from: o */
    public boolean f45681o;

    /* JADX INFO: renamed from: p */
    public boolean f45682p;

    /* JADX INFO: renamed from: q */
    public RunnableC11458c f45683q;

    /* JADX INFO: renamed from: r */
    public final LinkedHashSet f45684r;

    /* JADX INFO: renamed from: s */
    public boolean f45685s;

    /* JADX INFO: renamed from: t */
    public RunnableC6151c f45686t;

    /* JADX INFO: renamed from: u */
    public boolean f45687u;

    /* JADX INFO: renamed from: v */
    public Object f45688v;

    /* JADX INFO: renamed from: w */
    public boolean f45689w;

    /* JADX INFO: renamed from: x */
    public Set f45690x;

    /* JADX INFO: renamed from: y */
    public boolean f45691y;

    /* JADX INFO: renamed from: z */
    public Boolean f45692z;

    public C12000s(C12009w0 c12009w0, LinkedHashMap engineContentTranslations, AbstractC11977g0 abstractC11977g0, String slotId, LinkedHashMap contentSlotOwners) {
        AbstractC6405j.m14278f(engineContentTranslations, "engineContentTranslations");
        AbstractC6405j.m14278f(slotId, "slotId");
        AbstractC6405j.m14278f(contentSlotOwners, "contentSlotOwners");
        this.f45667a = c12009w0;
        this.f45668b = engineContentTranslations;
        this.f45669c = abstractC11977g0;
        this.f45670d = slotId;
        this.f45671e = contentSlotOwners;
        this.f45672f = new Rect();
        C7339v c7339v = C7339v.f30921a;
        this.f45673g = c7339v;
        C11984k c11984k = new C11984k(this, 3);
        C5380l c5380l = new C5380l();
        c5380l.f24952a = c12009w0;
        c5380l.f24953b = c11984k;
        c5380l.f24954c = new LinkedHashMap();
        c5380l.f24955d = new Matrix();
        c5380l.f24956e = new Matrix();
        c5380l.f24957f = new Matrix();
        c5380l.f24958g = new Matrix();
        c5380l.f24959h = new RectF();
        c5380l.f24960i = new Rect();
        c5380l.f24962k = new ViewTreeObserverOnPreDrawListenerC12008w(0, c5380l);
        c5380l.f24963l = new ViewOnAttachStateChangeListenerC3802u(8, c5380l);
        this.f45675i = c5380l;
        this.f45679m = c7339v;
        this.f45684r = new LinkedHashSet();
        this.f45688v = c7339v;
        this.f45690x = C7341x.f30923a;
        C10332d c10332d = new C10332d(1.0f);
        c10332d.f41458h.m19588e(Float.valueOf(0.65f), Float.valueOf(650.0f));
        c10332d.f41452b = new C9275a1(9, this);
        c10332d.f41457g.add(new C11984k(this, 4));
        this.f45663C = c10332d;
        this.f45664D = new C10334f(c12009w0);
        PathInterpolator pathInterpolator = C11964a.f45506o;
        this.f45665E = new C10336h(pathInterpolator, 4);
        this.f45666F = new C10336h(100L, pathInterpolator, 50L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: d */
    public static float m21409d(C11990n c11990n, List list, float f11) {
        if (c11990n != null && !list.isEmpty()) {
            View view = ((InterfaceC8834a) AbstractC7332o.m15720H(list)).getView();
            ?? r1 = c11990n.f45606b;
            if (!r1.isEmpty()) {
                Iterator it = r1.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC8834a) it.next()).getView() == view) {
                        return c11990n.f45609e;
                    }
                }
            }
            ?? r5 = c11990n.f45607c;
            if (!r5.isEmpty()) {
                Iterator it2 = r5.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC8834a) it2.next()).getView() == view) {
                        return c11990n.f45610f;
                    }
                }
            }
        }
        return f11;
    }

    /* JADX INFO: renamed from: a */
    public final void m21410a(View view) {
    }

    /* JADX INFO: renamed from: b */
    public final void m21411b(int i11) {
        C11990n c11990n;
        if (this.f45663C.f41458h.m19587d() || (c11990n = this.f45674h) == null) {
            return;
        }
        c11990n.f45608d = i11;
        c11990n.f45611g = true;
        m21412c(c11990n);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public final void m21412c(C11990n c11990n) {
        boolean z9 = c11990n.f45611g;
        int i11 = c11990n.f45605a;
        if (z9 && c11990n.f45612h && c11990n.f45613i && this.f45674h == c11990n) {
            for (InterfaceC8834a interfaceC8834a : c11990n.f45606b) {
                interfaceC8834a.mo653d(0.0f, i11);
                m21410a(interfaceC8834a.getView());
            }
            for (InterfaceC8834a interfaceC8834a2 : c11990n.f45607c) {
                interfaceC8834a2.mo653d(1.0f, i11);
                m21410a(interfaceC8834a2.getView());
            }
            this.f45674h = null;
            m21415g(true);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m21413e(boolean z9) {
        this.f45682p = z9;
        if (z9) {
            m21415g(true);
            return;
        }
        this.f45675i.m12890b();
        this.f45676j = null;
        this.f45677k = null;
        this.f45679m = C7339v.f30921a;
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: f */
    public final void m21414f(int i11, int i12, List list, List list2, Rect rect, boolean z9) {
        C11990n c11990n = this.f45674h;
        float fM21409d = m21409d(c11990n, list, 1.0f);
        float fM21409d2 = m21409d(c11990n, list2, 0.0f);
        final C11990n c11990n2 = new C11990n(i11, i12, list, list2, rect);
        c11990n2.f45609e = fM21409d;
        c11990n2.f45610f = fM21409d2;
        c11990n2.f45613i = list2.isEmpty() || fM21409d2 == 1.0f;
        this.f45674h = c11990n2;
        if (list.isEmpty()) {
            this.f45665E.m19598a();
        }
        if (c11990n2.f45613i) {
            this.f45666F.m19598a();
        }
        if (c11990n != null) {
            int i13 = c11990n.f45605a;
            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(list, list2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = arrayListM15744f0.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(((InterfaceC8834a) it.next()).getView());
            }
            ?? r11 = c11990n.f45606b;
            ArrayList<InterfaceC8834a> arrayList = new ArrayList();
            for (Object obj : r11) {
                if (!linkedHashSet.contains(((InterfaceC8834a) obj).getView())) {
                    arrayList.add(obj);
                }
            }
            for (InterfaceC8834a interfaceC8834a : arrayList) {
                interfaceC8834a.mo653d(0.0f, i13);
                m21410a(interfaceC8834a.getView());
            }
            ?? r5 = c11990n.f45607c;
            ArrayList<InterfaceC8834a> arrayList2 = new ArrayList();
            for (Object obj2 : r5) {
                if (!linkedHashSet.contains(((InterfaceC8834a) obj2).getView())) {
                    arrayList2.add(obj2);
                }
            }
            for (InterfaceC8834a interfaceC8834a2 : arrayList2) {
                interfaceC8834a2.mo653d(1.0f, i13);
                m21410a(interfaceC8834a2.getView());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((InterfaceC8834a) it2.next()).mo652c(i11, i12, false, fM21409d);
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ((InterfaceC8834a) it3.next()).mo652c(i11, i12, true, fM21409d2);
        }
        m21415g(true);
        if (!list.isEmpty()) {
            final int i14 = 0;
            this.f45665E.m19599b(fM21409d, 0.0f, z9, new Function1() { // from class: xa.q
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    int i15 = i14;
                    float fFloatValue = ((Float) obj3).floatValue();
                    switch (i15) {
                        case 0:
                            C11990n c11990n3 = c11990n2;
                            c11990n3.f45609e = fFloatValue;
                            Iterator it4 = c11990n3.f45606b.iterator();
                            while (it4.hasNext()) {
                                ((InterfaceC8834a) it4.next()).mo654e(fFloatValue, c11990n3.f45608d);
                            }
                            break;
                        default:
                            C11990n c11990n4 = c11990n2;
                            c11990n4.f45610f = fFloatValue;
                            Iterator it5 = c11990n4.f45607c.iterator();
                            while (it5.hasNext()) {
                                ((InterfaceC8834a) it5.next()).mo654e(fFloatValue, c11990n4.f45608d);
                            }
                            break;
                    }
                    return Unit.f28134a;
                }
            }, new Function0() { // from class: xa.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i14) {
                        case 0:
                            C11990n c11990n3 = c11990n2;
                            c11990n3.f45612h = true;
                            this.m21412c(c11990n3);
                            break;
                        default:
                            C11990n c11990n4 = c11990n2;
                            c11990n4.f45613i = true;
                            this.m21412c(c11990n4);
                            break;
                    }
                    return Unit.f28134a;
                }
            });
        }
        if (c11990n2.f45613i) {
            return;
        }
        final int i15 = 1;
        final int i16 = 1;
        this.f45666F.m19599b(fM21409d2, 1.0f, z9, new Function1() { // from class: xa.q
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                int i17 = i15;
                float fFloatValue = ((Float) obj3).floatValue();
                switch (i17) {
                    case 0:
                        C11990n c11990n3 = c11990n2;
                        c11990n3.f45609e = fFloatValue;
                        Iterator it4 = c11990n3.f45606b.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC8834a) it4.next()).mo654e(fFloatValue, c11990n3.f45608d);
                        }
                        break;
                    default:
                        C11990n c11990n4 = c11990n2;
                        c11990n4.f45610f = fFloatValue;
                        Iterator it5 = c11990n4.f45607c.iterator();
                        while (it5.hasNext()) {
                            ((InterfaceC8834a) it5.next()).mo654e(fFloatValue, c11990n4.f45608d);
                        }
                        break;
                }
                return Unit.f28134a;
            }
        }, new Function0() { // from class: xa.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        C11990n c11990n3 = c11990n2;
                        c11990n3.f45612h = true;
                        this.m21412c(c11990n3);
                        break;
                    default:
                        C11990n c11990n4 = c11990n2;
                        c11990n4.f45613i = true;
                        this.m21412c(c11990n4);
                        break;
                }
                return Unit.f28134a;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public final void m21415g(boolean z9) {
        ?? M15744f0;
        if (this.f45682p) {
            if (this.f45680n && !this.f45663C.f41458h.m19587d() && !this.f45664D.m19596c() && this.f45683q == null && !this.f45681o) {
                this.f45680n = false;
            }
            C11990n c11990n = this.f45674h;
            if (this.f45676j != c11990n || this.f45677k != this.f45673g || this.f45678l != this.f45680n) {
                if (c11990n != null) {
                    ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(c11990n.f45606b, c11990n.f45607c);
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15744f0, 10));
                    Iterator it = arrayListM15744f0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC8834a) it.next()).getView());
                    }
                    M15744f0 = AbstractC7332o.m15744f0(arrayList, this.f45673g);
                } else {
                    M15744f0 = this.f45680n ? this.f45673g : C7339v.f30921a;
                }
                List listM15712B = AbstractC7332o.m15712B(M15744f0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM15712B) {
                    String str = (String) this.f45671e.get((View) obj);
                    if (str != null ? str.equals(this.f45670d) : true) {
                        arrayList2.add(obj);
                    }
                }
                this.f45679m = arrayList2;
                this.f45676j = c11990n;
                this.f45677k = this.f45673g;
                this.f45678l = this.f45680n;
            }
            ?? views = this.f45679m;
            C5380l c5380l = this.f45675i;
            ViewOnAttachStateChangeListenerC3802u viewOnAttachStateChangeListenerC3802u = (ViewOnAttachStateChangeListenerC3802u) c5380l.f24963l;
            AbstractC6405j.m14278f(views, "views");
            C12009w0 c12009w0 = (C12009w0) c5380l.f24952a;
            if (!c12009w0.isAttachedToWindow()) {
                c5380l.m12890b();
                return;
            }
            c5380l.m12891d(new C7548a(9, views, c5380l));
            for (View view : views) {
                if (view.isAttachedToWindow() && view.getRootView() == c12009w0.getRootView()) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) c5380l.f24954c;
                    if (linkedHashMap.get(view) == null) {
                        view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
                        C12010x c12010x = new C12010x();
                        c12010x.f45779a = view.getClipBounds();
                        linkedHashMap.put(view, c12010x);
                    }
                }
            }
            if (views.isEmpty()) {
                c5380l.m12890b();
                return;
            }
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) c5380l.f24961j;
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                ViewTreeObserver viewTreeObserver2 = c12009w0.getViewTreeObserver();
                viewTreeObserver2.addOnPreDrawListener((ViewTreeObserverOnPreDrawListenerC12008w) c5380l.f24962k);
                c5380l.f24961j = viewTreeObserver2;
                c12009w0.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
            }
            if (z9) {
                c5380l.m12892e();
            }
        }
    }
}
