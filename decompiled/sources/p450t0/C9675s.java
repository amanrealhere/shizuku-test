package p450t0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0076d;
import p008a7.C0138j0;
import p024b1.C0972b;
import p080d1.AbstractC3690a0;
import p080d1.InterfaceC3720z;
import p20.C8114d;
import p465u0.C9963a;
import p492v0.C10631f;
import p534wx.C11560h;
import p534wx.C11563k;
import p600z.C12928a0;
import p600z.C12949p;
import p600z.C12954u;
import p600z.C12957x;
import p600z.C12958y;

/* JADX INFO: renamed from: t0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C9675s implements InterfaceC9666p {

    /* JADX INFO: renamed from: H */
    public final C12958y f39978H;

    /* JADX INFO: renamed from: L */
    public final C12958y f39979L;

    /* JADX INFO: renamed from: M */
    public final C8114d f39980M;

    /* JADX INFO: renamed from: Q */
    public final C9963a f39981Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f39982V1;

    /* JADX INFO: renamed from: X */
    public final C9963a f39983X;

    /* JADX INFO: renamed from: Y */
    public final C8114d f39984Y;

    /* JADX INFO: renamed from: Z */
    public C8114d f39985Z;

    /* JADX INFO: renamed from: a */
    public final AbstractC9669q f39986a;

    /* JADX INFO: renamed from: b */
    public final C0076d f39987b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f39988c = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public final Object f39989d = new Object();

    /* JADX INFO: renamed from: e */
    public final C12928a0 f39990e;

    /* JADX INFO: renamed from: f */
    public final C9668p1 f39991f;

    /* JADX INFO: renamed from: h2 */
    public final C9664o0 f39992h2;

    /* JADX INFO: renamed from: i2 */
    public final C9663o f39993i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f39994j2;

    /* JADX INFO: renamed from: s */
    public final C8114d f39995s;

    public C9675s(AbstractC9669q abstractC9669q, C0076d c0076d) {
        this.f39986a = abstractC9669q;
        this.f39987b = c0076d;
        C12928a0 c12928a0 = new C12928a0(new C12958y());
        this.f39990e = c12928a0;
        C9668p1 c9668p1 = new C9668p1();
        if (abstractC9669q.mo18805c()) {
            c9668p1.f39942M = new C12949p();
        }
        if (abstractC9669q.mo18807e()) {
            c9668p1.m18899f();
        }
        this.f39991f = c9668p1;
        this.f39995s = new C8114d(15);
        this.f39978H = new C12958y();
        this.f39979L = new C12958y();
        this.f39980M = new C8114d(15);
        C9963a c9963a = new C9963a();
        this.f39981Q = c9963a;
        C9963a c9963a2 = new C9963a();
        this.f39983X = c9963a2;
        this.f39984Y = new C8114d(15);
        this.f39985Z = new C8114d(15);
        this.f39992h2 = new C9664o0(6);
        C9663o c9663o = new C9663o(c0076d, abstractC9669q, c9668p1, c12928a0, c9963a, c9963a2, this);
        abstractC9669q.mo18823k(c9663o);
        this.f39993i2 = c9663o;
        C0972b c0972b = AbstractC9645i.f39807a;
    }

    /* JADX INFO: renamed from: a */
    public final void m18940a() {
        this.f39988c.set(null);
        this.f39981Q.f40818a.m19258b();
        this.f39983X.f40818a.m19258b();
        C12928a0 c12928a0 = this.f39990e;
        if (c12928a0.f47838a.m22501g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (c12928a0.f47838a.m22501g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c12928a0.iterator();
            while (true) {
                C11560h c11560h = (C11560h) it;
                if (!c11560h.hasNext()) {
                    Trace.endSection();
                    return;
                } else {
                    InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) c11560h.next();
                    c11560h.remove();
                    interfaceC9656l1.mo3034b();
                }
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18941b(Object obj, boolean z9) {
        Object objM22490e = ((C12957x) this.f39995s.f34309b).m22490e(obj);
        if (objM22490e == null) {
            return;
        }
        boolean z11 = objM22490e instanceof C12958y;
        C12958y c12958y = this.f39978H;
        C12958y c12958y2 = this.f39979L;
        C8114d c8114d = this.f39984Y;
        if (!z11) {
            C9641g1 c9641g1 = (C9641g1) objM22490e;
            if (c8114d.m17202s(obj, c9641g1) || c9641g1.m18791c(obj) == EnumC9649j0.IGNORED) {
                return;
            }
            if (c9641g1.f39802g == null || z9) {
                c12958y.m22495a(c9641g1);
                return;
            } else {
                c12958y2.m22495a(c9641g1);
                return;
            }
        }
        C12958y c12958y3 = (C12958y) objM22490e;
        Object[] objArr = c12958y3.f47928b;
        long[] jArr = c12958y3.f47927a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C9641g1 c9641g2 = (C9641g1) objArr[(i11 << 3) + i13];
                        if (!c8114d.m17202s(obj, c9641g2) && c9641g2.m18791c(obj) != EnumC9649j0.IGNORED) {
                            if (c9641g2.f39802g == null || z9) {
                                c12958y.m22495a(c9641g2);
                            } else {
                                c12958y2.m22495a(c9641g2);
                            }
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0243 A[LOOP:6: B:94:0x01ef->B:111:0x0243, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0250 A[EDGE_INSN: B:204:0x0250->B:113:0x0250 BREAK  A[LOOP:6: B:94:0x01ef->B:111:0x0243], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0126 A[EDGE_INSN: B:224:0x0126->B:219:0x0126 BREAK  A[LOOP:13: B:63:0x0159->B:74:0x018d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[LOOP:13: B:63:0x0159->B:74:0x018d, LOOP_END] */
    /* JADX INFO: renamed from: c */
    public final void m18942c(Set set, boolean z9) {
        long j11;
        long j12;
        long j13;
        char c11;
        long[] jArr;
        long[] jArr2;
        long j14;
        boolean zM22497c;
        long[] jArr3;
        long j15;
        long[] jArr4;
        long[] jArr5;
        int i11;
        long j16;
        boolean zM22501g;
        int i12;
        long j17;
        long[] jArr6;
        long[] jArr7;
        char c12;
        long j18;
        int i13;
        int i14;
        boolean z11 = set instanceof C10631f;
        C8114d c8114d = this.f39980M;
        Object obj = null;
        int i15 = 8;
        if (z11) {
            C12958y c12958y = ((C10631f) set).f42468a;
            Object[] objArr = c12958y.f47928b;
            long[] jArr8 = c12958y.f47927a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i16 = 0;
                j11 = 128;
                j12 = 255;
                while (true) {
                    long j19 = jArr8[i16];
                    char c13 = 7;
                    j13 = -9187201950435737472L;
                    if ((((~j19) << 7) & j19 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j19 & 255) < 128) {
                                Object obj2 = objArr[(i16 << 3) + i18];
                                c12 = c13;
                                if (obj2 instanceof C9641g1) {
                                    ((C9641g1) obj2).m18791c(obj);
                                } else {
                                    m18941b(obj2, z9);
                                    Object objM22490e = ((C12957x) c8114d.f34309b).m22490e(obj2);
                                    if (objM22490e != null) {
                                        if (objM22490e instanceof C12958y) {
                                            C12958y c12958y2 = (C12958y) objM22490e;
                                            Object[] objArr2 = c12958y2.f47928b;
                                            long[] jArr9 = c12958y2.f47927a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                int i19 = i15;
                                                i13 = length;
                                                int i21 = 0;
                                                while (true) {
                                                    long j21 = jArr9[i21];
                                                    j18 = j19;
                                                    long[] jArr10 = jArr9;
                                                    if ((((~j21) << c12) & j21 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                                        int i23 = 0;
                                                        while (i23 < i22) {
                                                            if ((j21 & 255) < 128) {
                                                                m18941b((C9618a0) objArr2[(i21 << 3) + i23], z9);
                                                            }
                                                            j21 >>= i19;
                                                            i23++;
                                                            jArr8 = jArr8;
                                                        }
                                                        jArr7 = jArr8;
                                                        if (i22 != i19) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr7 = jArr8;
                                                    }
                                                    if (i21 == length2) {
                                                        break;
                                                    }
                                                    i21++;
                                                    jArr9 = jArr10;
                                                    j19 = j18;
                                                    jArr8 = jArr7;
                                                    i19 = 8;
                                                }
                                            }
                                        } else {
                                            jArr7 = jArr8;
                                            j18 = j19;
                                            i13 = length;
                                            m18941b((C9618a0) objM22490e, z9);
                                        }
                                    }
                                    i14 = 8;
                                }
                                jArr7 = jArr8;
                                j18 = j19;
                                i13 = length;
                                i14 = 8;
                            } else {
                                jArr7 = jArr8;
                                c12 = c13;
                                j18 = j19;
                                i13 = length;
                                i14 = i15;
                            }
                            j19 = j18 >> i14;
                            i18++;
                            length = i13;
                            i15 = i14;
                            c13 = c12;
                            jArr8 = jArr7;
                            obj = null;
                        }
                        jArr6 = jArr8;
                        c11 = c13;
                        int i24 = length;
                        if (i17 != i15) {
                            break;
                        } else {
                            length = i24;
                        }
                    } else {
                        jArr6 = jArr8;
                        c11 = 7;
                    }
                    if (i16 == length) {
                        break;
                    }
                    i16++;
                    jArr8 = jArr6;
                    obj = null;
                    i15 = 8;
                }
            } else {
                j11 = 128;
                j12 = 255;
                j13 = -9187201950435737472L;
                c11 = 7;
            }
        } else {
            j11 = 128;
            j12 = 255;
            j13 = -9187201950435737472L;
            c11 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C9641g1) {
                    ((C9641g1) obj3).m18791c(null);
                } else {
                    m18941b(obj3, z9);
                    Object objM22490e2 = ((C12957x) c8114d.f34309b).m22490e(obj3);
                    if (objM22490e2 != null) {
                        if (objM22490e2 instanceof C12958y) {
                            C12958y c12958y3 = (C12958y) objM22490e2;
                            Object[] objArr3 = c12958y3.f47928b;
                            long[] jArr11 = c12958y3.f47927a;
                            int length3 = jArr11.length - 2;
                            if (length3 >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j22 = jArr11[i25];
                                    if ((((~j22) << 7) & j22 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i25 != length3) {
                                            break;
                                            break;
                                        }
                                        i25++;
                                    } else {
                                        int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                        for (int i27 = 0; i27 < i26; i27++) {
                                            if ((j22 & 255) < 128) {
                                                m18941b((C9618a0) objArr3[(i25 << 3) + i27], z9);
                                            }
                                            j22 >>= 8;
                                        }
                                        if (i26 != 8) {
                                            break;
                                        } else if (i25 != length3) {
                                            break;
                                        } else {
                                            i25++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m18941b((C9618a0) objM22490e2, z9);
                        }
                    }
                }
            }
        }
        C8114d c8114d2 = this.f39995s;
        C12958y c12958y4 = this.f39978H;
        if (z9) {
            C12958y c12958y5 = this.f39979L;
            if (c12958y5.m22502h()) {
                C12957x c12957x = (C12957x) c8114d2.f34309b;
                long[] jArr12 = c12957x.f47921a;
                int length4 = jArr12.length - 2;
                if (length4 >= 0) {
                    int i28 = 0;
                    while (true) {
                        long j23 = jArr12[i28];
                        if ((((~j23) << c11) & j23 & j13) != j13) {
                            int i29 = 8 - ((~(i28 - length4)) >>> 31);
                            int i31 = 0;
                            while (i31 < i29) {
                                if ((j23 & j12) < j11) {
                                    int i32 = (i28 << 3) + i31;
                                    Object obj4 = c12957x.f47922b[i32];
                                    Object obj5 = c12957x.f47923c[i32];
                                    if (obj5 instanceof C12958y) {
                                        C12958y c12958y6 = (C12958y) obj5;
                                        Object[] objArr4 = c12958y6.f47928b;
                                        long[] jArr13 = c12958y6.f47927a;
                                        int length5 = jArr13.length - 2;
                                        if (length5 >= 0) {
                                            j16 = j23;
                                            int i33 = 0;
                                            while (true) {
                                                long j24 = jArr13[i33];
                                                jArr5 = jArr12;
                                                i11 = length4;
                                                if ((((~j24) << c11) & j24 & j13) != j13) {
                                                    int i34 = 8 - ((~(i33 - length5)) >>> 31);
                                                    for (int i35 = 0; i35 < i34; i35 = i12 + 1) {
                                                        if ((j24 & j12) < j11) {
                                                            i12 = i35;
                                                            int i36 = (i33 << 3) + i12;
                                                            j17 = j24;
                                                            C9641g1 c9641g1 = (C9641g1) objArr4[i36];
                                                            if (c12958y5.m22497c(c9641g1) || c12958y4.m22497c(c9641g1)) {
                                                                c12958y6.m22505k(i36);
                                                            }
                                                        } else {
                                                            i12 = i35;
                                                            j17 = j24;
                                                        }
                                                        j24 = j17 >> 8;
                                                    }
                                                    if (i34 != 8) {
                                                        break;
                                                    }
                                                    if (i33 != length5) {
                                                        break;
                                                    }
                                                    i33++;
                                                    length4 = i11;
                                                    jArr12 = jArr5;
                                                } else if (i33 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i33++;
                                                    length4 = i11;
                                                    jArr12 = jArr5;
                                                }
                                            }
                                        } else {
                                            jArr5 = jArr12;
                                            i11 = length4;
                                            j16 = j23;
                                        }
                                        zM22501g = c12958y6.m22501g();
                                    } else {
                                        jArr5 = jArr12;
                                        i11 = length4;
                                        j16 = j23;
                                        AbstractC6405j.m14276d(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C9641g1 c9641g2 = (C9641g1) obj5;
                                        zM22501g = c12958y5.m22497c(c9641g2) || c12958y4.m22497c(c9641g2);
                                    }
                                    if (zM22501g) {
                                        c12957x.m22493h(i32);
                                    }
                                } else {
                                    jArr5 = jArr12;
                                    i11 = length4;
                                    j16 = j23;
                                }
                                j23 = j16 >> 8;
                                i31++;
                                length4 = i11;
                                jArr12 = jArr5;
                            }
                            jArr4 = jArr12;
                            int i37 = length4;
                            if (i29 != 8) {
                                break;
                            } else {
                                length4 = i37;
                            }
                        } else {
                            jArr4 = jArr12;
                        }
                        if (i28 == length4) {
                            break;
                        }
                        i28++;
                        jArr12 = jArr4;
                    }
                }
                c12958y5.m22496b();
                m18947h();
                return;
            }
        }
        if (c12958y4.m22502h()) {
            C12957x c12957x2 = (C12957x) c8114d2.f34309b;
            long[] jArr14 = c12957x2.f47921a;
            int length6 = jArr14.length - 2;
            if (length6 >= 0) {
                int i38 = 0;
                while (true) {
                    long j25 = jArr14[i38];
                    if ((((~j25) << c11) & j25 & j13) != j13) {
                        int i39 = 8 - ((~(i38 - length6)) >>> 31);
                        int i41 = 0;
                        while (i41 < i39) {
                            if ((j25 & j12) < j11) {
                                int i42 = (i38 << 3) + i41;
                                Object obj6 = c12957x2.f47922b[i42];
                                Object obj7 = c12957x2.f47923c[i42];
                                if (obj7 instanceof C12958y) {
                                    C12958y c12958y7 = (C12958y) obj7;
                                    Object[] objArr5 = c12958y7.f47928b;
                                    long[] jArr15 = c12958y7.f47927a;
                                    int length7 = jArr15.length - 2;
                                    if (length7 >= 0) {
                                        j14 = j25;
                                        int i43 = 0;
                                        while (true) {
                                            long j26 = jArr15[i43];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr16 = jArr15;
                                            if ((((~j26) << c11) & j26 & j13) != j13) {
                                                int i44 = 8 - ((~(i43 - length7)) >>> 31);
                                                int i45 = 0;
                                                while (i45 < i44) {
                                                    if ((j26 & j12) < j11) {
                                                        jArr3 = jArr14;
                                                        int i46 = (i43 << 3) + i45;
                                                        j15 = j26;
                                                        if (c12958y4.m22497c((C9641g1) objArr6[i46])) {
                                                            c12958y7.m22505k(i46);
                                                        }
                                                    } else {
                                                        jArr3 = jArr14;
                                                        j15 = j26;
                                                    }
                                                    i45++;
                                                    jArr14 = jArr3;
                                                    j26 = j15 >> 8;
                                                }
                                                jArr2 = jArr14;
                                                if (i44 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr14;
                                            }
                                            if (i43 == length7) {
                                                break;
                                            }
                                            i43++;
                                            objArr5 = objArr6;
                                            jArr15 = jArr16;
                                            jArr14 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr14;
                                        j14 = j25;
                                    }
                                    zM22497c = c12958y7.m22501g();
                                } else {
                                    jArr2 = jArr14;
                                    j14 = j25;
                                    AbstractC6405j.m14276d(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zM22497c = c12958y4.m22497c((C9641g1) obj7);
                                }
                                if (zM22497c) {
                                    c12957x2.m22493h(i42);
                                }
                            } else {
                                jArr2 = jArr14;
                                j14 = j25;
                            }
                            i41++;
                            j25 = j14 >> 8;
                            jArr14 = jArr2;
                        }
                        jArr = jArr14;
                        if (i39 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr14;
                    }
                    if (i38 == length6) {
                        break;
                    }
                    i38++;
                    jArr14 = jArr;
                }
            }
            m18947h();
            c12958y4.m22496b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18943d() {
        synchronized (this.f39989d) {
            try {
                m18944e(this.f39981Q);
                m18953n();
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f39990e.f47838a.m22501g()) {
                            C12928a0 c12928a0 = this.f39990e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c12928a0.f47838a.m22501g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    C11560h c11560h = new C11560h(c12928a0);
                                    while (((C11563k) c11560h.f44672c).hasNext()) {
                                        InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) ((C11563k) c11560h.f44672c).next();
                                        c11560h.remove();
                                        interfaceC9656l1.mo3034b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e2) {
                        m18940a();
                        throw e2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18944e(C9963a c9963a) throws Throwable {
        C0138j0 c0138j0;
        long[] jArr;
        int i11;
        C0138j0 c0138j1;
        long[] jArr2;
        long j11;
        char c11;
        long j12;
        int i12;
        boolean zM22501g;
        int i13;
        C0076d c0076d = this.f39987b;
        C9963a c9963a2 = this.f39983X;
        C0138j0 c0138j2 = new C0138j0(this.f39990e);
        try {
            if (c9963a.f40818a.m19260d()) {
                if (c9963a2.f40818a.m19260d()) {
                    c0138j2.m363e();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    C9674r1 c9674r1M18901j = this.f39991f.m18901j();
                    int i14 = 0;
                    try {
                        c9963a.f40818a.m19259c(c0076d, c9674r1M18901j, c0138j2);
                        c9674r1M18901j.m18919e(true);
                        c0076d.m228w();
                        Trace.endSection();
                        c0138j2.m364f();
                        ArrayList arrayList = (ArrayList) c0138j2.f387d;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i15 = 0; i15 < size; i15++) {
                                    ((Function0) arrayList.get(i15)).invoke();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        if (this.f39982V1) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f39982V1 = false;
                                C12957x c12957x = (C12957x) this.f39995s.f34309b;
                                long[] jArr3 = c12957x.f47921a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i16 = 0;
                                    while (true) {
                                        long j13 = jArr3[i16];
                                        char c12 = 7;
                                        long j14 = -9187201950435737472L;
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i17 = 8;
                                            int i18 = 8 - ((~(i16 - length)) >>> 31);
                                            int i19 = i14;
                                            while (i19 < i18) {
                                                if ((j13 & 255) < 128) {
                                                    c11 = c12;
                                                    int i21 = (i16 << 3) + i19;
                                                    j12 = j14;
                                                    Object obj = c12957x.f47922b[i21];
                                                    Object obj2 = c12957x.f47923c[i21];
                                                    if (obj2 instanceof C12958y) {
                                                        C12958y c12958y = (C12958y) obj2;
                                                        Object[] objArr = c12958y.f47928b;
                                                        long[] jArr4 = c12958y.f47927a;
                                                        int i22 = i17;
                                                        int length2 = jArr4.length - 2;
                                                        if (length2 >= 0) {
                                                            c0138j1 = c0138j2;
                                                            jArr2 = jArr3;
                                                            int i23 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j15 = jArr4[i23];
                                                                    j11 = j13;
                                                                    if ((((~j15) << c11) & j15 & j12) != j12) {
                                                                        int i24 = 8 - ((~(i23 - length2)) >>> 31);
                                                                        int i25 = 0;
                                                                        while (i25 < i24) {
                                                                            if ((j15 & 255) < 128) {
                                                                                i13 = i19;
                                                                                int i26 = (i23 << 3) + i25;
                                                                                if (!((C9641g1) objArr[i26]).m18790b()) {
                                                                                    c12958y.m22505k(i26);
                                                                                }
                                                                            } else {
                                                                                i13 = i19;
                                                                            }
                                                                            j15 >>= i22;
                                                                            i25++;
                                                                            i19 = i13;
                                                                        }
                                                                        i11 = i19;
                                                                        if (i24 != i22) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        i11 = i19;
                                                                    }
                                                                    if (i23 == length2) {
                                                                        break;
                                                                    }
                                                                    i23++;
                                                                    j13 = j11;
                                                                    i19 = i11;
                                                                    i22 = 8;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i11 = i19;
                                                            c0138j1 = c0138j2;
                                                            jArr2 = jArr3;
                                                            j11 = j13;
                                                        }
                                                        zM22501g = c12958y.m22501g();
                                                    } else {
                                                        i11 = i19;
                                                        c0138j1 = c0138j2;
                                                        jArr2 = jArr3;
                                                        j11 = j13;
                                                        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zM22501g = !((C9641g1) obj2).m18790b();
                                                    }
                                                    if (zM22501g) {
                                                        c12957x.m22493h(i21);
                                                    }
                                                    i12 = 8;
                                                } else {
                                                    i11 = i19;
                                                    c0138j1 = c0138j2;
                                                    jArr2 = jArr3;
                                                    j11 = j13;
                                                    c11 = c12;
                                                    j12 = j14;
                                                    i12 = i17;
                                                }
                                                j13 = j11 >> i12;
                                                i17 = i12;
                                                c12 = c11;
                                                j14 = j12;
                                                c0138j2 = c0138j1;
                                                jArr3 = jArr2;
                                                i19 = i11 + 1;
                                            }
                                            c0138j0 = c0138j2;
                                            jArr = jArr3;
                                            if (i18 != i17) {
                                                break;
                                            }
                                        } else {
                                            c0138j0 = c0138j2;
                                            jArr = jArr3;
                                        }
                                        if (i16 == length) {
                                            break;
                                        }
                                        i16++;
                                        c0138j2 = c0138j0;
                                        jArr3 = jArr;
                                        i14 = 0;
                                    }
                                } else {
                                    c0138j0 = c0138j2;
                                }
                                m18947h();
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            c0138j0 = c0138j2;
                        }
                        if (c9963a2.f40818a.m19260d()) {
                            c0138j0.m363e();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        try {
                            c9674r1M18901j.m18919e(false);
                            throw th5;
                        } catch (Throwable th6) {
                            th = th6;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
        }
        if (c9963a2.f40818a.m19260d()) {
            c0138j2.m363e();
        }
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public final void m18945f() {
        synchronized (this.f39989d) {
            try {
                if (this.f39983X.f40818a.m19261e()) {
                    m18944e(this.f39983X);
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f39990e.f47838a.m22501g()) {
                            C12928a0 c12928a0 = this.f39990e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c12928a0.f47838a.m22501g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    C11560h c11560h = new C11560h(c12928a0);
                                    while (c11560h.hasNext()) {
                                        InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) c11560h.next();
                                        c11560h.remove();
                                        interfaceC9656l1.mo3034b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e2) {
                        m18940a();
                        throw e2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m18946g() {
        synchronized (this.f39989d) {
            try {
                this.f39993i2.f39914u = null;
                if (!this.f39990e.f47838a.m22501g()) {
                    C12928a0 c12928a0 = this.f39990e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c12928a0.f47838a.m22501g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            C11560h c11560h = new C11560h(c12928a0);
                            while (c11560h.hasNext()) {
                                InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) c11560h.next();
                                c11560h.remove();
                                interfaceC9656l1.mo3034b();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    try {
                        if (!this.f39990e.f47838a.m22501g()) {
                            C12928a0 c12928a1 = this.f39990e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c12928a1.f47838a.m22501g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    C11560h c11560h2 = new C11560h(c12928a1);
                                    while (c11560h2.hasNext()) {
                                        InterfaceC9656l1 interfaceC9656l2 = (InterfaceC9656l1) c11560h2.next();
                                        c11560h2.remove();
                                        interfaceC9656l2.mo3034b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                        }
                        throw th3;
                    } catch (Exception e2) {
                        m18940a();
                        throw e2;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[LOOP:2: B:16:0x005e->B:30:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b8 A[EDGE_INSN: B:83:0x00b8->B:32:0x00b8 BREAK  A[LOOP:2: B:16:0x005e->B:30:0x00a9], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m18947h() {
        char c11;
        long j11;
        long j12;
        long j13;
        long[] jArr;
        long[] jArr2;
        int i11;
        long j14;
        char c12;
        long j15;
        long j16;
        int i12;
        boolean zM22501g;
        int i13;
        long j17;
        C12957x c12957x = (C12957x) this.f39980M.f34309b;
        long[] jArr3 = c12957x.f47921a;
        int length = jArr3.length - 2;
        char c13 = 7;
        long j18 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            long j19 = 128;
            while (true) {
                long j21 = jArr3[i15];
                j12 = 255;
                if ((((~j21) << c13) & j21 & j18) != j18) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j21 & 255) < j19) {
                            c12 = c13;
                            int i18 = (i15 << 3) + i17;
                            j15 = j18;
                            Object obj = c12957x.f47922b[i18];
                            Object obj2 = c12957x.f47923c[i18];
                            boolean z9 = obj2 instanceof C12958y;
                            C8114d c8114d = this.f39995s;
                            if (z9) {
                                C12958y c12958y = (C12958y) obj2;
                                Object[] objArr = c12958y.f47928b;
                                long[] jArr4 = c12958y.f47927a;
                                j16 = j19;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j14 = j21;
                                    int i19 = i14;
                                    int i21 = 0;
                                    while (true) {
                                        long j22 = jArr4[i21];
                                        jArr2 = jArr3;
                                        i11 = length;
                                        if ((((~j22) << c12) & j22 & j15) == j15) {
                                            if (i21 != length2) {
                                                break;
                                                break;
                                            }
                                            i21++;
                                            jArr3 = jArr2;
                                            length = i11;
                                            i19 = 8;
                                        } else {
                                            int i22 = 8 - ((~(i21 - length2)) >>> 31);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                if ((j22 & 255) < j16) {
                                                    i13 = i23;
                                                    int i24 = (i21 << 3) + i13;
                                                    j17 = j22;
                                                    if (!((C12957x) c8114d.f34309b).m22487b((C9618a0) objArr[i24])) {
                                                        c12958y.m22505k(i24);
                                                    }
                                                } else {
                                                    i13 = i23;
                                                    j17 = j22;
                                                }
                                                j22 = j17 >> i19;
                                                i23 = i13 + 1;
                                            }
                                            if (i22 != i19) {
                                                break;
                                            }
                                            if (i21 != length2) {
                                                break;
                                            }
                                            i21++;
                                            jArr3 = jArr2;
                                            length = i11;
                                            i19 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i11 = length;
                                    j14 = j21;
                                }
                                zM22501g = c12958y.m22501g();
                            } else {
                                jArr2 = jArr3;
                                i11 = length;
                                j14 = j21;
                                j16 = j19;
                                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zM22501g = !((C12957x) c8114d.f34309b).m22487b((C9618a0) obj2);
                            }
                            if (zM22501g) {
                                c12957x.m22493h(i18);
                            }
                            i12 = 8;
                        } else {
                            jArr2 = jArr3;
                            i11 = length;
                            j14 = j21;
                            c12 = c13;
                            j15 = j18;
                            j16 = j19;
                            i12 = i14;
                        }
                        j21 = j14 >> i12;
                        i17++;
                        i14 = i12;
                        c13 = c12;
                        j18 = j15;
                        j19 = j16;
                        jArr3 = jArr2;
                        length = i11;
                    }
                    jArr = jArr3;
                    int i25 = length;
                    c11 = c13;
                    j11 = j18;
                    j13 = j19;
                    if (i16 != i14) {
                        break;
                    } else {
                        length = i25;
                    }
                } else {
                    jArr = jArr3;
                    c11 = c13;
                    j11 = j18;
                    j13 = j19;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                c13 = c11;
                j18 = j11;
                j19 = j13;
                jArr3 = jArr;
                i14 = 8;
            }
        } else {
            c11 = 7;
            j11 = -9187201950435737472L;
            j12 = 255;
            j13 = 128;
        }
        C12958y c12958y2 = this.f39979L;
        if (!c12958y2.m22502h()) {
            return;
        }
        Object[] objArr2 = c12958y2.f47928b;
        long[] jArr5 = c12958y2.f47927a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i26 = 0;
        while (true) {
            long j23 = jArr5[i26];
            if ((((~j23) << c11) & j23 & j11) != j11) {
                int i27 = 8 - ((~(i26 - length3)) >>> 31);
                for (int i28 = 0; i28 < i27; i28++) {
                    if ((j23 & j12) < j13) {
                        int i29 = (i26 << 3) + i28;
                        if (!(((C9641g1) objArr2[i29]).f39802g != null)) {
                            c12958y2.m22505k(i29);
                        }
                    }
                    j23 >>= 8;
                }
                if (i27 != 8) {
                    return;
                }
            }
            if (i26 == length3) {
                return;
            } else {
                i26++;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m18948i(C0972b c0972b) throws Exception {
        try {
            synchronized (this.f39989d) {
                m18952m();
                C8114d c8114d = this.f39985Z;
                this.f39985Z = new C8114d(15);
                try {
                    this.f39992h2.getClass();
                    this.f39986a.getClass();
                    C9663o c9663o = this.f39993i2;
                    if (!c9663o.f39898e.f40818a.m19260d()) {
                        C9629d.m18778s("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c9663o.m18869n(c8114d, c0972b);
                } catch (Exception e2) {
                    this.f39985Z = c8114d;
                    throw e2;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f39990e.f47838a.m22501g()) {
                    C12928a0 c12928a0 = this.f39990e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c12928a0.f47838a.m22501g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            C11560h c11560h = new C11560h(c12928a0);
                            while (((C11563k) c11560h.f44672c).hasNext()) {
                                InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) ((C11563k) c11560h.f44672c).next();
                                c11560h.remove();
                                interfaceC9656l1.mo3034b();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e11) {
                m18940a();
                throw e11;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m18949j(C0972b c0972b) {
        if (this.f39994j2) {
            C9629d.m18757O("The composition is disposed");
            throw null;
        }
        this.f39986a.mo18804a(this, c0972b);
    }

    /* JADX INFO: renamed from: k */
    public final void m18950k() {
        synchronized (this.f39989d) {
            try {
                boolean z9 = this.f39991f.f39944b > 0;
                if (z9 || !this.f39990e.f47838a.m22501g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C0138j0 c0138j0 = new C0138j0(this.f39990e);
                        if (z9) {
                            C9674r1 c9674r1M18901j = this.f39991f.m18901j();
                            try {
                                C9629d.m18782w(c9674r1M18901j, c0138j0);
                                c9674r1M18901j.m18919e(true);
                                this.f39987b.m228w();
                                c0138j0.m364f();
                            } catch (Throwable th2) {
                                c9674r1M18901j.m18919e(false);
                                throw th2;
                            }
                        }
                        c0138j0.m363e();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                ((C12957x) this.f39995s.f34309b).m22486a();
                ((C12957x) this.f39980M.f34309b).m22486a();
                ((C12957x) this.f39985Z.f34309b).m22486a();
                this.f39981Q.f40818a.m19258b();
                this.f39983X.f40818a.m19258b();
                C9663o c9663o = this.f39993i2;
                c9663o.f39881D.f5413b.clear();
                c9663o.f39911r.clear();
                c9663o.f39898e.f40818a.m19258b();
                c9663o.f39914u = null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18951l() {
        synchronized (this.f39989d) {
            try {
                C9663o c9663o = this.f39993i2;
                if (c9663o.f39882E) {
                    C9629d.m18757O("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f39994j2) {
                    this.f39994j2 = true;
                    C0972b c0972b = AbstractC9645i.f39808b;
                    C9963a c9963a = c9663o.f39888K;
                    if (c9963a != null) {
                        m18944e(c9963a);
                    }
                    boolean z9 = this.f39991f.f39944b > 0;
                    if (z9 || !this.f39990e.f47838a.m22501g()) {
                        C0138j0 c0138j0 = new C0138j0(this.f39990e);
                        if (z9) {
                            C9674r1 c9674r1M18901j = this.f39991f.m18901j();
                            try {
                                C9629d.m18752J(c9674r1M18901j, c0138j0);
                                c9674r1M18901j.m18919e(true);
                                this.f39987b.m216j();
                                this.f39987b.m228w();
                                c0138j0.m364f();
                            } catch (Throwable th2) {
                                c9674r1M18901j.m18919e(false);
                                throw th2;
                            }
                        }
                        c0138j0.m363e();
                    }
                    C9663o c9663o2 = this.f39993i2;
                    c9663o2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c9663o2.f39895b.mo18825n(c9663o2);
                        c9663o2.f39881D.f5413b.clear();
                        c9663o2.f39911r.clear();
                        c9663o2.f39898e.f40818a.m19258b();
                        c9663o2.f39914u = null;
                        c9663o2.f39894a.m216j();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f39986a.mo18813o(this);
    }

    /* JADX INFO: renamed from: m */
    public final void m18952m() {
        Object obj = C9629d.f39770g;
        AtomicReference atomicReference = this.f39988c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C9629d.m18779t("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                m18942c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C9629d.m18779t("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                m18942c(set, true);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m18953n() {
        AtomicReference atomicReference = this.f39988c;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC6405j.m14274b(andSet, C9629d.f39770g)) {
            return;
        }
        if (andSet instanceof Set) {
            m18942c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m18942c(set, false);
            }
            return;
        }
        if (andSet == null) {
            C9629d.m18779t("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C9629d.m18779t("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final void m18954o(ArrayList arrayList) throws Exception {
        C12928a0 c12928a0 = this.f39990e;
        if (arrayList.size() > 0) {
            ((AbstractC9673r0) ((Pair) arrayList.get(0)).f28131a).getClass();
            throw null;
        }
        C9629d.m18753K(true);
        try {
            C9663o c9663o = this.f39993i2;
            c9663o.getClass();
            try {
                c9663o.m18880y(arrayList);
                c9663o.m18864i();
            } catch (Throwable th2) {
                c9663o.m18853a();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!c12928a0.f47838a.m22501g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c12928a0.f47838a.m22501g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            C11560h c11560h = new C11560h(c12928a0);
                            while (c11560h.hasNext()) {
                                InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) c11560h.next();
                                c11560h.remove();
                                interfaceC9656l1.mo3034b();
                            }
                            Trace.endSection();
                        } catch (Throwable th4) {
                            Trace.endSection();
                            throw th4;
                        }
                    }
                }
                throw th3;
            } catch (Exception e2) {
                m18940a();
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8 A[Catch: all -> 0x0069, LOOP:0: B:53:0x00b1->B:65:0x00e8, LOOP_END, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0078, B:43:0x0085, B:45:0x0089, B:46:0x0095, B:48:0x00a1, B:50:0x00a5, B:53:0x00b1, B:55:0x00c1, B:57:0x00cd, B:59:0x00d6, B:62:0x00e0, B:65:0x00e8, B:66:0x00eb, B:69:0x00f0), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[Catch: all -> 0x0069, EDGE_INSN: B:69:0x00f0->B:70:0x00f5 BREAK  A[LOOP:0: B:53:0x00b1->B:65:0x00e8], TRY_LEAVE, TryCatch #0 {, blocks: (B:28:0x0052, B:30:0x0059, B:35:0x0064, B:40:0x006c, B:42:0x0078, B:43:0x0085, B:45:0x0089, B:46:0x0095, B:48:0x00a1, B:50:0x00a5, B:53:0x00b1, B:55:0x00c1, B:57:0x00cd, B:59:0x00d6, B:62:0x00e0, B:65:0x00e8, B:66:0x00eb, B:69:0x00f0), top: B:82:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public final EnumC9649j0 m18955p(C9641g1 c9641g1, Object obj) {
        int iM18754L;
        int i11 = c9641g1.f39796a;
        if ((i11 & 2) != 0) {
            c9641g1.f39796a = i11 | 4;
        }
        C9625c c9625c = c9641g1.f39798c;
        if (c9625c == null || !c9625c.m18741a()) {
            return EnumC9649j0.IGNORED;
        }
        C9668p1 c9668p1 = this.f39991f;
        c9668p1.getClass();
        if (!(c9625c.m18741a() && (iM18754L = C9629d.m18754L(c9668p1.f39940H, c9625c.f39757a, c9668p1.f39944b)) >= 0 && AbstractC6405j.m14274b(c9668p1.f39940H.get(iM18754L), c9625c))) {
            synchronized (this.f39989d) {
            }
            return EnumC9649j0.IGNORED;
        }
        if (c9641g1.f39799d == null) {
            return EnumC9649j0.IGNORED;
        }
        synchronized (this.f39989d) {
            C9663o c9663o = this.f39993i2;
            if (c9663o.f39882E && c9663o.m18848V(c9641g1, obj)) {
                return EnumC9649j0.IMMINENT;
            }
            this.f39992h2.getClass();
            this.f39986a.getClass();
            if (obj == null) {
                ((C12957x) this.f39985Z.f34309b).m22494i(c9641g1, C9664o0.f39923e);
            } else if (obj instanceof C9618a0) {
                Object objM22490e = ((C12957x) this.f39985Z.f34309b).m22490e(c9641g1);
                if (objM22490e == null) {
                    this.f39985Z.m17198o(c9641g1, obj);
                    break;
                }
                if (objM22490e instanceof C12958y) {
                    C12958y c12958y = (C12958y) objM22490e;
                    Object[] objArr = c12958y.f47928b;
                    long[] jArr = c12958y.f47927a;
                    int length = jArr.length - 2;
                    if (length < 0) {
                        this.f39985Z.m17198o(c9641g1, obj);
                        break;
                    }
                    int i12 = 0;
                    loop0: while (true) {
                        long j11 = jArr[i12];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j11) < 128 && objArr[(i12 << 3) + i14] == C9664o0.f39923e) {
                                    break loop0;
                                }
                                j11 >>= 8;
                            }
                            if (i13 == 8) {
                                if (i12 == length) {
                                    i12++;
                                }
                            }
                            this.f39985Z.m17198o(c9641g1, obj);
                            break;
                        }
                        if (i12 == length) {
                            this.f39985Z.m17198o(c9641g1, obj);
                            break;
                        }
                        i12++;
                    }
                } else {
                    if (objM22490e != C9664o0.f39923e) {
                        this.f39985Z.m17198o(c9641g1, obj);
                        break;
                    }
                }
            } else {
                ((C12957x) this.f39985Z.f34309b).m22494i(c9641g1, C9664o0.f39923e);
            }
            this.f39986a.mo18810i(this);
            return this.f39993i2.f39882E ? EnumC9649j0.DEFERRED : EnumC9649j0.SCHEDULED;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m18956q() {
        C9675s c9675s;
        synchronized (this.f39989d) {
            try {
                for (Object obj : this.f39991f.f39945c) {
                    C9641g1 c9641g1 = obj instanceof C9641g1 ? (C9641g1) obj : null;
                    if (c9641g1 != null && (c9675s = c9641g1.f39797b) != null) {
                        c9675s.m18955p(c9641g1, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m18957r(Object obj) {
        Object objM22490e = ((C12957x) this.f39995s.f34309b).m22490e(obj);
        if (objM22490e == null) {
            return;
        }
        boolean z9 = objM22490e instanceof C12958y;
        C8114d c8114d = this.f39984Y;
        if (!z9) {
            C9641g1 c9641g1 = (C9641g1) objM22490e;
            if (c9641g1.m18791c(obj) == EnumC9649j0.IMMINENT) {
                c8114d.m17198o(obj, c9641g1);
                return;
            }
            return;
        }
        C12958y c12958y = (C12958y) objM22490e;
        Object[] objArr = c12958y.f47928b;
        long[] jArr = c12958y.f47927a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C9641g1 c9641g2 = (C9641g1) objArr[(i11 << 3) + i13];
                        if (c9641g2.m18791c(obj) == EnumC9649j0.IMMINENT) {
                            c8114d.m17198o(obj, c9641g2);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    public final boolean m18958s(Set set) {
        boolean z9 = set instanceof C10631f;
        C8114d c8114d = this.f39980M;
        C8114d c8114d2 = this.f39995s;
        if (z9) {
            C12958y c12958y = ((C10631f) set).f42468a;
            Object[] objArr = c12958y.f47928b;
            long[] jArr = c12958y.f47927a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                loop0: while (true) {
                    long j11 = jArr[i11];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j11) < 128) {
                                Object obj = objArr[(i11 << 3) + i13];
                                if (((C12957x) c8114d2.f34309b).m22487b(obj) || ((C12957x) c8114d.f34309b).m22487b(obj)) {
                                    break loop0;
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i12 == 8) {
                            if (i11 != length) {
                                i11++;
                            }
                        }
                    } else if (i11 != length) {
                        i11++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((C12957x) c8114d2.f34309b).m22487b(obj2) || ((C12957x) c8114d.f34309b).m22487b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m18959t() {
        boolean zM18829B;
        synchronized (this.f39989d) {
            try {
                m18952m();
                try {
                    C8114d c8114d = this.f39985Z;
                    this.f39985Z = new C8114d(15);
                    try {
                        this.f39992h2.getClass();
                        this.f39986a.getClass();
                        zM18829B = this.f39993i2.m18829B(c8114d);
                        if (!zM18829B) {
                            m18953n();
                        }
                    } catch (Exception e2) {
                        this.f39985Z = c8114d;
                        throw e2;
                    }
                } catch (Throwable th2) {
                    try {
                        if (!this.f39990e.f47838a.m22501g()) {
                            C12928a0 c12928a0 = this.f39990e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c12928a0.f47838a.m22501g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    C11560h c11560h = new C11560h(c12928a0);
                                    while (((C11563k) c11560h.f44672c).hasNext()) {
                                        InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) ((C11563k) c11560h.f44672c).next();
                                        c11560h.remove();
                                        interfaceC9656l1.mo3034b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e11) {
                        m18940a();
                        throw e11;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zM18829B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m18960u(C10631f c10631f) {
        Object obj;
        Object obj2;
        do {
            obj = this.f39988c.get();
            if (obj == null ? true : obj.equals(C9629d.f39770g)) {
                obj2 = c10631f;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, c10631f};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f39988c).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = c10631f;
                obj2 = objArrCopyOf;
            }
        } while (!this.f39988c.compareAndSet(obj, obj2));
        if (obj == null) {
            synchronized (this.f39989d) {
                m18953n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be A[LOOP:0: B:28:0x0070->B:43:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1 A[EDGE_INSN: B:50:0x00c1->B:44:0x00c1 BREAK  A[LOOP:0: B:28:0x0070->B:43:0x00be], SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    public final void m18961v(Object obj) {
        C9641g1 c9641g1M18877v;
        int i11;
        C9663o c9663o = this.f39993i2;
        if (c9663o.f39919z <= 0 && (c9641g1M18877v = c9663o.m18877v()) != null) {
            int i12 = c9641g1M18877v.f39796a | 1;
            c9641g1M18877v.f39796a = i12;
            if ((i12 & 32) == 0) {
                C12954u c12954u = c9641g1M18877v.f39801f;
                if (c12954u == null) {
                    c12954u = new C12954u();
                    c9641g1M18877v.f39801f = c12954u;
                }
                int i13 = c9641g1M18877v.f39800e;
                int iM22475b = c12954u.m22475b(obj);
                if (iM22475b < 0) {
                    iM22475b = ~iM22475b;
                    i11 = -1;
                } else {
                    i11 = c12954u.f47909c[iM22475b];
                }
                c12954u.f47908b[iM22475b] = obj;
                c12954u.f47909c[iM22475b] = i13;
                if (i11 == c9641g1M18877v.f39800e) {
                    return;
                }
            }
            if (obj instanceof AbstractC3690a0) {
                ((AbstractC3690a0) obj).m10917c(1);
            }
            this.f39995s.m17198o(obj, c9641g1M18877v);
            if (obj instanceof C9618a0) {
                C9618a0 c9618a0 = (C9618a0) obj;
                C9696z c9696zM18738g = c9618a0.m18738g();
                C8114d c8114d = this.f39980M;
                c8114d.m17203t(obj);
                C12954u c12954u2 = c9696zM18738g.f40022e;
                Object[] objArr = c12954u2.f47908b;
                long[] jArr = c12954u2.f47907a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j11 = jArr[i14];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i14 != length) {
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j11 & 255) < 128) {
                                    InterfaceC3720z interfaceC3720z = (InterfaceC3720z) objArr[(i14 << 3) + i17];
                                    if (interfaceC3720z instanceof AbstractC3690a0) {
                                        ((AbstractC3690a0) interfaceC3720z).m10917c(1);
                                    }
                                    c8114d.m17198o(interfaceC3720z, obj);
                                }
                                j11 >>= i15;
                                i17++;
                                i15 = i15;
                            }
                            if (i16 != i15) {
                                break;
                            } else if (i14 != length) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                    }
                }
                Object obj2 = c9696zM18738g.f40023f;
                C12957x c12957x = c9641g1M18877v.f39802g;
                if (c12957x == null) {
                    c12957x = new C12957x();
                    c9641g1M18877v.f39802g = c12957x;
                }
                c12957x.m22494i(c9618a0, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public final void m18962w(Object obj) {
        synchronized (this.f39989d) {
            try {
                m18957r(obj);
                Object objM22490e = ((C12957x) this.f39980M.f34309b).m22490e(obj);
                if (objM22490e != null) {
                    if (objM22490e instanceof C12958y) {
                        C12958y c12958y = (C12958y) objM22490e;
                        Object[] objArr = c12958y.f47928b;
                        long[] jArr = c12958y.f47927a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i11 = 0;
                            while (true) {
                                long j11 = jArr[i11];
                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i11 != length) {
                                        break;
                                        break;
                                    }
                                    i11++;
                                } else {
                                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                                    for (int i13 = 0; i13 < i12; i13++) {
                                        if ((255 & j11) < 128) {
                                            m18957r((C9618a0) objArr[(i11 << 3) + i13]);
                                        }
                                        j11 >>= 8;
                                    }
                                    if (i12 != 8) {
                                        break;
                                    } else if (i11 != length) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                        }
                    } else {
                        m18957r((C9618a0) objM22490e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
