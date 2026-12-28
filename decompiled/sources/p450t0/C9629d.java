package p450t0;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import mu.C7339v;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p005a4.C0091c;
import p005a4.C0099k;
import p008a7.C0138j0;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p024b1.C0971a;
import p024b1.C0974d;
import p024b1.C0975e;
import p042c2.C1474v;
import p080d1.C3716v;
import p203hy.C5518c;
import p306m8.C7238b;
import p405qu.C8703g;
import p465u0.C9970d0;
import p465u0.C9988v;
import p492v0.C10629d;
import p545x9.AbstractC11820na;
import p570y0.C12198k;
import p600z.AbstractC12936e0;
import p600z.C12958y;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9629d {

    /* JADX INFO: renamed from: a */
    public static final C9682u0 f39764a = new C9682u0("provider");

    /* JADX INFO: renamed from: b */
    public static final C9682u0 f39765b = new C9682u0("provider");

    /* JADX INFO: renamed from: c */
    public static final C9682u0 f39766c = new C9682u0("compositionLocalMap");

    /* JADX INFO: renamed from: d */
    public static final C9682u0 f39767d = new C9682u0("providers");

    /* JADX INFO: renamed from: e */
    public static final C9682u0 f39768e = new C9682u0("reference");

    /* JADX INFO: renamed from: f */
    public static final C0091c f39769f = new C0091c(7);

    /* JADX INFO: renamed from: g */
    public static final Object f39770g = new Object();

    /* JADX INFO: renamed from: h */
    public static final C9630d0 f39771h = new C9630d0();

    /* JADX INFO: renamed from: A */
    public static final InterfaceC9667p0 m18743A(CoroutineContext coroutineContext) {
        InterfaceC9667p0 interfaceC9667p0 = (InterfaceC9667p0) coroutineContext.mo2090U(C9664o0.f39920b);
        if (interfaceC9667p0 != null) {
            return interfaceC9667p0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* JADX INFO: renamed from: B */
    public static final void m18744B(C9663o c9663o, Function2 function2) {
        AbstractC6405j.m14276d(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        AbstractC6419x.m14300e(2, function2);
        function2.invoke(c9663o, 1);
    }

    /* JADX INFO: renamed from: C */
    public static List m18745C(C9674r1 c9674r1, int i11, C9674r1 c9674r2, boolean z9, boolean z11, boolean z12) {
        List list;
        boolean z13;
        C9625c c9625cM18911I;
        int iM18930q = c9674r1.m18930q(i11);
        int i12 = i11 + iM18930q;
        int iM18920f = c9674r1.m18920f(c9674r1.m18929p(i11), c9674r1.f39955b);
        int iM18920f2 = c9674r1.m18920f(c9674r1.m18929p(i12), c9674r1.f39955b);
        int i13 = iM18920f2 - iM18920f;
        boolean z14 = i11 >= 0 && (c9674r1.f39955b[(c9674r1.m18929p(i11) * 5) + 1] & 201326592) != 0;
        c9674r2.m18931r(iM18930q);
        c9674r2.m18932s(i13, c9674r2.f39973t);
        if (c9674r1.f39960g < i12) {
            c9674r1.m18934u(i12);
        }
        if (c9674r1.f39964k < iM18920f2) {
            c9674r1.m18935v(iM18920f2, i12);
        }
        int[] iArr = c9674r2.f39955b;
        int i14 = c9674r2.f39973t;
        int i15 = i14 * 5;
        AbstractC7329l.m15692i(i15, i11 * 5, c9674r1.f39955b, iArr, i12 * 5);
        Object[] objArr = c9674r2.f39956c;
        int i16 = c9674r2.f39962i;
        AbstractC7329l.m15691h(i16, iM18920f, iM18920f2, c9674r1.f39956c, objArr);
        int i17 = c9674r2.f39975v;
        iArr[i15 + 2] = i17;
        int i18 = i14 - i11;
        int i19 = i14 + iM18930q;
        int iM18920f3 = i16 - c9674r2.m18920f(i14, iArr);
        int i21 = c9674r2.f39966m;
        int i22 = c9674r2.f39965l;
        int length = objArr.length;
        boolean z15 = z14;
        int i23 = i21;
        int i24 = i14;
        while (i24 < i19) {
            if (i24 != i14) {
                int i25 = (i24 * 5) + 2;
                iArr[i25] = iArr[i25] + i18;
            }
            int i26 = i18;
            iArr[(i24 * 5) + 4] = C9674r1.m18902h(c9674r2.m18920f(i24, iArr) + iM18920f3, i23 < i24 ? 0 : c9674r2.f39964k, i22, length);
            if (i24 == i23) {
                i23++;
            }
            i24++;
            i19 = i19;
            i18 = i26;
        }
        int i27 = i18;
        int i28 = i19;
        c9674r2.f39966m = i23;
        int iM18771l = m18771l(c9674r1.f39957d, i11, c9674r1.m18927n());
        int iM18771l2 = m18771l(c9674r1.f39957d, i12, c9674r1.m18927n());
        if (iM18771l < iM18771l2) {
            ArrayList arrayList = c9674r1.f39957d;
            ArrayList arrayList2 = new ArrayList(iM18771l2 - iM18771l);
            for (int i29 = iM18771l; i29 < iM18771l2; i29++) {
                C9625c c9625c = (C9625c) arrayList.get(i29);
                c9625c.f39757a += i27;
                arrayList2.add(c9625c);
            }
            c9674r2.f39957d.addAll(m18771l(c9674r2.f39957d, c9674r2.f39973t, c9674r2.m18927n()), arrayList2);
            arrayList.subList(iM18771l, iM18771l2).clear();
            list = arrayList2;
        } else {
            list = C7339v.f30921a;
        }
        if (!list.isEmpty()) {
            HashMap map = c9674r1.f39958e;
            HashMap map2 = c9674r2.f39958e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i31 = 0; i31 < size; i31++) {
                }
            }
        }
        int i32 = c9674r2.f39975v;
        HashMap map3 = c9674r2.f39958e;
        if (map3 != null && (c9625cM18911I = c9674r2.m18911I(i17)) != null) {
        }
        int iM18937x = c9674r1.m18937x(i11, c9674r1.f39955b);
        if (!z12) {
            z13 = false;
        } else if (z9) {
            boolean z16 = iM18937x >= 0;
            if (z16) {
                c9674r1.m18909G();
                c9674r1.m18915a(iM18937x - c9674r1.f39973t);
                c9674r1.m18909G();
            }
            c9674r1.m18915a(i11 - c9674r1.f39973t);
            boolean zM18903A = c9674r1.m18903A();
            if (z16) {
                c9674r1.m18906D();
                c9674r1.m18922i();
                c9674r1.m18906D();
                c9674r1.m18922i();
            }
            z13 = zM18903A;
        } else {
            boolean zM18904B = c9674r1.m18904B(i11, iM18930q);
            c9674r1.m18905C(iM18920f, i13, i11 - 1);
            z13 = zM18904B;
        }
        if (z13) {
            m18778s("Unexpectedly removed anchors");
            throw null;
        }
        c9674r2.f39968o += m18770k(i14, iArr) ? 1 : m18772m(i14, iArr);
        if (z11) {
            c9674r2.f39973t = i28;
            c9674r2.f39962i = i16 + i13;
        }
        if (z15) {
            c9674r2.m18913K(i17);
        }
        return list;
    }

    /* JADX INFO: renamed from: D */
    public static final C9688w0 m18746D(float f11) {
        int i11 = AbstractC9621b.f39748b;
        return new C9688w0(f11);
    }

    /* JADX INFO: renamed from: E */
    public static final C9691x0 m18747E(int i11) {
        int i12 = AbstractC9621b.f39748b;
        return new C9691x0(i11);
    }

    /* JADX INFO: renamed from: F */
    public static final C9619a1 m18748F(Object obj, InterfaceC9689w1 interfaceC9689w1) {
        int i11 = AbstractC9621b.f39748b;
        return new C9619a1(obj, interfaceC9689w1);
    }

    /* JADX INFO: renamed from: G */
    public static final Object m18749G(InterfaceC9631d1 interfaceC9631d1, AbstractC9635e1 abstractC9635e1) {
        AbstractC6405j.m14276d(abstractC9635e1, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        C0975e c0975e = (C0975e) interfaceC9631d1;
        Object objMo18786b = c0975e.get(abstractC9635e1);
        if (objMo18786b == null) {
            objMo18786b = abstractC9635e1.mo18786b();
        }
        return ((InterfaceC9628c2) objMo18786b).mo18740a(c0975e);
    }

    /* JADX INFO: renamed from: H */
    public static final C9660n m18750H(C9663o c9663o) {
        C9663o c9663o2;
        c9663o.m18841O(206, f39768e);
        if (c9663o.f39892O) {
            C9674r1 c9674r1 = c9663o.f39885H;
            int i11 = c9674r1.f39975v;
            int iM18929p = c9674r1.m18929p(i11);
            int[] iArr = c9674r1.f39955b;
            int i12 = (iM18929p * 5) + 1;
            int i13 = iArr[i12];
            if ((i13 & 134217728) == 0) {
                iArr[i12] = i13 | 134217728;
                if (!m18765f(iM18929p, iArr)) {
                    c9674r1.m18913K(c9674r1.m18937x(i11, c9674r1.f39955b));
                }
            }
        }
        Object objM18881z = c9663o.m18881z();
        C9657m c9657m = objM18881z instanceof C9657m ? (C9657m) objM18881z : null;
        if (c9657m == null) {
            c9663o2 = c9663o;
            c9657m = new C9657m(new C9660n(c9663o2, c9663o.f39893P, c9663o.f39909p, c9663o.f39879B, c9663o.f39900g.f39992h2));
            c9663o2.m18854a0(c9657m);
        } else {
            c9663o2 = c9663o;
        }
        C9660n c9660n = c9657m.f39863a;
        c9660n.f39874f.setValue(c9663o2.m18868m());
        c9663o2.m18871p(false);
        return c9660n;
    }

    /* JADX INFO: renamed from: I */
    public static final InterfaceC9679t0 m18751I(Object obj, C9663o c9663o) {
        Object objM18834G = c9663o.m18834G();
        if (objM18834G == C9654l.f39858a) {
            objM18834G = m18748F(obj, C9664o0.f39924f);
            c9663o.m18852Z(objM18834G);
        }
        InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
        interfaceC9679t0.setValue(obj);
        return interfaceC9679t0;
    }

    /* JADX INFO: renamed from: J */
    public static final void m18752J(C9674r1 c9674r1, C0138j0 c0138j0) {
        int iM18928o;
        int[] iArr = c9674r1.f39955b;
        int i11 = c9674r1.f39973t;
        int iM18920f = c9674r1.m18920f(c9674r1.m18929p(c9674r1.m18930q(i11) + i11), iArr);
        for (int iM18920f2 = c9674r1.m18920f(c9674r1.m18929p(c9674r1.f39973t), c9674r1.f39955b); iM18920f2 < iM18920f; iM18920f2++) {
            Object obj = c9674r1.f39956c[c9674r1.m18921g(iM18920f2)];
            int iM18917c = -1;
            if (obj instanceof InterfaceC9648j) {
                int iM18928o2 = c9674r1.m18928o() - iM18920f2;
                InterfaceC9648j interfaceC9648j = (InterfaceC9648j) obj;
                C12958y c12958y = (C12958y) c0138j0.f388e;
                if (c12958y == null) {
                    int i12 = AbstractC12936e0.f47852a;
                    c12958y = new C12958y();
                    c0138j0.f388e = c12958y;
                }
                c12958y.f47928b[c12958y.m22498d(interfaceC9648j)] = interfaceC9648j;
                c0138j0.m367i(interfaceC9648j, iM18928o2, -1, -1);
            }
            if (obj instanceof C9659m1) {
                int iM18928o3 = c9674r1.m18928o() - iM18920f2;
                C9659m1 c9659m1 = (C9659m1) obj;
                C9625c c9625c = c9659m1.f39868b;
                if (c9625c == null || !c9625c.m18741a()) {
                    iM18928o = -1;
                } else {
                    iM18917c = c9674r1.m18917c(c9625c);
                    iM18928o = c9674r1.m18928o() - c9674r1.m18920f(c9674r1.m18929p(c9674r1.m18930q(iM18917c) + iM18917c), c9674r1.f39955b);
                }
                c0138j0.m367i(c9659m1.f39867a, iM18928o3, iM18917c, iM18928o);
            }
            if (obj instanceof C9641g1) {
                ((C9641g1) obj).m18792d();
            }
        }
        c9674r1.m18903A();
    }

    /* JADX INFO: renamed from: K */
    public static final void m18753K(boolean z9) {
        if (z9) {
            return;
        }
        m18778s("Check failed");
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public static final int m18754L(ArrayList arrayList, int i11, int i12) {
        int size = arrayList.size() - 1;
        int i13 = 0;
        while (i13 <= size) {
            int i14 = (i13 + size) >>> 1;
            int i15 = ((C9625c) arrayList.get(i14)).f39757a;
            if (i15 < 0) {
                i15 += i12;
            }
            int iM14279g = AbstractC6405j.m14279g(i15, i11);
            if (iM14279g < 0) {
                i13 = i14 + 1;
            } else {
                if (iM14279g <= 0) {
                    return i14;
                }
                size = i14 - 1;
            }
        }
        return -(i13 + 1);
    }

    /* JADX INFO: renamed from: M */
    public static final void m18755M(Object obj, Function2 function2, C9663o c9663o) {
        if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), obj)) {
            c9663o.m18852Z(obj);
            c9663o.m18855b(obj, function2);
        }
    }

    /* JADX INFO: renamed from: N */
    public static final void m18756N(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: O */
    public static final void m18757O(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: P */
    public static final int m18758P(int i11) {
        int i12 = 306783378 & i11;
        int i13 = 613566756 & i11;
        return (i11 & (-920350135)) | (i13 >> 1) | i12 | ((i12 << 1) & i13);
    }

    /* JADX INFO: renamed from: Q */
    public static final C0975e m18759Q(C9638f1[] c9638f1Arr, InterfaceC9631d1 interfaceC9631d1, InterfaceC9631d1 interfaceC9631d2) {
        C0974d c0974d = new C0974d(C0975e.f4108d);
        for (C9638f1 c9638f1 : c9638f1Arr) {
            AbstractC9635e1 abstractC9635e1 = c9638f1.f39779a;
            if (c9638f1.f39784f || !((C0975e) interfaceC9631d1).containsKey(abstractC9635e1)) {
                c0974d.put(abstractC9635e1, abstractC9635e1.m18787c(c9638f1, (InterfaceC9628c2) ((C0975e) interfaceC9631d2).get(abstractC9635e1)));
            }
        }
        return c0974d.m2512a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public static final void m18760a(C9638f1 c9638f1, Function2 function2, C9663o c9663o, int i11) throws Throwable {
        InterfaceC9628c2 interfaceC9628c2;
        InterfaceC9631d1 c0975e;
        boolean z9;
        InterfaceC9631d1 interfaceC9631d1;
        C9641g1 c9641g1M18873r;
        InterfaceC9631d1 interfaceC9631d2;
        C0975e c0975e2;
        C0099k c0099kM21730u;
        InterfaceC9631d1 c0975e3;
        c9663o.m18844R(-1350970552);
        C1474v c1474v = c9663o.f39916w;
        InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
        c9663o.m18841O(201, f39765b);
        Object objM18834G = c9663o.m18834G();
        if (AbstractC6405j.m14274b(objM18834G, C9654l.f39858a)) {
            interfaceC9628c2 = null;
        } else {
            AbstractC6405j.m14276d(objM18834G, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC9628c2 = (InterfaceC9628c2) objM18834G;
        }
        AbstractC9635e1 abstractC9635e1 = c9638f1.f39779a;
        Object objM18787c = abstractC9635e1.m18787c(c9638f1, interfaceC9628c2);
        boolean zEquals = objM18787c.equals(interfaceC9628c2);
        if (!zEquals) {
            c9663o.m18852Z(objM18787c);
        }
        if (!c9663o.f39892O) {
            C9665o1 c9665o1 = c9663o.f39883F;
            Object objM18885b = c9665o1.m18885b(c9665o1.f39932g, c9665o1.f39927b);
            AbstractC6405j.m14276d(objM18885b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC9631d1 interfaceC9631d3 = (InterfaceC9631d1) objM18885b;
            if (!(c9663o.m18879x() && zEquals) && (c9638f1.f39784f || !((C0975e) interfaceC9631d1M18868m).containsKey(abstractC9635e1))) {
                C0975e c0975e4 = (C0975e) interfaceC9631d1M18868m;
                C0099k c0099kM21730u2 = c0975e4.f46163a.m21730u(abstractC9635e1, abstractC9635e1.hashCode(), objM18787c, 0);
                c0975e = c0975e4;
                if (c0099kM21730u2 != null) {
                    c0975e = new C0975e((C12198k) c0099kM21730u2.f268c, c0975e4.f46164b + c0099kM21730u2.f267b);
                }
            } else {
                c0975e = interfaceC9631d3;
            }
            interfaceC9631d2 = c0975e;
            if (c9663o.f39917x || interfaceC9631d3 != c0975e) {
                z9 = true;
                interfaceC9631d1 = c0975e;
            }
            if (z9 && !c9663o.f39892O) {
                c9663o.m18832E(interfaceC9631d1);
            }
            c1474v.m3307c(c9663o.f39915v ? 1 : 0);
            c9663o.f39915v = z9;
            c9663o.f39887J = interfaceC9631d1;
            c9663o.m18839M(f39766c, 202, interfaceC9631d1, 0);
            function2.invoke(c9663o, Integer.valueOf((i11 >> 3) & 14));
            c9663o.m18871p(false);
            c9663o.m18871p(false);
            c9663o.f39915v = c1474v.m3306b() != 0;
            c9663o.f39887J = null;
            c9641g1M18873r = c9663o.m18873r();
            if (c9641g1M18873r != null) {
                c9641g1M18873r.f39799d = new C0971a(c9638f1, function2, i11, 4);
            }
        }
        if (c9638f1.f39784f) {
            c0975e2 = (C0975e) interfaceC9631d1M18868m;
            c0099kM21730u = c0975e2.f46163a.m21730u(abstractC9635e1, abstractC9635e1.hashCode(), objM18787c, 0);
            c0975e3 = c0975e2;
            if (c0099kM21730u != null) {
                c0975e3 = new C0975e((C12198k) c0099kM21730u.f268c, c0975e2.f46164b + c0099kM21730u.f267b);
            }
        } else {
            boolean zContainsKey = ((C0975e) interfaceC9631d1M18868m).containsKey(abstractC9635e1);
            c0975e3 = interfaceC9631d1M18868m;
            if (!zContainsKey) {
                c0975e2 = (C0975e) interfaceC9631d1M18868m;
                c0099kM21730u = c0975e2.f46163a.m21730u(abstractC9635e1, abstractC9635e1.hashCode(), objM18787c, 0);
                c0975e3 = c0975e2;
                if (c0099kM21730u != null) {
                    c0975e3 = new C0975e((C12198k) c0099kM21730u.f268c, c0975e2.f46164b + c0099kM21730u.f267b);
                }
            }
        }
        c9663o.f39886I = true;
        interfaceC9631d2 = c0975e3;
        z9 = false;
        interfaceC9631d1 = interfaceC9631d2;
        if (z9) {
            c9663o.m18832E(interfaceC9631d1);
        }
        c1474v.m3307c(c9663o.f39915v ? 1 : 0);
        c9663o.f39915v = z9;
        c9663o.f39887J = interfaceC9631d1;
        c9663o.m18839M(f39766c, 202, interfaceC9631d1, 0);
        function2.invoke(c9663o, Integer.valueOf((i11 >> 3) & 14));
        c9663o.m18871p(false);
        c9663o.m18871p(false);
        c9663o.f39915v = c1474v.m3306b() != 0;
        c9663o.f39887J = null;
        c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0971a(c9638f1, function2, i11, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static final void m18761b(C9638f1[] c9638f1Arr, Function2 function2, C9663o c9663o, int i11) throws Throwable {
        InterfaceC9631d1 interfaceC9631d1M18851Y;
        boolean z9;
        C9641g1 c9641g1M18873r;
        c9663o.m18844R(-1390796515);
        C1474v c1474v = c9663o.f39916w;
        InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
        c9663o.m18841O(201, f39765b);
        if (c9663o.f39892O) {
            interfaceC9631d1M18851Y = c9663o.m18851Y(interfaceC9631d1M18868m, m18759Q(c9638f1Arr, interfaceC9631d1M18868m, C0975e.f4108d));
            c9663o.f39886I = true;
        } else {
            C9665o1 c9665o1 = c9663o.f39883F;
            Object objM18890g = c9665o1.m18890g(c9665o1.f39932g, 0);
            AbstractC6405j.m14276d(objM18890g, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC9631d1 interfaceC9631d1 = (InterfaceC9631d1) objM18890g;
            C9665o1 c9665o2 = c9663o.f39883F;
            Object objM18890g2 = c9665o2.m18890g(c9665o2.f39932g, 1);
            AbstractC6405j.m14276d(objM18890g2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC9631d1 interfaceC9631d2 = (InterfaceC9631d1) objM18890g2;
            C0975e c0975eM18759Q = m18759Q(c9638f1Arr, interfaceC9631d1M18868m, interfaceC9631d2);
            if (!c9663o.m18879x() || c9663o.f39917x || !interfaceC9631d2.equals(c0975eM18759Q)) {
                interfaceC9631d1M18851Y = c9663o.m18851Y(interfaceC9631d1M18868m, c0975eM18759Q);
                if (c9663o.f39917x || !AbstractC6405j.m14274b(interfaceC9631d1M18851Y, interfaceC9631d1)) {
                    z9 = true;
                }
                if (z9 && !c9663o.f39892O) {
                    c9663o.m18832E(interfaceC9631d1M18851Y);
                }
                c1474v.m3307c(c9663o.f39915v ? 1 : 0);
                c9663o.f39915v = z9;
                c9663o.f39887J = interfaceC9631d1M18851Y;
                c9663o.m18839M(f39766c, 202, interfaceC9631d1M18851Y, 0);
                function2.invoke(c9663o, Integer.valueOf((i11 >> 3) & 14));
                c9663o.m18871p(false);
                c9663o.m18871p(false);
                c9663o.f39915v = c1474v.m3306b() != 0;
                c9663o.f39887J = null;
                c9641g1M18873r = c9663o.m18873r();
                if (c9641g1M18873r != null) {
                    c9641g1M18873r.f39799d = new C0971a(c9638f1Arr, function2, i11, 3);
                }
            }
            c9663o.f39904k = c9663o.f39883F.m18895l() + c9663o.f39904k;
            interfaceC9631d1M18851Y = interfaceC9631d1;
        }
        z9 = false;
        if (z9) {
            c9663o.m18832E(interfaceC9631d1M18851Y);
        }
        c1474v.m3307c(c9663o.f39915v ? 1 : 0);
        c9663o.f39915v = z9;
        c9663o.f39887J = interfaceC9631d1M18851Y;
        c9663o.m18839M(f39766c, 202, interfaceC9631d1M18851Y, 0);
        function2.invoke(c9663o, Integer.valueOf((i11 >> 3) & 14));
        c9663o.m18871p(false);
        c9663o.m18871p(false);
        c9663o.f39915v = c1474v.m3306b() != 0;
        c9663o.f39887J = null;
        c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0971a(c9638f1Arr, function2, i11, 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m18762c(Object obj, Function1 function1, C9663o c9663o) {
        boolean zM18861f = c9663o.m18861f(obj);
        Object objM18834G = c9663o.m18834G();
        if (zM18861f || objM18834G == C9654l.f39858a) {
            objM18834G = new C9622b0(function1);
            c9663o.m18852Z(objM18834G);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m18763d(Object obj, Function2 function2, C9663o c9663o) {
        CoroutineContext coroutineContextMo18809h = c9663o.f39895b.mo18809h();
        boolean zM18861f = c9663o.m18861f(obj);
        Object objM18834G = c9663o.m18834G();
        if (zM18861f || objM18834G == C9654l.f39858a) {
            objM18834G = new C9658m0(coroutineContextMo18809h, function2);
            c9663o.m18852Z(objM18834G);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m18764e(Function0 function0, C9663o c9663o) {
        C9970d0 c9970d0 = c9663o.f39889L.f40821b.f40818a;
        C9988v c9988v = C9988v.f40867c;
        int i11 = c9988v.f40836b;
        c9970d0.m19264h(c9988v);
        AbstractC11820na.m21126b(c9970d0, 0, function0);
        int i12 = c9970d0.f40844g;
        int i13 = c9988v.f40835a;
        if (i12 == C9970d0.m19257a(c9970d0, i13) && c9970d0.f40845h == C9970d0.m19257a(c9970d0, i11)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            if (((1 << i15) & c9970d0.f40844g) != 0) {
                if (i14 > 0) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
                sb2.append(c9988v.mo19250b(i15));
                i14++;
            }
        }
        String string = sb2.toString();
        StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
        int i16 = 0;
        for (int i17 = 0; i17 < i11; i17++) {
            if (((1 << i17) & c9970d0.f40845h) != 0) {
                if (i14 > 0) {
                    sbM17553n.append(ArcCommonLog.TAG_COMMA);
                }
                sbM17553n.append(c9988v.mo19256c(i17));
                i16++;
            }
        }
        String string2 = sbM17553n.toString();
        AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(c9988v);
        sb3.append(". Not all arguments were provided. Missing ");
        AbstractC8471a.m17561v(sb3, i14, " int arguments (", string, ") and ");
        AbstractC8471a.m17536A(sb3, i16, " object arguments (", string2, ").");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m18765f(int i11, int[] iArr) {
        return (iArr[(i11 * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: renamed from: g */
    public static final int m18766g(int i11, int[] iArr) {
        return iArr[(i11 * 5) + 4];
    }

    /* JADX INFO: renamed from: h */
    public static final int m18767h(int i11, int[] iArr) {
        return iArr[(i11 * 5) + 3];
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m18768i(int i11, int[] iArr) {
        return (iArr[(i11 * 5) + 1] & 268435456) != 0;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m18769j(int i11, int[] iArr) {
        return (iArr[(i11 * 5) + 1] & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m18770k(int i11, int[] iArr) {
        return (iArr[(i11 * 5) + 1] & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: l */
    public static final int m18771l(ArrayList arrayList, int i11, int i12) {
        int iM18754L = m18754L(arrayList, i11, i12);
        return iM18754L >= 0 ? iM18754L : -(iM18754L + 1);
    }

    /* JADX INFO: renamed from: m */
    public static final int m18772m(int i11, int[] iArr) {
        return iArr[(i11 * 5) + 1] & 67108863;
    }

    /* JADX INFO: renamed from: n */
    public static final int m18773n(int i11, int[] iArr) {
        return iArr[(i11 * 5) + 2];
    }

    /* JADX INFO: renamed from: o */
    public static final void m18774o(int i11, int i12, List list) {
        int iM18785z = m18785z(i11, list);
        if (iM18785z < 0) {
            iM18785z = -(iM18785z + 1);
        }
        while (iM18785z < list.size() && ((C9646i0) list.get(iM18785z)).f39810b < i12) {
            list.remove(iM18785z);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final int m18775p(int i11, int[] iArr) {
        int i12 = i11 * 5;
        int i13 = iArr[i12 + 4];
        int i14 = 1;
        switch (iArr[i12 + 1] >> 28) {
            case 0:
                i14 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i14 = 2;
                break;
            default:
                i14 = 3;
                break;
        }
        return i14 + i13;
    }

    /* JADX INFO: renamed from: q */
    public static final void m18776q(int i11, int i12, int[] iArr) {
        m18753K(i12 >= 0);
        iArr[(i11 * 5) + 3] = i12;
    }

    /* JADX INFO: renamed from: r */
    public static final void m18777r(int i11, int i12, int[] iArr) {
        m18753K(i12 >= 0 && i12 < 67108863);
        int i13 = (i11 * 5) + 1;
        iArr[i13] = i12 | (iArr[i13] & (-67108864));
    }

    /* JADX INFO: renamed from: s */
    public static final void m18778s(String str) {
        throw new C9651k(AbstractC2834b.m8493j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX INFO: renamed from: t */
    public static final void m18779t(String str) {
        throw new C9651k(AbstractC2834b.m8493j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX INFO: renamed from: u */
    public static final C5518c m18780u(C9663o c9663o) {
        C0940y c0940y = C0940y.f3999b;
        CoroutineContext coroutineContextMo18809h = c9663o.f39895b.mo18809h();
        return AbstractC0878d0.m2361c(coroutineContextMo18809h.mo2091j(new C0873b1((Job) coroutineContextMo18809h.mo2090U(c0940y))).mo2091j(C8703g.f36530a));
    }

    /* JADX INFO: renamed from: v */
    public static final long m18781v() {
        return Thread.currentThread().getId();
    }

    /* JADX INFO: renamed from: w */
    public static final void m18782w(C9674r1 c9674r1, C0138j0 c0138j0) {
        int i11;
        int iM18917c;
        int iM18928o;
        int i12 = c9674r1.f39973t;
        int i13 = c9674r1.f39974u;
        while (i12 < i13) {
            Object objM18936w = c9674r1.m18936w(i12);
            if (objM18936w instanceof InterfaceC9648j) {
                InterfaceC9648j interfaceC9648j = (InterfaceC9648j) objM18936w;
                c0138j0.m367i(interfaceC9648j, c9674r1.m18928o() - c9674r1.m18907E(c9674r1.m18929p(i12), c9674r1.f39955b), -1, -1);
            }
            int iM18907E = c9674r1.m18907E(c9674r1.m18929p(i12), c9674r1.f39955b);
            int i14 = i12 + 1;
            int iM18920f = c9674r1.m18920f(c9674r1.m18929p(i14), c9674r1.f39955b);
            int i15 = iM18907E;
            while (i15 < iM18920f) {
                int i16 = i15 - iM18907E;
                Object obj = c9674r1.f39956c[c9674r1.m18921g(i15)];
                boolean z9 = obj instanceof C9659m1;
                C9664o0 c9664o0 = C9654l.f39858a;
                if (z9) {
                    C9659m1 c9659m1 = (C9659m1) obj;
                    InterfaceC9656l1 interfaceC9656l1 = c9659m1.f39867a;
                    if (interfaceC9656l1 instanceof C9657m) {
                        i11 = i13;
                    } else {
                        int iM18921g = c9674r1.m18921g(c9674r1.m18908F(i12, i16));
                        Object[] objArr = c9674r1.f39956c;
                        i11 = i13;
                        Object obj2 = objArr[iM18921g];
                        objArr[iM18921g] = c9664o0;
                        if (obj != obj2) {
                            m18778s("Slot table is out of sync");
                            throw null;
                        }
                        int iM18928o2 = c9674r1.m18928o() - i16;
                        C9625c c9625c = c9659m1.f39868b;
                        if (c9625c == null || !c9625c.m18741a()) {
                            iM18917c = -1;
                            iM18928o = -1;
                        } else {
                            iM18917c = c9674r1.m18917c(c9625c);
                            iM18928o = c9674r1.m18928o() - c9674r1.m18920f(c9674r1.m18929p(c9674r1.m18930q(iM18917c) + iM18917c), c9674r1.f39955b);
                        }
                        c0138j0.m367i(interfaceC9656l1, iM18928o2, iM18917c, iM18928o);
                    }
                } else {
                    i11 = i13;
                    if (obj instanceof C9641g1) {
                        int iM18921g2 = c9674r1.m18921g(c9674r1.m18908F(i12, i16));
                        Object[] objArr2 = c9674r1.f39956c;
                        Object obj3 = objArr2[iM18921g2];
                        objArr2[iM18921g2] = c9664o0;
                        if (obj != obj3) {
                            m18778s("Slot table is out of sync");
                            throw null;
                        }
                        ((C9641g1) obj).m18792d();
                    } else {
                        continue;
                    }
                }
                i15++;
                i13 = i11;
            }
            i12 = i14;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final C10629d m18783x() {
        C7238b c7238b = AbstractC9692x1.f40012b;
        C10629d c10629d = (C10629d) c7238b.m15563p();
        if (c10629d != null) {
            return c10629d;
        }
        C10629d c10629d2 = new C10629d(new C3716v[0]);
        c7238b.m15546G(c10629d2);
        return c10629d2;
    }

    /* JADX INFO: renamed from: y */
    public static final C9618a0 m18784y(Function0 function0) {
        C7238b c7238b = AbstractC9692x1.f40011a;
        return new C9618a0(function0, null);
    }

    /* JADX INFO: renamed from: z */
    public static final int m18785z(int i11, List list) {
        int size = list.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int iM14279g = AbstractC6405j.m14279g(((C9646i0) list.get(i13)).f39810b, i11);
            if (iM14279g < 0) {
                i12 = i13 + 1;
            } else {
                if (iM14279g <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }
}
