package androidx.compose.foundation.lazy.layout;

import ac.C0222h;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7336s;
import p003a2.AbstractC0055s0;
import p042c2.AbstractC1414b1;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4519l;
import p180h0.C5213m;
import p180h0.C5217q;
import p206i0.C5556g;
import p206i0.C5570n;
import p206i0.C5572o;
import p206i0.C5574p;
import p206i0.InterfaceC5579t;
import p600z.AbstractC12934d0;
import p600z.AbstractC12936e0;
import p600z.C12957x;
import p600z.C12958y;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0291a {

    /* JADX INFO: renamed from: a */
    public final C12957x f1301a;

    /* JADX INFO: renamed from: b */
    public InterfaceC5579t f1302b;

    /* JADX INFO: renamed from: c */
    public final C12958y f1303c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f1304d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f1305e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f1306f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f1307g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f1308h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC4519l f1309i;

    public C0291a() {
        long[] jArr = AbstractC12934d0.f47848a;
        this.f1301a = new C12957x();
        int i11 = AbstractC12936e0.f47852a;
        this.f1303c = new C12958y();
        this.f1304d = new ArrayList();
        this.f1305e = new ArrayList();
        this.f1306f = new ArrayList();
        this.f1307g = new ArrayList();
        this.f1308h = new ArrayList();
        this.f1309i = new AbstractC1414b1(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* JADX INFO: renamed from: a */
            public final C0291a f1295a;

            {
                this.f1295a = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && AbstractC6405j.m14274b(this.f1295a, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f1295a);
            }

            @Override // p042c2.AbstractC1414b1
            /* JADX INFO: renamed from: f */
            public final AbstractC4518k mo733f() {
                C5570n c5570n = new C5570n();
                c5570n.f25496Z = this.f1295a;
                return c5570n;
            }

            @Override // p042c2.AbstractC1414b1
            /* JADX INFO: renamed from: g */
            public final void mo734g(AbstractC4518k abstractC4518k) {
                C5570n c5570n = (C5570n) abstractC4518k;
                C0291a c0291a = c5570n.f25496Z;
                C0291a c0291a2 = this.f1295a;
                if (AbstractC6405j.m14274b(c0291a, c0291a2) || !c5570n.f22174a.f22173Y) {
                    return;
                }
                c5570n.f25496Z.m768c();
                c5570n.f25496Z = c0291a2;
            }

            public final int hashCode() {
                return this.f1295a.hashCode();
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f1295a + ')';
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static int m765e(int[] iArr, C5217q c5217q) {
        c5217q.getClass();
        int i11 = iArr[0] + c5217q.f24372l;
        iArr[0] = i11;
        return Math.max(0, i11);
    }

    /* JADX INFO: renamed from: a */
    public final long m766a() {
        ArrayList arrayList = this.f1308h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        AbstractC2834b.m8509z(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x00a3 A[EDGE_INSN: B:121:0x00a3->B:35:0x00a3 BREAK  A[LOOP:2: B:21:0x0066->B:33:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[LOOP:2: B:21:0x0066->B:33:0x009e, LOOP_END] */
    /* JADX INFO: renamed from: b */
    public final void m767b(int i11, int i12, ArrayList arrayList, C0222h c0222h, C5213m c5213m, boolean z9, boolean z11, int i13, int i14) {
        long j11;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j12;
        int i15;
        InterfaceC5579t interfaceC5579t = this.f1302b;
        this.f1302b = c0222h;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            C5217q c5217q = (C5217q) arrayList.get(i16);
            int size2 = c5217q.f24362b.size();
            for (int i17 = 0; i17 < size2; i17++) {
                ((AbstractC0055s0) c5217q.f24362b.get(i17)).mo89B();
            }
        }
        C12957x c12957x = this.f1301a;
        if (c12957x.f47925e == 0) {
            m768c();
            return;
        }
        boolean z12 = z9 || !z11;
        Object[] objArr = c12957x.f47922b;
        long[] jArr = c12957x.f47921a;
        int length = jArr.length - 2;
        C12958y c12958y = this.f1303c;
        if (length >= 0) {
            int i18 = 0;
            j11 = 255;
            while (true) {
                long j13 = jArr[i18];
                int i19 = i18;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i19 != length) {
                        break;
                        break;
                    }
                    i18 = i19 + 1;
                } else {
                    int i21 = 8 - ((~(i19 - length)) >>> 31);
                    long j14 = j13;
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j14 & 255) < 128) {
                            c12958y.m22495a(objArr[(i19 << 3) + i22]);
                        }
                        j14 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    } else if (i19 != length) {
                        break;
                    } else {
                        i18 = i19 + 1;
                    }
                }
            }
        } else {
            j11 = 255;
        }
        int size3 = arrayList.size();
        for (int i23 = 0; i23 < size3; i23++) {
            C5217q c5217q2 = (C5217q) arrayList.get(i23);
            c12958y.m22504j(c5217q2.f24367g);
            int size4 = c5217q2.f24362b.size();
            for (int i24 = 0; i24 < size4; i24++) {
                ((AbstractC0055s0) c5217q2.f24362b.get(i24)).mo89B();
            }
            AbstractC2834b.m8509z(this.f1301a.m22492g(c5217q2.f24367g));
        }
        int[] iArr = {0};
        ArrayList arrayList4 = this.f1305e;
        ArrayList arrayList5 = this.f1304d;
        if (z12 && interfaceC5579t != null) {
            if (!arrayList5.isEmpty()) {
                if (arrayList5.size() > 1) {
                    AbstractC7336s.m15787q(arrayList5, new C5572o(interfaceC5579t, 1));
                }
                if (arrayList5.size() > 0) {
                    C5217q c5217q3 = (C5217q) arrayList5.get(0);
                    m765e(iArr, c5217q3);
                    Object objM22490e = c12957x.m22490e(c5217q3.f24367g);
                    AbstractC6405j.m14275c(objM22490e);
                    AbstractC2834b.m8509z(objM22490e);
                    c5217q3.m12678a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    AbstractC7336s.m15787q(arrayList4, new C5572o(interfaceC5579t, 0));
                }
                if (arrayList4.size() > 0) {
                    C5217q c5217q4 = (C5217q) arrayList4.get(0);
                    m765e(iArr, c5217q4);
                    Object objM22490e2 = c12957x.m22490e(c5217q4.f24367g);
                    AbstractC6405j.m14275c(objM22490e2);
                    AbstractC2834b.m8509z(objM22490e2);
                    c5217q4.m12678a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
        }
        Object[] objArr2 = c12958y.f47928b;
        long[] jArr2 = c12958y.f47927a;
        int length2 = jArr2.length - 2;
        boolean z13 = z12;
        if (length2 >= 0) {
            int i25 = 0;
            while (true) {
                long j15 = jArr2[i25];
                arrayList2 = arrayList4;
                arrayList3 = arrayList5;
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8;
                    int i27 = 8 - ((~(i25 - length2)) >>> 31);
                    long j16 = j15;
                    int i28 = 0;
                    while (i28 < i27) {
                        if ((j16 & j11) < 128) {
                            Object obj = objArr2[(i25 << 3) + i28];
                            Object objM22490e3 = c12957x.m22490e(obj);
                            AbstractC6405j.m14275c(objM22490e3);
                            AbstractC2834b.m8509z(objM22490e3);
                            c0222h.mo533d(obj);
                            throw null;
                        }
                        j16 >>= i26;
                        i28++;
                        i26 = 8;
                    }
                    if (i27 != i26) {
                        break;
                    }
                }
                if (i25 == length2) {
                    break;
                }
                i25++;
                arrayList4 = arrayList2;
                arrayList5 = arrayList3;
            }
        } else {
            arrayList2 = arrayList4;
            arrayList3 = arrayList5;
        }
        ArrayList arrayList6 = this.f1306f;
        if (arrayList6.isEmpty()) {
            j12 = SeslTokenColorPrimitives.basic_token_gray_white;
            i15 = 1;
        } else {
            if (arrayList6.size() > 1) {
                AbstractC7336s.m15787q(arrayList6, new C5574p(c0222h, 1));
            }
            int size5 = arrayList6.size();
            for (int i29 = 0; i29 < size5; i29++) {
                C5217q c5217q5 = (C5217q) arrayList6.get(i29);
                Object objM22490e4 = c12957x.m22490e(c5217q5.f24367g);
                AbstractC6405j.m14275c(objM22490e4);
                AbstractC2834b.m8509z(objM22490e4);
                c5217q5.m12680c((z9 ? (int) (((C5217q) AbstractC7332o.m15720H(arrayList)).m12678a(0) & SeslTokenColorPrimitives.basic_token_gray_white) : 0) - m765e(iArr, c5217q5), i11, i12);
                if (z13) {
                    m769d(c5217q5, true);
                    throw null;
                }
            }
            j12 = SeslTokenColorPrimitives.basic_token_gray_white;
            i15 = 1;
            Arrays.fill(iArr, 0, 1, 0);
        }
        ArrayList arrayList7 = this.f1307g;
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > i15) {
                AbstractC7336s.m15787q(arrayList7, new C5574p(c0222h, 0));
            }
            int size6 = arrayList7.size();
            for (int i31 = 0; i31 < size6; i31++) {
                C5217q c5217q6 = (C5217q) arrayList7.get(i31);
                Object objM22490e5 = c12957x.m22490e(c5217q6.f24367g);
                AbstractC6405j.m14275c(objM22490e5);
                AbstractC2834b.m8509z(objM22490e5);
                c5217q6.m12680c((z9 ? (int) (((C5217q) AbstractC7332o.m15729Q(arrayList)).m12678a(0) & j12) : 0 - c5217q6.f24372l) + m765e(iArr, c5217q6), i11, i12);
                if (z13) {
                    m769d(c5217q6, true);
                    throw null;
                }
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList7);
        arrayList3.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList7.clear();
        c12958y.m22496b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m768c() {
        C12957x c12957x = this.f1301a;
        if (c12957x.f47925e != 0) {
            Object[] objArr = c12957x.f47923c;
            long[] jArr = c12957x.f47921a;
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
                                AbstractC2834b.m8509z(objArr[(i11 << 3) + i13]);
                                throw null;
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
            c12957x.m22486a();
        }
        this.f1302b = C5556g.f25452b;
    }

    /* JADX INFO: renamed from: d */
    public final void m769d(C5217q c5217q, boolean z9) {
        Object objM22490e = this.f1301a.m22490e(c5217q.f24367g);
        AbstractC6405j.m14275c(objM22490e);
        AbstractC2834b.m8509z(objM22490e);
        throw null;
    }
}
