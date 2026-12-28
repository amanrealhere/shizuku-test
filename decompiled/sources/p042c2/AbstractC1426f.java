package p042c2;

import androidx.fragment.app.C0436e0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0040l;
import p003a2.InterfaceC0042m;
import p008a7.C0138j0;
import p024b1.C0975e;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p450t0.AbstractC9635e1;
import p450t0.C9629d;
import p492v0.C10626a;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1426f {

    /* JADX INFO: renamed from: a */
    public static final C1420d f5721a = new C1420d(0);

    /* JADX INFO: renamed from: a */
    public static final long m3116a(float f11, boolean z9) {
        return ((z9 ? 1L : 0L) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) Float.floatToIntBits(f11)) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final void m3117b(C10629d c10629d, AbstractC4518k abstractC4518k) {
        C10629d c10629dM3187w = m3137v(abstractC4518k).m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            int i12 = i11 - 1;
            Object[] objArr = c10629dM3187w.f42455a;
            do {
                c10629d.m19930b((AbstractC4518k) ((C1433h0) objArr[i12]).f5763p2.f389f);
                i12--;
            } while (i12 >= 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m3118c(AbstractC1475v0 abstractC1475v0, C0040l c0040l) {
        AbstractC1475v0 abstractC1475v0Mo3231g0 = abstractC1475v0.mo3231g0();
        if (abstractC1475v0Mo3231g0 == null) {
            AbstractC12687ve.m22203b("Child of " + abstractC1475v0 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (abstractC1475v0.mo3235k0().mo101a().containsKey(c0040l)) {
            Integer num = (Integer) abstractC1475v0.mo3235k0().mo101a().get(c0040l);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iMo107S = abstractC1475v0Mo3231g0.mo107S(c0040l);
            if (iMo107S != Integer.MIN_VALUE) {
                abstractC1475v0Mo3231g0.f5954s = true;
                abstractC1475v0.f5949H = true;
                abstractC1475v0.mo3238o0();
                abstractC1475v0Mo3231g0.f5954s = false;
                abstractC1475v0.f5949H = false;
                return iMo107S + ((int) (c0040l instanceof C0040l ? abstractC1475v0Mo3231g0.mo3237m0() & SeslTokenColorPrimitives.basic_token_gray_white : abstractC1475v0Mo3231g0.mo3237m0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3119d(C1416c c1416c) {
        C1488z1 c1488z1 = (C1488z1) m3137v(c1416c).f5763p2.f388e;
        AbstractC6405j.m14276d(c1488z1, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return c1488z1.f5982Z;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC4518k m3120e(InterfaceC1447m interfaceC1447m, int i11) {
        AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1447m).f22174a.f22179f;
        if (abstractC4518k == null || (abstractC4518k.f22177d & i11) == 0) {
            return null;
        }
        while (abstractC4518k != null) {
            int i12 = abstractC4518k.f22176c;
            if ((i12 & 2) != 0) {
                return null;
            }
            if ((i12 & i11) != 0) {
                return abstractC4518k;
            }
            abstractC4518k = abstractC4518k.f22179f;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC4518k m3121f(C10629d c10629d) {
        if (c10629d == null || c10629d.m19939l()) {
            return null;
        }
        return (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final InterfaceC1483y m3122g(AbstractC4518k abstractC4518k) {
        if ((abstractC4518k.f22176c & 2) != 0) {
            if (abstractC4518k instanceof InterfaceC1483y) {
                return (InterfaceC1483y) abstractC4518k;
            }
            if (abstractC4518k instanceof AbstractC1450n) {
                AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518k).f5839V1;
                while (abstractC4518k2 != 0) {
                    if (abstractC4518k2 instanceof InterfaceC1483y) {
                        return (InterfaceC1483y) abstractC4518k2;
                    }
                    abstractC4518k2 = (!(abstractC4518k2 instanceof AbstractC1450n) || (abstractC4518k2.f22176c & 2) == 0) ? abstractC4518k2.f22179f : ((AbstractC1450n) abstractC4518k2).f5839V1;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final int m3123h(long j11, long j12) {
        boolean z9 = ((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) != 0;
        if (z9 != (((int) (SeslTokenColorPrimitives.basic_token_gray_white & j12)) != 0)) {
            return z9 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j11 >> 32)) - Float.intBitsToFloat((int) (j12 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final Object m3124i(InterfaceC1444l interfaceC1444l, AbstractC9635e1 abstractC9635e1) {
        if (!((AbstractC4518k) interfaceC1444l).f22174a.f22173Y) {
            AbstractC12687ve.m22203b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        C0975e c0975e = (C0975e) m3137v(interfaceC1444l).f5759l2;
        c0975e.getClass();
        return C9629d.m18749G(c0975e, abstractC9635e1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: j */
    public static final InterfaceC1415b2 m3125j(InterfaceC1447m interfaceC1447m, Object obj) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1447m).f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = m3137v(interfaceC1447m);
        while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                        ?? M3121f = abstractC4518k2;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC1415b2) {
                                InterfaceC1415b2 interfaceC1415b2 = (InterfaceC1415b2) M3121f;
                                if (obj.equals(interfaceC1415b2.mo3081g())) {
                                    return interfaceC1415b2;
                                }
                            } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                int i11 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k3 != null) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                                        i11++;
                                        c10629d = c10629d;
                                        if (i11 == 1) {
                                            M3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == 0) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                    abstractC4518k3 = abstractC4518k3.f22179f;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                }
                                if (i11 == 1) {
                                }
                            }
                            M3121f = m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [c2.b2, c2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: k */
    public static final InterfaceC1415b2 m3126k(InterfaceC1415b2 interfaceC1415b2) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1415b2).f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = m3137v(interfaceC1415b2);
        while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                        ?? M3121f = abstractC4518k2;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC1415b2) {
                                InterfaceC1415b2 interfaceC1415b3 = (InterfaceC1415b2) M3121f;
                                if (AbstractC6405j.m14274b(interfaceC1415b2.mo3081g(), interfaceC1415b3.mo3081g()) && interfaceC1415b2.getClass() == interfaceC1415b3.getClass()) {
                                    return interfaceC1415b3;
                                }
                            } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                int i11 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k3 != null) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                                        i11++;
                                        c10629d = c10629d;
                                        if (i11 == 1) {
                                            M3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == 0) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                    abstractC4518k3 = abstractC4518k3.f22179f;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                }
                                if (i11 == 1) {
                                }
                            }
                            M3121f = m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final ArrayList m3127l(InterfaceC0042m interfaceC0042m) {
        AbstractC6405j.m14276d(interfaceC0042m, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        C1433h0 c1433h0Mo3234j0 = ((AbstractC1475v0) interfaceC0042m).mo3234j0();
        boolean zM3132q = m3132q(c1433h0Mo3234j0);
        C10626a c10626a = (C10626a) c1433h0Mo3234j0.m3181q();
        C10629d c10629d = c10626a.f42449a;
        ArrayList arrayList = new ArrayList(c10629d.f42457c);
        int i11 = c10629d.f42457c;
        for (int i12 = 0; i12 < i11; i12++) {
            C1433h0 c1433h0 = (C1433h0) c10626a.get(i12);
            arrayList.add(zM3132q ? c1433h0.m3177m() : c1433h0.m3178n());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static final int m3128m(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static final void m3129n(InterfaceC1453o interfaceC1453o) {
        if (((AbstractC4518k) interfaceC1453o).f22174a.f22173Y) {
            m3135t(interfaceC1453o, 1).m3216H0();
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m3130o(InterfaceC1483y interfaceC1483y) {
        m3137v(interfaceC1483y).m3147B();
    }

    /* JADX INFO: renamed from: p */
    public static final void m3131p(InterfaceC1485y1 interfaceC1485y1) {
        m3137v(interfaceC1485y1).m3148C();
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m3132q(C1433h0 c1433h0) {
        int i11 = AbstractC1410a1.f5694a[c1433h0.f5764q2.f5911c.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        if (i11 != 5) {
            throw new C0436e0(7);
        }
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        if (c1433h0M3184t != null) {
            return m3132q(c1433h0M3184t);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m3133r(C1433h0 c1433h0) {
        if (c1433h0.f5751c == null) {
            return false;
        }
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        return (c1433h0M3184t != null ? c1433h0M3184t.f5751c : null) == null || c1433h0.f5764q2.f5910b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static final void m3134s(AbstractC4518k abstractC4518k, Function0 function0) {
        C1455o1 c1455o1 = abstractC4518k.f22180s;
        if (c1455o1 == null) {
            c1455o1 = new C1455o1((InterfaceC1452n1) abstractC4518k);
            abstractC4518k.f22180s = c1455o1;
        }
        ((C3790r) m3138w(abstractC4518k)).getSnapshotObserver().m3304a(c1455o1, C1423e.f5718s, function0);
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC1440j1 m3135t(InterfaceC1447m interfaceC1447m, int i11) {
        AbstractC1440j1 abstractC1440j1 = ((AbstractC4518k) interfaceC1447m).f22174a.f22168H;
        AbstractC6405j.m14275c(abstractC1440j1);
        if (abstractC1440j1.mo3073B0() != interfaceC1447m || !AbstractC1443k1.m3256h(i11)) {
            return abstractC1440j1;
        }
        AbstractC1440j1 abstractC1440j2 = abstractC1440j1.f5813Y;
        AbstractC6405j.m14275c(abstractC1440j2);
        return abstractC1440j2;
    }

    /* JADX INFO: renamed from: u */
    public static final AbstractC1440j1 m3136u(InterfaceC1447m interfaceC1447m) {
        if (!((AbstractC4518k) interfaceC1447m).f22174a.f22173Y) {
            AbstractC12687ve.m22203b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        AbstractC1440j1 abstractC1440j1M3135t = m3135t(interfaceC1447m, 2);
        if (abstractC1440j1M3135t.mo3073B0().f22173Y) {
            return abstractC1440j1M3135t;
        }
        AbstractC12687ve.m22203b("LayoutCoordinates is not attached.");
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static final C1433h0 m3137v(InterfaceC1447m interfaceC1447m) {
        AbstractC1440j1 abstractC1440j1 = ((AbstractC4518k) interfaceC1447m).f22174a.f22168H;
        if (abstractC1440j1 != null) {
            return abstractC1440j1.f5812X;
        }
        AbstractC12687ve.m22204c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public static final InterfaceC1464r1 m3138w(InterfaceC1447m interfaceC1447m) {
        InterfaceC1464r1 interfaceC1464r1 = m3137v(interfaceC1447m).f5742L;
        if (interfaceC1464r1 != null) {
            return interfaceC1464r1;
        }
        AbstractC12687ve.m22204c("This node does not have an owner.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [c2.b2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v10, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: x */
    public static final void m3139x(InterfaceC1415b2 interfaceC1415b2, Function1 function1) {
        AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1415b2).f22174a;
        if (!abstractC4518k.f22173Y) {
            AbstractC12687ve.m22203b("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            m3117b(c10629d, abstractC4518k);
        } else {
            c10629d.m19930b(abstractC4518k2);
        }
        while (c10629d.m19940m()) {
            AbstractC4518k abstractC4518k3 = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
            if ((abstractC4518k3.f22177d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                AbstractC4518k abstractC4518k4 = abstractC4518k3;
                while (true) {
                    if (abstractC4518k4 != null) {
                        if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                            ?? c10629d2 = 0;
                            ?? M3121f = abstractC4518k4;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC1415b2) {
                                    InterfaceC1415b2 interfaceC1415b3 = (InterfaceC1415b2) M3121f;
                                    EnumC1411a2 enumC1411a2 = (AbstractC6405j.m14274b(interfaceC1415b2.mo3081g(), interfaceC1415b3.mo3081g()) && interfaceC1415b2.getClass() == interfaceC1415b3.getClass()) ? (EnumC1411a2) function1.invoke(interfaceC1415b3) : EnumC1411a2.ContinueTraversal;
                                    if (enumC1411a2 != EnumC1411a2.CancelTraversal) {
                                        if (enumC1411a2 == EnumC1411a2.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k5 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i11 = 0;
                                    M3121f = M3121f;
                                    c10629d2 = c10629d2;
                                    while (abstractC4518k5 != null) {
                                        if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                                            i11++;
                                            c10629d2 = c10629d2;
                                            if (i11 == 1) {
                                                M3121f = abstractC4518k5;
                                            } else {
                                                if (c10629d2 == 0) {
                                                    c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (M3121f != 0) {
                                                    c10629d2.m19930b(M3121f);
                                                    M3121f = 0;
                                                }
                                                c10629d2.m19930b(abstractC4518k5);
                                            }
                                        }
                                        abstractC4518k5 = abstractC4518k5.f22179f;
                                        M3121f = M3121f;
                                        c10629d2 = c10629d2;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M3121f = m3121f(c10629d2);
                            }
                        }
                        abstractC4518k4 = abstractC4518k4.f22179f;
                    }
                }
            }
            m3117b(c10629d, abstractC4518k3);
        }
    }
}
