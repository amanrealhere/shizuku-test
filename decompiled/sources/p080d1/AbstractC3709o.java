package p080d1;

import ac.C0222h;
import com.google.protobuf.EnumC1814f0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p306m8.C7238b;
import p450t0.C9632d2;
import p450t0.C9633e;
import p492v0.C10631f;
import p600z.C12958y;

/* JADX INFO: renamed from: d1.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3709o {

    /* JADX INFO: renamed from: a */
    public static final C7238b f19854a = new C7238b(22);

    /* JADX INFO: renamed from: b */
    public static final Object f19855b = new Object();

    /* JADX INFO: renamed from: c */
    public static C3707m f19856c;

    /* JADX INFO: renamed from: d */
    public static int f19857d;

    /* JADX INFO: renamed from: e */
    public static final C3705k f19858e;

    /* JADX INFO: renamed from: f */
    public static final C0222h f19859f;

    /* JADX INFO: renamed from: g */
    public static Object f19860g;

    /* JADX INFO: renamed from: h */
    public static Object f19861h;

    /* JADX INFO: renamed from: i */
    public static final AtomicReference f19862i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC3702h f19863j;

    /* JADX INFO: renamed from: k */
    public static final C9633e f19864k;

    static {
        C3707m c3707m = C3707m.f19846e;
        f19856c = c3707m;
        f19857d = 2;
        C3705k c3705k = new C3705k();
        c3705k.f19837c = new int[16];
        c3705k.f19838d = new int[16];
        int[] iArr = new int[16];
        int i11 = 0;
        while (i11 < 16) {
            int i12 = i11 + 1;
            iArr[i11] = i12;
            i11 = i12;
        }
        c3705k.f19839e = iArr;
        f19858e = c3705k;
        C0222h c0222h = new C0222h((char) 0, 3);
        c0222h.f677c = new int[16];
        c0222h.f678d = new C9632d2[16];
        f19859f = c0222h;
        C7339v c7339v = C7339v.f30921a;
        f19860g = c7339v;
        f19861h = c7339v;
        int i13 = f19857d;
        f19857d = i13 + 1;
        C3693c c3693c = new C3693c(i13, c3707m);
        f19856c = f19856c.m10959k(c3693c.f19831b);
        AtomicReference atomicReference = new AtomicReference(c3693c);
        f19862i = atomicReference;
        f19863j = (AbstractC3702h) atomicReference.get();
        f19864k = new C9633e(0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m10960a() {
        m10965f(C3708n.f19851c);
    }

    /* JADX INFO: renamed from: b */
    public static final Function1 m10961b(Function1 function1, Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new C3689a(2, function1, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final HashMap m10962c(C3695d c3695d, C3695d c3695d2, C3707m c3707m) {
        long[] jArr;
        int i11;
        C3707m c3707m2;
        long[] jArr2;
        int i12;
        C12958y c12958yMo10937w = c3695d2.mo10937w();
        int iMo10943d = c3695d.mo10943d();
        if (c12958yMo10937w != null) {
            C3707m c3707mM10958j = c3695d2.mo10944e().m10959k(c3695d2.mo10943d()).m10958j(c3695d2.f19806j);
            Object[] objArr = c12958yMo10937w.f47928b;
            long[] jArr3 = c12958yMo10937w.f47927a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i13 = 0;
                HashMap map = null;
                while (true) {
                    long j11 = jArr3[i13];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((255 & j11) < 128) {
                                InterfaceC3720z interfaceC3720z = (InterfaceC3720z) objArr[(i13 << 3) + i16];
                                AbstractC3692b0 abstractC3692b0Mo10984e = interfaceC3720z.mo10984e();
                                i12 = i14;
                                AbstractC3692b0 abstractC3692b0M10978s = m10978s(abstractC3692b0Mo10984e, iMo10943d, c3707m);
                                if (abstractC3692b0M10978s == null) {
                                    jArr2 = jArr3;
                                } else {
                                    jArr2 = jArr3;
                                    AbstractC3692b0 abstractC3692b0M10978s2 = m10978s(abstractC3692b0Mo10984e, iMo10943d, c3707mM10958j);
                                    if (abstractC3692b0M10978s2 != null && !abstractC3692b0M10978s.equals(abstractC3692b0M10978s2)) {
                                        AbstractC3692b0 abstractC3692b0M10978s3 = m10978s(abstractC3692b0Mo10984e, c3695d2.mo10943d(), c3695d2.mo10944e());
                                        if (abstractC3692b0M10978s3 == null) {
                                            m10977r();
                                            throw null;
                                        }
                                        AbstractC3692b0 abstractC3692b0Mo11005f = interfaceC3720z.mo11005f(abstractC3692b0M10978s2, abstractC3692b0M10978s, abstractC3692b0M10978s3);
                                        if (abstractC3692b0Mo11005f == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(abstractC3692b0M10978s, abstractC3692b0Mo11005f);
                                        map = map;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                i12 = i14;
                            }
                            j11 >>= i12;
                            i16++;
                            i14 = i12;
                            jArr3 = jArr2;
                            iMo10943d = iMo10943d;
                            c3707mM10958j = c3707mM10958j;
                        }
                        jArr = jArr3;
                        i11 = iMo10943d;
                        c3707m2 = c3707mM10958j;
                        if (i15 != i14) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        i11 = iMo10943d;
                        c3707m2 = c3707mM10958j;
                    }
                    if (i13 == length) {
                        return map;
                    }
                    i13++;
                    jArr3 = jArr;
                    iMo10943d = i11;
                    c3707mM10958j = c3707m2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final void m10963d(AbstractC3702h abstractC3702h) {
        int i11;
        if (f19856c.m10957h(abstractC3702h.mo10943d())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: id=");
        sb2.append(abstractC3702h.mo10943d());
        sb2.append(", disposed=");
        sb2.append(abstractC3702h.f19832c);
        sb2.append(", applied=");
        C3695d c3695d = abstractC3702h instanceof C3695d ? (C3695d) abstractC3702h : null;
        sb2.append(c3695d != null ? Boolean.valueOf(c3695d.f19809m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f19855b) {
            C3705k c3705k = f19858e;
            i11 = c3705k.f19835a > 0 ? ((int[]) c3705k.f19837c)[0] : -1;
        }
        sb2.append(i11);
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: e */
    public static final C3707m m10964e(C3707m c3707m, int i11, int i12) {
        while (i11 < i12) {
            c3707m = c3707m.m10959k(i11);
            i11++;
        }
        return c3707m;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: f */
    public static final Object m10965f(Function1 function1) {
        Object obj;
        C12958y c12958y;
        Object objM10981v;
        AbstractC3702h abstractC3702h = f19863j;
        AbstractC6405j.m14276d(abstractC3702h, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f19855b) {
            try {
                obj = f19862i.get();
                c12958y = ((C3693c) obj).f19804h;
                if (c12958y != null) {
                    f19864k.addAndGet(1);
                }
                objM10981v = m10981v((AbstractC3702h) obj, function1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c12958y != null) {
            try {
                ?? r5 = f19860g;
                int size = r5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((Function2) r5.get(i11)).invoke(new C10631f(c12958y), obj);
                }
                f19864k.addAndGet(-1);
            } catch (Throwable th3) {
                f19864k.addAndGet(-1);
                throw th3;
            }
        }
        synchronized (f19855b) {
            m10966g();
            if (c12958y != null) {
                Object[] objArr = c12958y.f47928b;
                long[] jArr = c12958y.f47927a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j11 = jArr[i12];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                        } else {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j11) < 128) {
                                    m10976q((InterfaceC3720z) objArr[(i12 << 3) + i14]);
                                }
                                j11 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        }
        return objM10981v;
    }

    /* JADX INFO: renamed from: g */
    public static final void m10966g() {
        C0222h c0222h = f19859f;
        int i11 = c0222h.f676b;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            C9632d2 c9632d2 = ((C9632d2[]) c0222h.f678d)[i12];
            Object obj = c9632d2 != null ? c9632d2.get() : null;
            if (obj != null && m10975p((InterfaceC3720z) obj)) {
                if (i13 != i12) {
                    ((C9632d2[]) c0222h.f678d)[i13] = c9632d2;
                    int[] iArr = (int[]) c0222h.f677c;
                    iArr[i13] = iArr[i12];
                }
                i13++;
            }
            i12++;
        }
        for (int i14 = i13; i14 < i11; i14++) {
            ((C9632d2[]) c0222h.f678d)[i14] = null;
            ((int[]) c0222h.f677c)[i14] = 0;
        }
        if (i13 != i11) {
            c0222h.f676b = i13;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC3702h m10967h(AbstractC3702h abstractC3702h, Function1 function1, boolean z9) {
        boolean z11 = abstractC3702h instanceof C3695d;
        if (z11 || abstractC3702h == null) {
            return new C3698e0(z11 ? (C3695d) abstractC3702h : null, function1, null, false, z9);
        }
        return new C3700f0(abstractC3702h, function1, z9);
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC3692b0 m10968i(AbstractC3692b0 abstractC3692b0) {
        AbstractC3692b0 abstractC3692b0M10978s;
        AbstractC3702h abstractC3702hM10970k = m10970k();
        AbstractC3692b0 abstractC3692b0M10978s2 = m10978s(abstractC3692b0, abstractC3702hM10970k.mo10943d(), abstractC3702hM10970k.mo10944e());
        if (abstractC3692b0M10978s2 != null) {
            return abstractC3692b0M10978s2;
        }
        synchronized (f19855b) {
            AbstractC3702h abstractC3702hM10970k2 = m10970k();
            abstractC3692b0M10978s = m10978s(abstractC3692b0, abstractC3702hM10970k2.mo10943d(), abstractC3702hM10970k2.mo10944e());
        }
        if (abstractC3692b0M10978s != null) {
            return abstractC3692b0M10978s;
        }
        m10977r();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC3692b0 m10969j(AbstractC3692b0 abstractC3692b0, AbstractC3702h abstractC3702h) {
        AbstractC3692b0 abstractC3692b0M10978s = m10978s(abstractC3692b0, abstractC3702h.mo10943d(), abstractC3702h.mo10944e());
        if (abstractC3692b0M10978s != null) {
            return abstractC3692b0M10978s;
        }
        m10977r();
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC3702h m10970k() {
        AbstractC3702h abstractC3702h = (AbstractC3702h) f19854a.m15563p();
        return abstractC3702h == null ? (AbstractC3702h) f19862i.get() : abstractC3702h;
    }

    /* JADX INFO: renamed from: l */
    public static final Function1 m10971l(Function1 function1, Function1 function2, boolean z9) {
        if (!z9) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new C3689a(1, function1, function2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:33:0x005a BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0057]] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC3692b0 m10972m(AbstractC3692b0 abstractC3692b0, InterfaceC3720z interfaceC3720z) {
        boolean z9;
        int i11 = f19857d;
        C3705k c3705k = f19858e;
        if (c3705k.f19835a > 0) {
            i11 = ((int[]) c3705k.f19837c)[0];
        }
        int i12 = i11 - 1;
        AbstractC3692b0 abstractC3692b1 = null;
        AbstractC3692b0 abstractC3692b2 = null;
        for (AbstractC3692b0 abstractC3692b0Mo10984e = interfaceC3720z.mo10984e(); abstractC3692b0Mo10984e != null; abstractC3692b0Mo10984e = abstractC3692b0Mo10984e.f19797b) {
            int i13 = abstractC3692b0Mo10984e.f19796a;
            if (i13 != 0) {
                if (i13 != 0 && i13 <= i12) {
                    if ((r6 = i13 + 0) < 0) {
                        z9 = false;
                        if (z9) {
                            if (abstractC3692b2 == null) {
                                if (abstractC3692b0Mo10984e.f19796a < abstractC3692b2.f19796a) {
                                    abstractC3692b1 = abstractC3692b2;
                                    break;
                                }
                                break;
                            }
                            abstractC3692b2 = abstractC3692b0Mo10984e;
                        } else {
                            continue;
                        }
                    } else {
                        z9 = false;
                        if (z9) {
                            if (abstractC3692b2 == null) {
                                if (abstractC3692b0Mo10984e.f19796a < abstractC3692b2.f19796a) {
                                    abstractC3692b1 = abstractC3692b2;
                                    break;
                                }
                                break;
                            }
                            abstractC3692b2 = abstractC3692b0Mo10984e;
                        } else {
                            continue;
                        }
                    }
                }
            }
            abstractC3692b1 = abstractC3692b0Mo10984e;
            break;
        }
        if (abstractC3692b1 != null) {
            abstractC3692b1.f19796a = EnumC1814f0.EDITION_MAX_VALUE;
            return abstractC3692b1;
        }
        AbstractC3692b0 abstractC3692b0Mo10919b = abstractC3692b0.mo10919b();
        abstractC3692b0Mo10919b.f19796a = EnumC1814f0.EDITION_MAX_VALUE;
        abstractC3692b0Mo10919b.f19797b = interfaceC3720z.mo10984e();
        interfaceC3720z.mo10985h(abstractC3692b0Mo10919b);
        return abstractC3692b0Mo10919b;
    }

    /* JADX INFO: renamed from: n */
    public static final void m10973n(AbstractC3702h abstractC3702h, InterfaceC3720z interfaceC3720z) {
        abstractC3702h.mo10935s(abstractC3702h.mo10931h() + 1);
        Function1 function1Mo10932i = abstractC3702h.mo10932i();
        if (function1Mo10932i != null) {
            function1Mo10932i.invoke(interfaceC3720z);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC3692b0 m10974o(AbstractC3692b0 abstractC3692b0, AbstractC3690a0 abstractC3690a0, AbstractC3702h abstractC3702h, AbstractC3692b0 abstractC3692b1) {
        AbstractC3692b0 abstractC3692b0M10972m;
        if (abstractC3702h.mo10930g()) {
            abstractC3702h.mo10933n(abstractC3690a0);
        }
        int iMo10943d = abstractC3702h.mo10943d();
        if (abstractC3692b1.f19796a == iMo10943d) {
            return abstractC3692b1;
        }
        synchronized (f19855b) {
            abstractC3692b0M10972m = m10972m(abstractC3692b0, abstractC3690a0);
        }
        abstractC3692b0M10972m.f19796a = iMo10943d;
        if (abstractC3692b1.f19796a != 1) {
            abstractC3702h.mo10933n(abstractC3690a0);
        }
        return abstractC3692b0M10972m;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m10975p(InterfaceC3720z interfaceC3720z) {
        AbstractC3692b0 abstractC3692b0;
        int i11 = f19857d;
        C3705k c3705k = f19858e;
        if (c3705k.f19835a > 0) {
            i11 = ((int[]) c3705k.f19837c)[0];
        }
        AbstractC3692b0 abstractC3692b1 = null;
        AbstractC3692b0 abstractC3692b0Mo10984e = null;
        int i12 = 0;
        for (AbstractC3692b0 abstractC3692b0Mo10984e2 = interfaceC3720z.mo10984e(); abstractC3692b0Mo10984e2 != null; abstractC3692b0Mo10984e2 = abstractC3692b0Mo10984e2.f19797b) {
            int i13 = abstractC3692b0Mo10984e2.f19796a;
            if (i13 != 0) {
                if (i13 >= i11) {
                    i12++;
                } else if (abstractC3692b1 == null) {
                    i12++;
                    abstractC3692b1 = abstractC3692b0Mo10984e2;
                } else {
                    if (i13 < abstractC3692b1.f19796a) {
                        abstractC3692b0 = abstractC3692b1;
                        abstractC3692b1 = abstractC3692b0Mo10984e2;
                    } else {
                        abstractC3692b0 = abstractC3692b0Mo10984e2;
                    }
                    if (abstractC3692b0Mo10984e == null) {
                        abstractC3692b0Mo10984e = interfaceC3720z.mo10984e();
                        AbstractC3692b0 abstractC3692b2 = abstractC3692b0Mo10984e;
                        while (true) {
                            if (abstractC3692b0Mo10984e == null) {
                                abstractC3692b0Mo10984e = abstractC3692b2;
                                break;
                            }
                            int i14 = abstractC3692b0Mo10984e.f19796a;
                            if (i14 >= i11) {
                                break;
                            }
                            if (abstractC3692b2.f19796a < i14) {
                                abstractC3692b2 = abstractC3692b0Mo10984e;
                            }
                            abstractC3692b0Mo10984e = abstractC3692b0Mo10984e.f19797b;
                        }
                    }
                    abstractC3692b1.f19796a = 0;
                    abstractC3692b1.mo10918a(abstractC3692b0Mo10984e);
                    abstractC3692b1 = abstractC3692b0;
                }
            }
        }
        return i12 > 1;
    }

    /* JADX INFO: renamed from: q */
    public static final void m10976q(InterfaceC3720z interfaceC3720z) {
        if (m10975p(interfaceC3720z)) {
            C0222h c0222h = f19859f;
            int i11 = c0222h.f676b;
            int iIdentityHashCode = System.identityHashCode(interfaceC3720z);
            int i12 = -1;
            if (i11 > 0) {
                int i13 = c0222h.f676b - 1;
                int i14 = 0;
                while (true) {
                    if (i14 > i13) {
                        i12 = -(i14 + 1);
                        break;
                    }
                    int i15 = (i14 + i13) >>> 1;
                    int i16 = ((int[]) c0222h.f677c)[i15];
                    if (i16 < iIdentityHashCode) {
                        i14 = i15 + 1;
                    } else if (i16 > iIdentityHashCode) {
                        i13 = i15 - 1;
                    } else {
                        C9632d2 c9632d2 = ((C9632d2[]) c0222h.f678d)[i15];
                        if (interfaceC3720z == (c9632d2 != null ? c9632d2.get() : null)) {
                            i12 = i15;
                            break;
                        }
                        int i17 = i15 - 1;
                        while (true) {
                            if (-1 >= i17 || ((int[]) c0222h.f677c)[i17] != iIdentityHashCode) {
                                i15++;
                                int i18 = c0222h.f676b;
                                while (true) {
                                    if (i15 >= i18) {
                                        i12 = -(c0222h.f676b + 1);
                                        break;
                                    }
                                    if (((int[]) c0222h.f677c)[i15] != iIdentityHashCode) {
                                        i12 = -(i15 + 1);
                                        break;
                                    }
                                    C9632d2 c9632d3 = ((C9632d2[]) c0222h.f678d)[i15];
                                    if ((c9632d3 != null ? c9632d3.get() : null) == interfaceC3720z) {
                                        i12 = i15;
                                        break;
                                    }
                                    i15++;
                                }
                            } else {
                                C9632d2 c9632d4 = ((C9632d2[]) c0222h.f678d)[i17];
                                if ((c9632d4 != null ? c9632d4.get() : null) == interfaceC3720z) {
                                    i12 = i17;
                                    break;
                                }
                                i17--;
                            }
                        }
                    }
                }
                if (i12 >= 0) {
                    return;
                }
            }
            int i19 = -(i12 + 1);
            C9632d2[] c9632d2Arr = (C9632d2[]) c0222h.f678d;
            int length = c9632d2Arr.length;
            if (i11 == length) {
                int i21 = length * 2;
                C9632d2[] c9632d2Arr2 = new C9632d2[i21];
                int[] iArr = new int[i21];
                int i22 = i19 + 1;
                AbstractC7329l.m15691h(i22, i19, i11, c9632d2Arr, c9632d2Arr2);
                AbstractC7329l.m15695l(0, i19, 6, (C9632d2[]) c0222h.f678d, c9632d2Arr2);
                AbstractC7329l.m15692i(i22, i19, (int[]) c0222h.f677c, iArr, i11);
                AbstractC7329l.m15696m(0, i19, (int[]) c0222h.f677c, iArr, 6);
                c0222h.f678d = c9632d2Arr2;
                c0222h.f677c = iArr;
            } else {
                int i23 = i19 + 1;
                AbstractC7329l.m15691h(i23, i19, i11, c9632d2Arr, c9632d2Arr);
                int[] iArr2 = (int[]) c0222h.f677c;
                AbstractC7329l.m15692i(i23, i19, iArr2, iArr2, i11);
            }
            ((C9632d2[]) c0222h.f678d)[i19] = new C9632d2(interfaceC3720z);
            ((int[]) c0222h.f677c)[i19] = iIdentityHashCode;
            c0222h.f676b++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m10977r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC3692b0 m10978s(AbstractC3692b0 abstractC3692b0, int i11, C3707m c3707m) {
        AbstractC3692b0 abstractC3692b1 = null;
        while (abstractC3692b0 != null) {
            int i12 = abstractC3692b0.f19796a;
            if (i12 != 0 && i12 <= i11 && !c3707m.m10957h(i12) && (abstractC3692b1 == null || abstractC3692b1.f19796a < abstractC3692b0.f19796a)) {
                abstractC3692b1 = abstractC3692b0;
            }
            abstractC3692b0 = abstractC3692b0.f19797b;
        }
        if (abstractC3692b1 != null) {
            return abstractC3692b1;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC3692b0 m10979t(AbstractC3692b0 abstractC3692b0, InterfaceC3720z interfaceC3720z) {
        AbstractC3692b0 abstractC3692b0M10978s;
        AbstractC3702h abstractC3702hM10970k = m10970k();
        Function1 function1Mo10929f = abstractC3702hM10970k.mo10929f();
        if (function1Mo10929f != null) {
            function1Mo10929f.invoke(interfaceC3720z);
        }
        AbstractC3692b0 abstractC3692b0M10978s2 = m10978s(abstractC3692b0, abstractC3702hM10970k.mo10943d(), abstractC3702hM10970k.mo10944e());
        if (abstractC3692b0M10978s2 != null) {
            return abstractC3692b0M10978s2;
        }
        synchronized (f19855b) {
            AbstractC3702h abstractC3702hM10970k2 = m10970k();
            AbstractC3692b0 abstractC3692b0Mo10984e = interfaceC3720z.mo10984e();
            AbstractC6405j.m14276d(abstractC3692b0Mo10984e, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            abstractC3692b0M10978s = m10978s(abstractC3692b0Mo10984e, abstractC3702hM10970k2.mo10943d(), abstractC3702hM10970k2.mo10944e());
            if (abstractC3692b0M10978s == null) {
                m10977r();
                throw null;
            }
        }
        return abstractC3692b0M10978s;
    }

    /* JADX INFO: renamed from: u */
    public static final void m10980u(int i11) {
        int i12;
        C3705k c3705k = f19858e;
        int i13 = ((int[]) c3705k.f19839e)[i11];
        c3705k.m10954i(i13, c3705k.f19835a - 1);
        c3705k.f19835a--;
        int[] iArr = (int[]) c3705k.f19837c;
        int i14 = iArr[i13];
        int i15 = i13;
        while (i15 > 0) {
            int i16 = ((i15 + 1) >> 1) - 1;
            if (iArr[i16] <= i14) {
                break;
            }
            c3705k.m10954i(i16, i15);
            i15 = i16;
        }
        int[] iArr2 = (int[]) c3705k.f19837c;
        int i17 = c3705k.f19835a >> 1;
        while (i13 < i17) {
            int i18 = (i13 + 1) << 1;
            int i19 = i18 - 1;
            if (i18 < c3705k.f19835a && (i12 = iArr2[i18]) < iArr2[i19]) {
                if (i12 >= iArr2[i13]) {
                    break;
                }
                c3705k.m10954i(i18, i13);
                i13 = i18;
            } else {
                if (iArr2[i19] >= iArr2[i13]) {
                    break;
                }
                c3705k.m10954i(i19, i13);
                i13 = i19;
            }
        }
        ((int[]) c3705k.f19839e)[i11] = c3705k.f19836b;
        c3705k.f19836b = i11;
    }

    /* JADX INFO: renamed from: v */
    public static final Object m10981v(AbstractC3702h abstractC3702h, Function1 function1) {
        Object objInvoke = function1.invoke(f19856c.m10956f(abstractC3702h.mo10943d()));
        synchronized (f19855b) {
            int i11 = f19857d;
            f19857d = i11 + 1;
            C3707m c3707mM10956f = f19856c.m10956f(abstractC3702h.mo10943d());
            f19856c = c3707mM10956f;
            f19862i.set(new C3693c(i11, c3707mM10956f));
            abstractC3702h.mo10921c();
            f19856c = f19856c.m10959k(i11);
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: w */
    public static final AbstractC3692b0 m10982w(AbstractC3692b0 abstractC3692b0, InterfaceC3720z interfaceC3720z, AbstractC3702h abstractC3702h) {
        AbstractC3692b0 abstractC3692b0M10978s;
        if (abstractC3702h.mo10930g()) {
            abstractC3702h.mo10933n(interfaceC3720z);
        }
        int iMo10943d = abstractC3702h.mo10943d();
        AbstractC3692b0 abstractC3692b0M10978s2 = m10978s(abstractC3692b0, iMo10943d, abstractC3702h.mo10944e());
        if (abstractC3692b0M10978s2 == null) {
            m10977r();
            throw null;
        }
        if (abstractC3692b0M10978s2.f19796a == abstractC3702h.mo10943d()) {
            return abstractC3692b0M10978s2;
        }
        synchronized (f19855b) {
            abstractC3692b0M10978s = m10978s(interfaceC3720z.mo10984e(), iMo10943d, abstractC3702h.mo10944e());
            if (abstractC3692b0M10978s == null) {
                m10977r();
                throw null;
            }
            if (abstractC3692b0M10978s.f19796a != iMo10943d) {
                AbstractC3692b0 abstractC3692b0M10972m = m10972m(abstractC3692b0M10978s, interfaceC3720z);
                abstractC3692b0M10972m.mo10918a(abstractC3692b0M10978s);
                abstractC3692b0M10972m.f19796a = abstractC3702h.mo10943d();
                abstractC3692b0M10978s = abstractC3692b0M10972m;
            }
        }
        if (abstractC3692b0M10978s2.f19796a != 1) {
            abstractC3702h.mo10933n(interfaceC3720z);
        }
        return abstractC3692b0M10978s;
    }
}
