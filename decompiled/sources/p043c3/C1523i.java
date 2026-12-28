package p043c3;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p004a3.C0076d;
import p004a3.C0077e;
import p082d3.AbstractC3834i;
import p082d3.AbstractC3845t;
import p082d3.C3827b;
import p082d3.C3828c;
import p082d3.C3830e;
import p082d3.C3842q;
import p137f3.C4543i;

/* JADX INFO: renamed from: c3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1523i extends C1522h {

    /* JADX INFO: renamed from: A0 */
    public C1516b[] f6193A0;

    /* JADX INFO: renamed from: B0 */
    public C1516b[] f6194B0;

    /* JADX INFO: renamed from: C0 */
    public int f6195C0;

    /* JADX INFO: renamed from: D0 */
    public boolean f6196D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f6197E0;

    /* JADX INFO: renamed from: F0 */
    public WeakReference f6198F0;

    /* JADX INFO: renamed from: G0 */
    public WeakReference f6199G0;

    /* JADX INFO: renamed from: H0 */
    public WeakReference f6200H0;

    /* JADX INFO: renamed from: I0 */
    public WeakReference f6201I0;

    /* JADX INFO: renamed from: J0 */
    public final HashSet f6202J0;

    /* JADX INFO: renamed from: K0 */
    public final C3827b f6203K0;

    /* JADX INFO: renamed from: p0 */
    public ArrayList f6204p0 = new ArrayList();

    /* JADX INFO: renamed from: q0 */
    public final C0076d f6205q0 = new C0076d(this);

    /* JADX INFO: renamed from: r0 */
    public final C3830e f6206r0;

    /* JADX INFO: renamed from: s0 */
    public int f6207s0;

    /* JADX INFO: renamed from: t0 */
    public C4543i f6208t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f6209u0;

    /* JADX INFO: renamed from: v0 */
    public final C0077e f6210v0;

    /* JADX INFO: renamed from: w0 */
    public int f6211w0;

    /* JADX INFO: renamed from: x0 */
    public int f6212x0;

    /* JADX INFO: renamed from: y0 */
    public int f6213y0;

    /* JADX INFO: renamed from: z0 */
    public int f6214z0;

    public C1523i() {
        C3830e c3830e = new C3830e();
        c3830e.f20330b = true;
        c3830e.f20331c = true;
        c3830e.f20333e = new ArrayList();
        new ArrayList();
        c3830e.f20334f = null;
        c3830e.f20335g = new C3827b();
        c3830e.f20336h = new ArrayList();
        c3830e.f20329a = this;
        c3830e.f20332d = this;
        this.f6206r0 = c3830e;
        this.f6208t0 = null;
        this.f6209u0 = false;
        this.f6210v0 = new C0077e();
        this.f6213y0 = 0;
        this.f6214z0 = 0;
        this.f6193A0 = new C1516b[4];
        this.f6194B0 = new C1516b[4];
        this.f6195C0 = 257;
        this.f6196D0 = false;
        this.f6197E0 = false;
        this.f6198F0 = null;
        this.f6199G0 = null;
        this.f6200H0 = null;
        this.f6201I0 = null;
        this.f6202J0 = new HashSet();
        this.f6203K0 = new C3827b();
    }

    /* JADX INFO: renamed from: R */
    public static void m3400R(C1522h c1522h, C4543i c4543i, C3827b c3827b) {
        int i11;
        int i12;
        if (c4543i == null) {
            return;
        }
        int i13 = c1522h.f6165g0;
        int[] iArr = c1522h.f6186t;
        if (i13 == 8 || (c1522h instanceof C1525k) || (c1522h instanceof C1515a)) {
            c3827b.f20321e = 0;
            c3827b.f20322f = 0;
            return;
        }
        EnumC1521g[] enumC1521gArr = c1522h.f6144S;
        c3827b.f20317a = enumC1521gArr[0];
        c3827b.f20318b = enumC1521gArr[1];
        c3827b.f20319c = c1522h.m3390o();
        c3827b.f20320d = c1522h.m3386i();
        c3827b.f20325i = false;
        c3827b.f20326j = 0;
        EnumC1521g enumC1521g = c3827b.f20317a;
        EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
        boolean z9 = enumC1521g == enumC1521g2;
        boolean z11 = c3827b.f20318b == enumC1521g2;
        boolean z12 = z9 && c1522h.f6148W > 0.0f;
        boolean z13 = z11 && c1522h.f6148W > 0.0f;
        if (z9 && c1522h.m3393r(0) && c1522h.f6184r == 0 && !z12) {
            c3827b.f20317a = EnumC1521g.WRAP_CONTENT;
            if (z11 && c1522h.f6185s == 0) {
                c3827b.f20317a = EnumC1521g.FIXED;
            }
            z9 = false;
        }
        if (z11 && c1522h.m3393r(1) && c1522h.f6185s == 0 && !z13) {
            c3827b.f20318b = EnumC1521g.WRAP_CONTENT;
            if (z9 && c1522h.f6184r == 0) {
                c3827b.f20318b = EnumC1521g.FIXED;
            }
            z11 = false;
        }
        if (c1522h.mo3354y()) {
            c3827b.f20317a = EnumC1521g.FIXED;
            z9 = false;
        }
        if (c1522h.mo3355z()) {
            c3827b.f20318b = EnumC1521g.FIXED;
            z11 = false;
        }
        if (z12) {
            if (iArr[0] == 4) {
                c3827b.f20317a = EnumC1521g.FIXED;
            } else if (!z11) {
                EnumC1521g enumC1521g3 = c3827b.f20318b;
                EnumC1521g enumC1521g4 = EnumC1521g.FIXED;
                if (enumC1521g3 == enumC1521g4) {
                    i12 = c3827b.f20320d;
                } else {
                    c3827b.f20317a = EnumC1521g.WRAP_CONTENT;
                    c4543i.m11972b(c1522h, c3827b);
                    i12 = c3827b.f20322f;
                }
                c3827b.f20317a = enumC1521g4;
                c3827b.f20319c = (int) (c1522h.f6148W * i12);
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                c3827b.f20318b = EnumC1521g.FIXED;
            } else if (!z9) {
                EnumC1521g enumC1521g5 = c3827b.f20317a;
                EnumC1521g enumC1521g6 = EnumC1521g.FIXED;
                if (enumC1521g5 == enumC1521g6) {
                    i11 = c3827b.f20319c;
                } else {
                    c3827b.f20318b = EnumC1521g.WRAP_CONTENT;
                    c4543i.m11972b(c1522h, c3827b);
                    i11 = c3827b.f20321e;
                }
                c3827b.f20318b = enumC1521g6;
                if (c1522h.f6149X == -1) {
                    c3827b.f20320d = (int) (i11 / c1522h.f6148W);
                } else {
                    c3827b.f20320d = (int) (c1522h.f6148W * i11);
                }
            }
        }
        c4543i.m11972b(c1522h, c3827b);
        c1522h.m3377K(c3827b.f20321e);
        c1522h.m3374H(c3827b.f20322f);
        c1522h.f6130E = c3827b.f20324h;
        int i14 = c3827b.f20323g;
        c1522h.f6153a0 = i14;
        c1522h.f6130E = i14 > 0;
        c3827b.f20326j = 0;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: A */
    public final void mo3369A() {
        this.f6210v0.m251t();
        this.f6211w0 = 0;
        this.f6212x0 = 0;
        this.f6204p0.clear();
        super.mo3369A();
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: C */
    public final void mo3371C(C0076d c0076d) {
        super.mo3371C(c0076d);
        int size = this.f6204p0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C1522h) this.f6204p0.get(i11)).mo3371C(c0076d);
        }
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: L */
    public final void mo3378L(boolean z9, boolean z11) {
        super.mo3378L(z9, z11);
        int size = this.f6204p0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C1522h) this.f6204p0.get(i11)).mo3378L(z9, z11);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m3401N(C1522h c1522h, int i11) {
        if (i11 == 0) {
            int i12 = this.f6213y0 + 1;
            C1516b[] c1516bArr = this.f6194B0;
            if (i12 >= c1516bArr.length) {
                this.f6194B0 = (C1516b[]) Arrays.copyOf(c1516bArr, c1516bArr.length * 2);
            }
            C1516b[] c1516bArr2 = this.f6194B0;
            int i13 = this.f6213y0;
            c1516bArr2[i13] = new C1516b(c1522h, 0, this.f6209u0);
            this.f6213y0 = i13 + 1;
            return;
        }
        if (i11 == 1) {
            int i14 = this.f6214z0 + 1;
            C1516b[] c1516bArr3 = this.f6193A0;
            if (i14 >= c1516bArr3.length) {
                this.f6193A0 = (C1516b[]) Arrays.copyOf(c1516bArr3, c1516bArr3.length * 2);
            }
            C1516b[] c1516bArr4 = this.f6193A0;
            int i15 = this.f6214z0;
            c1516bArr4[i15] = new C1516b(c1522h, 1, this.f6209u0);
            this.f6214z0 = i15 + 1;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m3402O(C0077e c0077e) {
        C1523i c1523i;
        C0077e c0077e2;
        boolean zM3405S = m3405S(64);
        mo3352b(c0077e, zM3405S);
        int size = this.f6204p0.size();
        boolean z9 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C1522h c1522h = (C1522h) this.f6204p0.get(i11);
            boolean[] zArr = c1522h.f6143R;
            zArr[0] = false;
            zArr[1] = false;
            if (c1522h instanceof C1515a) {
                z9 = true;
            }
        }
        if (z9) {
            for (int i12 = 0; i12 < size; i12++) {
                C1522h c1522h2 = (C1522h) this.f6204p0.get(i12);
                if (c1522h2 instanceof C1515a) {
                    C1515a c1515a = (C1515a) c1522h2;
                    for (int i13 = 0; i13 < c1515a.f6092q0; i13++) {
                        C1522h c1522h3 = c1515a.f6091p0[i13];
                        if (c1515a.f6094s0 || c1522h3.mo3353c()) {
                            int i14 = c1515a.f6093r0;
                            if (i14 == 0 || i14 == 1) {
                                c1522h3.f6143R[0] = true;
                            } else if (i14 == 2 || i14 == 3) {
                                c1522h3.f6143R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f6202J0;
        hashSet.clear();
        for (int i15 = 0; i15 < size; i15++) {
            C1522h c1522h4 = (C1522h) this.f6204p0.get(i15);
            c1522h4.getClass();
            if (c1522h4 instanceof C1525k) {
                c1522h4.mo3352b(c0077e, zM3405S);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((C1522h) it.next()).getClass();
                throw new ClassCastException();
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C1522h) it2.next()).mo3352b(c0077e, zM3405S);
                }
                hashSet.clear();
            }
        }
        if (C0077e.f181p) {
            HashSet<C1522h> hashSet2 = new HashSet();
            for (int i16 = 0; i16 < size; i16++) {
                C1522h c1522h5 = (C1522h) this.f6204p0.get(i16);
                c1522h5.getClass();
                if (!(c1522h5 instanceof C1525k)) {
                    hashSet2.add(c1522h5);
                }
            }
            c1523i = this;
            c0077e2 = c0077e;
            c1523i.m3380a(this, c0077e2, hashSet2, this.f6144S[0] == EnumC1521g.WRAP_CONTENT ? 0 : 1, false);
            for (C1522h c1522h6 : hashSet2) {
                AbstractC1526l.m3409b(c1523i, c0077e2, c1522h6);
                c1522h6.mo3352b(c0077e2, zM3405S);
            }
        } else {
            c1523i = this;
            c0077e2 = c0077e;
            for (int i17 = 0; i17 < size; i17++) {
                C1522h c1522h7 = (C1522h) c1523i.f6204p0.get(i17);
                if (c1522h7 instanceof C1523i) {
                    EnumC1521g[] enumC1521gArr = c1522h7.f6144S;
                    EnumC1521g enumC1521g = enumC1521gArr[0];
                    EnumC1521g enumC1521g2 = enumC1521gArr[1];
                    EnumC1521g enumC1521g3 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g == enumC1521g3) {
                        c1522h7.m3375I(EnumC1521g.FIXED);
                    }
                    if (enumC1521g2 == enumC1521g3) {
                        c1522h7.m3376J(EnumC1521g.FIXED);
                    }
                    c1522h7.mo3352b(c0077e2, zM3405S);
                    if (enumC1521g == enumC1521g3) {
                        c1522h7.m3375I(enumC1521g);
                    }
                    if (enumC1521g2 == enumC1521g3) {
                        c1522h7.m3376J(enumC1521g2);
                    }
                } else {
                    AbstractC1526l.m3409b(c1523i, c0077e2, c1522h7);
                    if (!(c1522h7 instanceof C1525k)) {
                        c1522h7.mo3352b(c0077e2, zM3405S);
                    }
                }
            }
        }
        if (c1523i.f6213y0 > 0) {
            AbstractC1526l.m3408a(c1523i, c0077e2, null, 0);
        }
        if (c1523i.f6214z0 > 0) {
            AbstractC1526l.m3408a(c1523i, c0077e2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX INFO: renamed from: P */
    public final boolean m3403P(int i11, boolean z9) {
        boolean z11;
        EnumC1521g enumC1521g;
        C3830e c3830e = this.f6206r0;
        ArrayList<AbstractC3845t> arrayList = c3830e.f20333e;
        C1523i c1523i = c3830e.f20329a;
        boolean z12 = false;
        EnumC1521g enumC1521gM3385h = c1523i.m3385h(0);
        EnumC1521g[] enumC1521gArr = c1523i.f6144S;
        EnumC1521g enumC1521gM3385h2 = c1523i.m3385h(1);
        int iM3391p = c1523i.m3391p();
        int iM3392q = c1523i.m3392q();
        if (z9 && (enumC1521gM3385h == (enumC1521g = EnumC1521g.WRAP_CONTENT) || enumC1521gM3385h2 == enumC1521g)) {
            for (AbstractC3845t abstractC3845t : arrayList) {
                if (abstractC3845t.f20370f == i11 && !abstractC3845t.mo11186k()) {
                    z9 = false;
                    break;
                }
            }
            if (i11 == 0) {
                if (z9 && enumC1521gM3385h == EnumC1521g.WRAP_CONTENT) {
                    c1523i.m3375I(EnumC1521g.FIXED);
                    c1523i.m3377K(c3830e.m11192d(c1523i, 0));
                    c1523i.f6158d.f20369e.mo11198d(c1523i.m3390o());
                }
            } else if (z9 && enumC1521gM3385h2 == EnumC1521g.WRAP_CONTENT) {
                c1523i.m3376J(EnumC1521g.FIXED);
                c1523i.m3374H(c3830e.m11192d(c1523i, 1));
                c1523i.f6160e.f20369e.mo11198d(c1523i.m3386i());
            }
        }
        if (i11 == 0) {
            EnumC1521g enumC1521g2 = enumC1521gArr[0];
            if (enumC1521g2 == EnumC1521g.FIXED || enumC1521g2 == EnumC1521g.MATCH_PARENT) {
                int iM3390o = c1523i.m3390o() + iM3391p;
                c1523i.f6158d.f20373i.mo11198d(iM3390o);
                c1523i.f6158d.f20369e.mo11198d(iM3390o - iM3391p);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            EnumC1521g enumC1521g3 = enumC1521gArr[1];
            if (enumC1521g3 == EnumC1521g.FIXED || enumC1521g3 == EnumC1521g.MATCH_PARENT) {
                int iM3386i = c1523i.m3386i() + iM3392q;
                c1523i.f6160e.f20373i.mo11198d(iM3386i);
                c1523i.f6160e.f20369e.mo11198d(iM3386i - iM3392q);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        c3830e.m11195g();
        for (AbstractC3845t abstractC3845t2 : arrayList) {
            if (abstractC3845t2.f20370f == i11 && (abstractC3845t2.f20366b != c1523i || abstractC3845t2.f20371g)) {
                abstractC3845t2.mo11183e();
            }
        }
        for (AbstractC3845t abstractC3845t3 : arrayList) {
            if (abstractC3845t3.f20370f == i11 && (z11 || abstractC3845t3.f20366b != c1523i)) {
                if (!abstractC3845t3.f20372h.f20346j || !abstractC3845t3.f20373i.f20346j || (!(abstractC3845t3 instanceof C3828c) && !abstractC3845t3.f20369e.f20346j)) {
                    c1523i.m3375I(enumC1521gM3385h);
                    c1523i.m3376J(enumC1521gM3385h2);
                    return z12;
                }
            }
        }
        z12 = true;
        c1523i.m3375I(enumC1521gM3385h);
        c1523i.m3376J(enumC1521gM3385h2);
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:350:0x060f  */
    /* JADX WARN: Code duplicated, block: B:364:0x0643  */
    /* JADX WARN: Code duplicated, block: B:381:0x0677 A[PHI: r29
      0x0677: PHI (r29v1 c3.e) = (r29v0 c3.e), (r29v11 c3.e), (r29v11 c3.e) binds: [B:151:0x0264, B:334:0x05d4, B:366:0x0646] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:457:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:463:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:465:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:467:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:469:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:472:0x0803  */
    /* JADX WARN: Code duplicated, block: B:474:0x080c A[LOOP:34: B:473:0x080a->B:474:0x080c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:478:0x081f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:494:0x088a A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:497:0x089e  */
    /* JADX WARN: Code duplicated, block: B:500:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:501:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:503:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:505:0x08cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:508:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:511:0x08e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:515:0x08fc A[PHI: r13 r14
      0x08fc: PHI (r13v6 ??) = (r13v5 ??), (r13v8 ??), (r13v8 ??), (r13v8 ??) binds: [B:502:0x08c5, B:510:0x08e4, B:511:0x08e6, B:513:0x08ec] A[DONT_GENERATE, DONT_INLINE]
      0x08fc: PHI (r14v10 boolean) = (r14v9 boolean), (r14v14 boolean), (r14v14 boolean), (r14v14 boolean) binds: [B:502:0x08c5, B:510:0x08e4, B:511:0x08e6, B:513:0x08ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:623:0x090c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0900 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v69 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r13v71 */
    /* JADX WARN: Type inference failed for: r13v72 */
    /* JADX WARN: Type inference failed for: r13v73 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r31v0, types: [c3.h, c3.i] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: Q */
    public final void m3404Q() {
        EnumC1521g[] enumC1521gArr;
        C1519e c1519e;
        int i11;
        boolean z9;
        char c11;
        boolean z11;
        boolean[] zArr;
        boolean[] zArr2;
        int i12;
        boolean z12;
        int iMax;
        boolean z13;
        ?? r13;
        int iMax2;
        ?? r5;
        boolean z14;
        ?? r14;
        int i13;
        EnumC1521g enumC1521g;
        EnumC1521g enumC1521g2;
        boolean zM3405S;
        int size;
        int i14;
        boolean z15;
        C1522h c1522h;
        boolean z16;
        WeakReference weakReference;
        EnumC1521g enumC1521g3;
        C3842q c3842q;
        C3842q c3842q2;
        int iM11216b;
        int iM11216b2;
        int i15;
        ArrayList arrayList;
        C3842q c3842q3;
        C3842q c3842q4;
        boolean z17;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C4543i c4543i;
        int i16;
        int i17;
        this.f6150Y = 0;
        this.f6151Z = 0;
        this.f6196D0 = false;
        this.f6197E0 = false;
        int size2 = this.f6204p0.size();
        int iMax3 = Math.max(0, m3390o());
        int iMax4 = Math.max(0, m3386i());
        EnumC1521g[] enumC1521gArr2 = this.f6144S;
        EnumC1521g enumC1521g4 = enumC1521gArr2[1];
        EnumC1521g enumC1521g5 = enumC1521gArr2[0];
        int i18 = this.f6207s0;
        C1519e c1519e2 = this.f6134I;
        C1519e c1519e3 = this.f6133H;
        if (i18 == 0 && AbstractC1526l.m3410c(this.f6195C0, 1)) {
            C4543i c4543i2 = this.f6208t0;
            EnumC1521g enumC1521g6 = enumC1521gArr2[0];
            EnumC1521g enumC1521g7 = enumC1521gArr2[1];
            m3370B();
            ArrayList arrayList4 = this.f6204p0;
            int size3 = arrayList4.size();
            for (int i19 = 0; i19 < size3; i19++) {
                ((C1522h) arrayList4.get(i19)).m3370B();
            }
            boolean z18 = this.f6209u0;
            if (enumC1521g6 == EnumC1521g.FIXED) {
                m3372F(0, m3390o());
            } else {
                c1519e3.m3364i(0);
                this.f6150Y = 0;
            }
            boolean z19 = false;
            int i21 = 0;
            boolean z21 = false;
            while (i21 < size3) {
                boolean z22 = z19;
                C1522h c1522h2 = (C1522h) arrayList4.get(i21);
                EnumC1521g[] enumC1521gArr3 = enumC1521gArr2;
                if (c1522h2 instanceof C1525k) {
                    C1525k c1525k = (C1525k) c1522h2;
                    i17 = i21;
                    if (c1525k.f6220t0 == 1) {
                        int i22 = c1525k.f6217q0;
                        if (i22 != -1) {
                            c1525k.m3406N(i22);
                        } else if (c1525k.f6218r0 != -1 && mo3354y()) {
                            c1525k.m3406N(m3390o() - c1525k.f6218r0);
                        } else if (mo3354y()) {
                            c1525k.m3406N((int) ((c1525k.f6216p0 * m3390o()) + 0.5f));
                        }
                        z22 = true;
                    }
                } else {
                    i17 = i21;
                    if ((c1522h2 instanceof C1515a) && ((C1515a) c1522h2).m3351P() == 0) {
                        z19 = z22;
                        z21 = true;
                    }
                    i21 = i17 + 1;
                    enumC1521gArr2 = enumC1521gArr3;
                }
                z19 = z22;
                i21 = i17 + 1;
                enumC1521gArr2 = enumC1521gArr3;
            }
            enumC1521gArr = enumC1521gArr2;
            if (z19) {
                for (int i23 = 0; i23 < size3; i23 = i16 + 1) {
                    C1522h c1522h3 = (C1522h) arrayList4.get(i23);
                    if (c1522h3 instanceof C1525k) {
                        C1525k c1525k2 = (C1525k) c1522h3;
                        i16 = i23;
                        if (c1525k2.f6220t0 == 1) {
                            AbstractC3834i.m11201c(0, c1525k2, c4543i2, z18);
                        }
                    } else {
                        i16 = i23;
                    }
                }
            }
            AbstractC3834i.m11201c(0, this, c4543i2, z18);
            if (z21) {
                for (int i24 = 0; i24 < size3; i24++) {
                    C1522h c1522h4 = (C1522h) arrayList4.get(i24);
                    if (c1522h4 instanceof C1515a) {
                        C1515a c1515a = (C1515a) c1522h4;
                        if (c1515a.m3351P() == 0 && c1515a.m3350O()) {
                            AbstractC3834i.m11201c(1, c1515a, c4543i2, z18);
                        }
                    }
                }
            }
            if (enumC1521g7 == EnumC1521g.FIXED) {
                m3373G(0, m3386i());
            } else {
                c1519e2.m3364i(0);
                this.f6151Z = 0;
            }
            int i25 = 0;
            boolean z23 = false;
            boolean z24 = false;
            while (i25 < size3) {
                C1522h c1522h5 = (C1522h) arrayList4.get(i25);
                int i26 = i25;
                if (c1522h5 instanceof C1525k) {
                    C1525k c1525k3 = (C1525k) c1522h5;
                    if (c1525k3.f6220t0 == 0) {
                        int i27 = c1525k3.f6217q0;
                        if (i27 != -1) {
                            c1525k3.m3406N(i27);
                        } else if (c1525k3.f6218r0 != -1 && mo3355z()) {
                            c1525k3.m3406N(m3386i() - c1525k3.f6218r0);
                        } else if (mo3355z()) {
                            c1525k3.m3406N((int) ((c1525k3.f6216p0 * m3386i()) + 0.5f));
                        }
                        z23 = true;
                    }
                } else if ((c1522h5 instanceof C1515a) && ((C1515a) c1522h5).m3351P() == 1) {
                    z24 = true;
                }
                i25 = i26 + 1;
            }
            if (z23) {
                for (int i28 = 0; i28 < size3; i28++) {
                    C1522h c1522h6 = (C1522h) arrayList4.get(i28);
                    if (c1522h6 instanceof C1525k) {
                        C1525k c1525k4 = (C1525k) c1522h6;
                        if (c1525k4.f6220t0 == 0) {
                            AbstractC3834i.m11207i(1, c1525k4, c4543i2);
                        }
                    }
                }
            }
            AbstractC3834i.m11207i(0, this, c4543i2);
            if (z24) {
                for (int i29 = 0; i29 < size3; i29++) {
                    C1522h c1522h7 = (C1522h) arrayList4.get(i29);
                    if (c1522h7 instanceof C1515a) {
                        C1515a c1515a2 = (C1515a) c1522h7;
                        if (c1515a2.m3351P() == 1 && c1515a2.m3350O()) {
                            AbstractC3834i.m11207i(1, c1515a2, c4543i2);
                        }
                    }
                }
            }
            for (int i31 = 0; i31 < size3; i31++) {
                C1522h c1522h8 = (C1522h) arrayList4.get(i31);
                if (c1522h8.m3399x() && AbstractC3834i.m11199a(c1522h8)) {
                    m3400R(c1522h8, c4543i2, AbstractC3834i.f20350a);
                    if (!(c1522h8 instanceof C1525k)) {
                        AbstractC3834i.m11201c(0, c1522h8, c4543i2, z18);
                        AbstractC3834i.m11207i(0, c1522h8, c4543i2);
                    } else if (((C1525k) c1522h8).f6220t0 == 0) {
                        AbstractC3834i.m11207i(0, c1522h8, c4543i2);
                    } else {
                        AbstractC3834i.m11201c(0, c1522h8, c4543i2, z18);
                    }
                }
            }
            for (int i32 = 0; i32 < size2; i32++) {
                C1522h c1522h9 = (C1522h) this.f6204p0.get(i32);
                if (c1522h9.m3399x() && !(c1522h9 instanceof C1525k) && !(c1522h9 instanceof C1515a)) {
                    EnumC1521g enumC1521gM3385h = c1522h9.m3385h(0);
                    EnumC1521g enumC1521gM3385h2 = c1522h9.m3385h(1);
                    EnumC1521g enumC1521g8 = EnumC1521g.MATCH_CONSTRAINT;
                    if (enumC1521gM3385h != enumC1521g8 || c1522h9.f6184r == 1 || enumC1521gM3385h2 != enumC1521g8 || c1522h9.f6185s == 1) {
                        m3400R(c1522h9, this.f6208t0, new C3827b());
                    }
                }
            }
        } else {
            enumC1521gArr = enumC1521gArr2;
        }
        C0077e c0077e = this.f6210v0;
        if (size2 <= 2 || !((enumC1521g5 == (enumC1521g3 = EnumC1521g.WRAP_CONTENT) || enumC1521g4 == enumC1521g3) && AbstractC1526l.m3410c(this.f6195C0, SpenSettingSelectionInfo.FIND_TYPE_FORMULA))) {
            c1519e = c1519e3;
            i11 = iMax3;
            z9 = false;
        } else {
            C4543i c4543i3 = this.f6208t0;
            ArrayList arrayList5 = this.f6204p0;
            int size4 = arrayList5.size();
            int i33 = 0;
            while (true) {
                if (i33 < size4) {
                    C1522h c1522h10 = (C1522h) arrayList5.get(i33);
                    EnumC1521g enumC1521g9 = enumC1521gArr[0];
                    EnumC1521g enumC1521g10 = enumC1521gArr[1];
                    EnumC1521g[] enumC1521gArr4 = c1522h10.f6144S;
                    int i34 = i33;
                    if (AbstractC3834i.m11206h(enumC1521g9, enumC1521g10, enumC1521gArr4[0], enumC1521gArr4[1])) {
                        i33 = i34 + 1;
                    } else {
                        c1519e = c1519e3;
                        i11 = iMax3;
                        z9 = false;
                    }
                } else {
                    int i35 = 0;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList<C1515a> arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (i35 < size4) {
                        int i36 = i35;
                        C1522h c1522h11 = (C1522h) arrayList5.get(i35);
                        ArrayList arrayList12 = arrayList6;
                        EnumC1521g enumC1521g11 = enumC1521gArr[0];
                        ArrayList arrayList13 = arrayList7;
                        EnumC1521g enumC1521g12 = enumC1521gArr[1];
                        ArrayList arrayList14 = arrayList8;
                        EnumC1521g[] enumC1521gArr5 = c1522h11.f6144S;
                        C1519e c1519e4 = c1519e3;
                        if (!AbstractC3834i.m11206h(enumC1521g11, enumC1521g12, enumC1521gArr5[0], enumC1521gArr5[1])) {
                            m3400R(c1522h11, c4543i3, this.f6203K0);
                        }
                        boolean z25 = c1522h11 instanceof C1525k;
                        if (z25) {
                            C1525k c1525k5 = (C1525k) c1522h11;
                            if (c1525k5.f6220t0 == 0) {
                                arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                                arrayList8.add(c1525k5);
                            } else {
                                arrayList8 = arrayList14;
                            }
                            z17 = z25;
                            if (c1525k5.f6220t0 == 1) {
                                arrayList2 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList2.add(c1525k5);
                            } else {
                                arrayList2 = arrayList12;
                            }
                        } else {
                            z17 = z25;
                            arrayList2 = arrayList12;
                            arrayList8 = arrayList14;
                        }
                        if (!(c1522h11 instanceof C1515a)) {
                            arrayList3 = arrayList2;
                            c4543i = c4543i3;
                            arrayList7 = arrayList13;
                        } else if (c1522h11 instanceof C1515a) {
                            C1515a c1515a3 = (C1515a) c1522h11;
                            if (c1515a3.m3351P() == 0) {
                                arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList7.add(c1515a3);
                            } else {
                                arrayList7 = arrayList13;
                            }
                            arrayList3 = arrayList2;
                            c4543i = c4543i3;
                            if (c1515a3.m3351P() == 1) {
                                if (arrayList9 == null) {
                                    arrayList9 = new ArrayList();
                                }
                                ArrayList arrayList15 = arrayList9;
                                arrayList15.add(c1515a3);
                                arrayList9 = arrayList15;
                            }
                        } else {
                            arrayList3 = arrayList2;
                            c4543i = c4543i3;
                            C1515a c1515a4 = (C1515a) c1522h11;
                            arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                            arrayList7.add(c1515a4);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList16 = arrayList9;
                            arrayList16.add(c1515a4);
                            arrayList9 = arrayList16;
                        }
                        if (c1522h11.f6133H.f6120f == null && c1522h11.f6135J.f6120f == null && !z17 && !(c1522h11 instanceof C1515a)) {
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            ArrayList arrayList17 = arrayList10;
                            arrayList17.add(c1522h11);
                            arrayList10 = arrayList17;
                        }
                        if (c1522h11.f6134I.f6120f == null && c1522h11.f6136K.f6120f == null && c1522h11.f6137L.f6120f == null && !z17 && !(c1522h11 instanceof C1515a)) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            ArrayList arrayList18 = arrayList11;
                            arrayList18.add(c1522h11);
                            arrayList11 = arrayList18;
                        }
                        i35 = i36 + 1;
                        arrayList6 = arrayList3;
                        c1519e3 = c1519e4;
                        c4543i3 = c4543i;
                    }
                    ArrayList arrayList19 = arrayList6;
                    c1519e = c1519e3;
                    ArrayList<C1515a> arrayList20 = arrayList7;
                    ArrayList arrayList21 = arrayList8;
                    ArrayList<C3842q> arrayList22 = new ArrayList();
                    if (arrayList19 != null) {
                        Iterator it = arrayList19.iterator();
                        while (it.hasNext()) {
                            AbstractC3834i.m11200b((C1525k) it.next(), 0, arrayList22, null);
                        }
                    }
                    C3842q c3842q5 = null;
                    int i37 = 0;
                    if (arrayList20 != null) {
                        for (C1515a c1515a5 : arrayList20) {
                            C3842q c3842qM11200b = AbstractC3834i.m11200b(c1515a5, i37, arrayList22, c3842q5);
                            c1515a5.m3349N(i37, c3842qM11200b, arrayList22);
                            c3842qM11200b.m11215a(arrayList22);
                            c3842q5 = null;
                            i37 = 0;
                        }
                    }
                    HashSet hashSet = mo3384g(EnumC1518d.LEFT).f6115a;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it2.next()).f6118d, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet2 = mo3384g(EnumC1518d.RIGHT).f6115a;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it3.next()).f6118d, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet3 = mo3384g(EnumC1518d.CENTER).f6115a;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it4.next()).f6118d, 0, arrayList22, null);
                        }
                    }
                    C3842q c3842q6 = null;
                    if (arrayList10 != null) {
                        Iterator it5 = arrayList10.iterator();
                        while (it5.hasNext()) {
                            AbstractC3834i.m11200b((C1522h) it5.next(), 0, arrayList22, null);
                        }
                    }
                    if (arrayList21 != null) {
                        Iterator it6 = arrayList21.iterator();
                        while (it6.hasNext()) {
                            AbstractC3834i.m11200b((C1525k) it6.next(), 1, arrayList22, null);
                        }
                    }
                    int i38 = 1;
                    if (arrayList9 != null) {
                        for (C1515a c1515a6 : arrayList9) {
                            C3842q c3842qM11200b2 = AbstractC3834i.m11200b(c1515a6, i38, arrayList22, c3842q6);
                            c1515a6.m3349N(i38, c3842qM11200b2, arrayList22);
                            c3842qM11200b2.m11215a(arrayList22);
                            c3842q6 = null;
                            i38 = 1;
                        }
                    }
                    HashSet hashSet4 = mo3384g(EnumC1518d.TOP).f6115a;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it7.next()).f6118d, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet5 = mo3384g(EnumC1518d.BASELINE).f6115a;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it8.next()).f6118d, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet6 = mo3384g(EnumC1518d.BOTTOM).f6115a;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it9.next()).f6118d, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet7 = mo3384g(EnumC1518d.CENTER).f6115a;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            AbstractC3834i.m11200b(((C1519e) it10.next()).f6118d, 1, arrayList22, null);
                        }
                    }
                    if (arrayList11 != null) {
                        Iterator it11 = arrayList11.iterator();
                        while (it11.hasNext()) {
                            AbstractC3834i.m11200b((C1522h) it11.next(), 1, arrayList22, null);
                        }
                    }
                    int i39 = 0;
                    while (i39 < size4) {
                        C1522h c1522h12 = (C1522h) arrayList5.get(i39);
                        EnumC1521g[] enumC1521gArr6 = c1522h12.f6144S;
                        EnumC1521g enumC1521g13 = enumC1521gArr6[0];
                        EnumC1521g enumC1521g14 = EnumC1521g.MATCH_CONSTRAINT;
                        if (enumC1521g13 == enumC1521g14 && enumC1521gArr6[1] == enumC1521g14) {
                            int i41 = c1522h12.f6179n0;
                            int size5 = arrayList22.size();
                            int i42 = 0;
                            while (true) {
                                if (i42 >= size5) {
                                    i15 = i39;
                                    arrayList = arrayList5;
                                    c3842q3 = null;
                                    break;
                                }
                                i15 = i39;
                                c3842q3 = (C3842q) arrayList22.get(i42);
                                arrayList = arrayList5;
                                if (i41 == c3842q3.f20360b) {
                                    break;
                                }
                                i42++;
                                arrayList5 = arrayList;
                                i39 = i15;
                            }
                            int i43 = c1522h12.f6181o0;
                            int size6 = arrayList22.size();
                            int i44 = 0;
                            while (true) {
                                if (i44 >= size6) {
                                    c3842q4 = null;
                                    break;
                                }
                                c3842q4 = (C3842q) arrayList22.get(i44);
                                if (i43 == c3842q4.f20360b) {
                                    break;
                                } else {
                                    i44++;
                                }
                            }
                            if (c3842q3 != null && c3842q4 != null) {
                                c3842q3.m11217c(0, c3842q4);
                                c3842q4.f20361c = 2;
                                arrayList22.remove(c3842q3);
                            }
                        } else {
                            i15 = i39;
                            arrayList = arrayList5;
                        }
                        i39 = i15 + 1;
                        arrayList5 = arrayList;
                    }
                    if (arrayList22.size() > 1) {
                        if (enumC1521gArr[0] == EnumC1521g.WRAP_CONTENT) {
                            int i45 = 0;
                            c3842q = null;
                            for (C3842q c3842q7 : arrayList22) {
                                if (c3842q7.f20361c != 1 && (iM11216b2 = c3842q7.m11216b(c0077e, 0)) > i45) {
                                    c3842q = c3842q7;
                                    i45 = iM11216b2;
                                }
                            }
                            if (c3842q != null) {
                                m3375I(EnumC1521g.FIXED);
                                m3377K(i45);
                            } else {
                                c3842q = null;
                            }
                        } else {
                            c3842q = null;
                        }
                        if (enumC1521gArr[1] == EnumC1521g.WRAP_CONTENT) {
                            int i46 = 0;
                            c3842q2 = null;
                            for (C3842q c3842q8 : arrayList22) {
                                if (c3842q8.f20361c != 0 && (iM11216b = c3842q8.m11216b(c0077e, 1)) > i46) {
                                    c3842q2 = c3842q8;
                                    i46 = iM11216b;
                                }
                            }
                            if (c3842q2 != null) {
                                m3376J(EnumC1521g.FIXED);
                                m3374H(i46);
                            } else {
                                c3842q2 = null;
                            }
                        } else {
                            c3842q2 = null;
                        }
                        if (c3842q == null && c3842q2 == null) {
                            i11 = iMax3;
                            z9 = false;
                        } else {
                            EnumC1521g enumC1521g15 = EnumC1521g.WRAP_CONTENT;
                            if (enumC1521g5 == enumC1521g15) {
                                if (iMax3 >= m3390o() || iMax3 <= 0) {
                                    iMax3 = m3390o();
                                } else {
                                    m3377K(iMax3);
                                    this.f6196D0 = true;
                                }
                            }
                            if (enumC1521g4 == enumC1521g15) {
                                if (iMax4 >= m3386i() || iMax4 <= 0) {
                                    iMax4 = m3386i();
                                } else {
                                    m3374H(iMax4);
                                    this.f6197E0 = true;
                                }
                            }
                            i11 = iMax3;
                            z9 = true;
                        }
                    } else {
                        i11 = iMax3;
                        z9 = false;
                    }
                }
            }
        }
        boolean z26 = m3405S(64) || m3405S(128);
        c0077e.getClass();
        c0077e.f189g = false;
        if (this.f6195C0 == 0 || !z26) {
            c11 = 1;
        } else {
            c11 = 1;
            c0077e.f189g = true;
        }
        ArrayList arrayList23 = this.f6204p0;
        EnumC1521g enumC1521g16 = enumC1521gArr[0];
        EnumC1521g enumC1521g17 = EnumC1521g.WRAP_CONTENT;
        boolean z27 = enumC1521g16 == enumC1521g17 || enumC1521gArr[c11] == enumC1521g17;
        this.f6213y0 = 0;
        this.f6214z0 = 0;
        for (int i47 = 0; i47 < size2; i47++) {
            C1522h c1522h13 = (C1522h) this.f6204p0.get(i47);
            if (c1522h13 instanceof C1523i) {
                ((C1523i) c1522h13).m3404Q();
            }
        }
        boolean zM3405S2 = m3405S(64);
        ?? r15 = z9;
        int i48 = 0;
        boolean z28 = true;
        while (z28) {
            i48++;
            try {
                c0077e.m251t();
                this.f6213y0 = 0;
                this.f6214z0 = 0;
                m3382e(c0077e);
                for (int i49 = 0; i49 < size2; i49++) {
                    ((C1522h) this.f6204p0.get(i49)).m3382e(c0077e);
                }
                m3402O(c0077e);
                try {
                    WeakReference weakReference2 = this.f6198F0;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        c1519e2 = c1519e2;
                    } else {
                        c1519e2 = c1519e2;
                        try {
                            c0077e.m238f(c0077e.m243k((C1519e) this.f6198F0.get()), c0077e.m243k(c1519e2), 0, 5);
                            this.f6198F0 = null;
                        } catch (Exception e2) {
                            e = e2;
                            z16 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z11 = z16;
                            zArr = AbstractC1526l.f6222a;
                            if (z11) {
                                zArr[2] = false;
                                zM3405S = m3405S(64);
                                mo3379M(c0077e, zM3405S);
                                size = this.f6204p0.size();
                                i14 = 0;
                                z15 = false;
                                while (i14 < size) {
                                    boolean[] zArr3 = zArr;
                                    c1522h = (C1522h) this.f6204p0.get(i14);
                                    c1522h.mo3379M(c0077e, zM3405S);
                                    int i51 = i14;
                                    boolean z29 = zM3405S;
                                    if (c1522h.f6166h == -1) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    i14 = i51 + 1;
                                    zArr = zArr3;
                                    zM3405S = z29;
                                    z15 = z15;
                                }
                                zArr2 = zArr;
                                z12 = z15;
                            } else {
                                zArr2 = zArr;
                                mo3379M(c0077e, zM3405S2);
                                for (i12 = 0; i12 < size2; i12++) {
                                    ((C1522h) this.f6204p0.get(i12)).mo3379M(c0077e, zM3405S2);
                                }
                                z12 = false;
                            }
                            if (z27 == 0) {
                                size2 = size2;
                            } else {
                                size2 = size2;
                            }
                            iMax = Math.max(this.f6155b0, m3390o());
                            r13 = r15;
                            z13 = z12;
                            if (iMax > m3390o()) {
                                m3377K(iMax);
                                enumC1521gArr[0] = EnumC1521g.FIXED;
                                r13 = 1;
                                z13 = true;
                            }
                            iMax2 = Math.max(this.f6157c0, m3386i());
                            if (iMax2 > m3386i()) {
                                m3374H(iMax2);
                                r5 = 1;
                                enumC1521gArr[1] = EnumC1521g.FIXED;
                                r14 = 1;
                                z14 = true;
                            } else {
                                r5 = 1;
                                r14 = r13;
                                z14 = z13;
                            }
                            if (r14 == 0) {
                                enumC1521g = enumC1521gArr[0];
                                enumC1521g2 = EnumC1521g.WRAP_CONTENT;
                                r14 = r14;
                                r14 = r14;
                                z14 = z14;
                                z14 = z14;
                                if (enumC1521g == enumC1521g2) {
                                    r14 = r14;
                                    z14 = z14;
                                    if (m3390o() > i11) {
                                        this.f6196D0 = r5;
                                        enumC1521gArr[0] = EnumC1521g.FIXED;
                                        m3377K(i11);
                                        ?? r16 = r5;
                                        z14 = r16 == true ? 1 : 0;
                                        r14 = r16;
                                    }
                                }
                                if (enumC1521gArr[r5] == enumC1521g2) {
                                    i13 = 8;
                                    r15 = r14;
                                    z28 = z14;
                                } else {
                                    i13 = 8;
                                    r15 = r14;
                                    z28 = z14;
                                }
                            } else {
                                i13 = 8;
                                r15 = r14;
                                z28 = z14;
                            }
                            if (i48 > i13) {
                                z28 = false;
                            }
                        }
                    }
                    WeakReference weakReference3 = this.f6200H0;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        c0077e.m238f(c0077e.m243k(this.f6136K), c0077e.m243k((C1519e) this.f6200H0.get()), 0, 5);
                        this.f6200H0 = null;
                    }
                    WeakReference weakReference4 = this.f6199G0;
                    if (weakReference4 == null || weakReference4.get() == null) {
                        weakReference = this.f6201I0;
                        if (weakReference == null && weakReference.get() != null) {
                            try {
                                c0077e.m238f(c0077e.m243k(this.f6135J), c0077e.m243k((C1519e) this.f6201I0.get()), 0, 5);
                                try {
                                    this.f6201I0 = null;
                                } catch (Exception e11) {
                                    e = e11;
                                    z16 = true;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    z11 = z16;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                z16 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                z11 = z16;
                                zArr = AbstractC1526l.f6222a;
                                if (z11) {
                                    zArr[2] = false;
                                    zM3405S = m3405S(64);
                                    mo3379M(c0077e, zM3405S);
                                    size = this.f6204p0.size();
                                    i14 = 0;
                                    z15 = false;
                                    while (i14 < size) {
                                        boolean[] zArr4 = zArr;
                                        c1522h = (C1522h) this.f6204p0.get(i14);
                                        c1522h.mo3379M(c0077e, zM3405S);
                                        int i52 = i14;
                                        boolean z210 = zM3405S;
                                        if (c1522h.f6166h == -1) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        i14 = i52 + 1;
                                        zArr = zArr4;
                                        zM3405S = z210;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z12 = z15;
                                } else {
                                    zArr2 = zArr;
                                    mo3379M(c0077e, zM3405S2);
                                    while (i12 < size2) {
                                        ((C1522h) this.f6204p0.get(i12)).mo3379M(c0077e, zM3405S2);
                                    }
                                    z12 = false;
                                }
                                if (z27 == 0) {
                                    size2 = size2;
                                } else {
                                    size2 = size2;
                                }
                                iMax = Math.max(this.f6155b0, m3390o());
                                r13 = r15;
                                z13 = z12;
                                if (iMax > m3390o()) {
                                    m3377K(iMax);
                                    enumC1521gArr[0] = EnumC1521g.FIXED;
                                    r13 = 1;
                                    z13 = true;
                                }
                                iMax2 = Math.max(this.f6157c0, m3386i());
                                if (iMax2 > m3386i()) {
                                    m3374H(iMax2);
                                    r5 = 1;
                                    enumC1521gArr[1] = EnumC1521g.FIXED;
                                    r14 = 1;
                                    z14 = true;
                                } else {
                                    r5 = 1;
                                    r14 = r13;
                                    z14 = z13;
                                }
                                if (r14 == 0) {
                                    enumC1521g = enumC1521gArr[0];
                                    enumC1521g2 = EnumC1521g.WRAP_CONTENT;
                                    r14 = r14;
                                    r14 = r14;
                                    z14 = z14;
                                    z14 = z14;
                                    if (enumC1521g == enumC1521g2) {
                                        r14 = r14;
                                        z14 = z14;
                                        if (m3390o() > i11) {
                                            this.f6196D0 = r5;
                                            enumC1521gArr[0] = EnumC1521g.FIXED;
                                            m3377K(i11);
                                            ?? r17 = r5;
                                            z14 = r17 == true ? 1 : 0;
                                            r14 = r17;
                                        }
                                    }
                                    if (enumC1521gArr[r5] == enumC1521g2) {
                                        i13 = 8;
                                        r15 = r14;
                                        z28 = z14;
                                    } else {
                                        i13 = 8;
                                        r15 = r14;
                                        z28 = z14;
                                    }
                                } else {
                                    i13 = 8;
                                    r15 = r14;
                                    z28 = z14;
                                }
                                if (i48 > i13) {
                                    z28 = false;
                                }
                            }
                        }
                        c0077e.m247p();
                        z11 = true;
                    } else {
                        C1519e c1519e5 = c1519e;
                        try {
                            c1519e = c1519e5;
                            c0077e.m238f(c0077e.m243k((C1519e) this.f6199G0.get()), c0077e.m243k(c1519e5), 0, 5);
                            this.f6199G0 = null;
                            weakReference = this.f6201I0;
                            if (weakReference == null) {
                            }
                            c0077e.m247p();
                            z11 = true;
                        } catch (Exception e13) {
                            e = e13;
                            c1519e = c1519e5;
                            z16 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z11 = z16;
                            zArr = AbstractC1526l.f6222a;
                            if (z11) {
                                zArr[2] = false;
                                zM3405S = m3405S(64);
                                mo3379M(c0077e, zM3405S);
                                size = this.f6204p0.size();
                                i14 = 0;
                                z15 = false;
                                while (i14 < size) {
                                    boolean[] zArr5 = zArr;
                                    c1522h = (C1522h) this.f6204p0.get(i14);
                                    c1522h.mo3379M(c0077e, zM3405S);
                                    int i53 = i14;
                                    boolean z211 = zM3405S;
                                    if (c1522h.f6166h == -1) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    i14 = i53 + 1;
                                    zArr = zArr5;
                                    zM3405S = z211;
                                    z15 = z15;
                                }
                                zArr2 = zArr;
                                z12 = z15;
                            } else {
                                zArr2 = zArr;
                                mo3379M(c0077e, zM3405S2);
                                while (i12 < size2) {
                                    ((C1522h) this.f6204p0.get(i12)).mo3379M(c0077e, zM3405S2);
                                }
                                z12 = false;
                            }
                            if (z27 == 0) {
                                size2 = size2;
                            } else {
                                size2 = size2;
                            }
                            iMax = Math.max(this.f6155b0, m3390o());
                            r13 = r15;
                            z13 = z12;
                            if (iMax > m3390o()) {
                                m3377K(iMax);
                                enumC1521gArr[0] = EnumC1521g.FIXED;
                                r13 = 1;
                                z13 = true;
                            }
                            iMax2 = Math.max(this.f6157c0, m3386i());
                            if (iMax2 > m3386i()) {
                                m3374H(iMax2);
                                r5 = 1;
                                enumC1521gArr[1] = EnumC1521g.FIXED;
                                r14 = 1;
                                z14 = true;
                            } else {
                                r5 = 1;
                                r14 = r13;
                                z14 = z13;
                            }
                            if (r14 == 0) {
                                enumC1521g = enumC1521gArr[0];
                                enumC1521g2 = EnumC1521g.WRAP_CONTENT;
                                r14 = r14;
                                r14 = r14;
                                z14 = z14;
                                z14 = z14;
                                if (enumC1521g == enumC1521g2) {
                                    r14 = r14;
                                    z14 = z14;
                                    if (m3390o() > i11) {
                                        this.f6196D0 = r5;
                                        enumC1521gArr[0] = EnumC1521g.FIXED;
                                        m3377K(i11);
                                        ?? r18 = r5;
                                        z14 = r18 == true ? 1 : 0;
                                        r14 = r18;
                                    }
                                }
                                if (enumC1521gArr[r5] == enumC1521g2) {
                                    i13 = 8;
                                    r15 = r14;
                                    z28 = z14;
                                } else {
                                    i13 = 8;
                                    r15 = r14;
                                    z28 = z14;
                                }
                            } else {
                                i13 = 8;
                                r15 = r14;
                                z28 = z14;
                            }
                            if (i48 > i13) {
                                z28 = false;
                            }
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    c1519e2 = c1519e2;
                }
            } catch (Exception e15) {
                e = e15;
                c1519e2 = c1519e2;
                z16 = z28;
            }
            zArr = AbstractC1526l.f6222a;
            if (z11) {
                zArr[2] = false;
                zM3405S = m3405S(64);
                mo3379M(c0077e, zM3405S);
                size = this.f6204p0.size();
                i14 = 0;
                z15 = false;
                while (i14 < size) {
                    boolean[] zArr6 = zArr;
                    c1522h = (C1522h) this.f6204p0.get(i14);
                    c1522h.mo3379M(c0077e, zM3405S);
                    int i54 = i14;
                    boolean z212 = zM3405S;
                    if (c1522h.f6166h == -1 || c1522h.f6168i != -1) {
                        z15 = true;
                    }
                    i14 = i54 + 1;
                    zArr = zArr6;
                    zM3405S = z212;
                    z15 = z15;
                }
                zArr2 = zArr;
                z12 = z15;
            } else {
                zArr2 = zArr;
                mo3379M(c0077e, zM3405S2);
                while (i12 < size2) {
                    ((C1522h) this.f6204p0.get(i12)).mo3379M(c0077e, zM3405S2);
                }
                z12 = false;
            }
            if (z27 == 0 && i48 < 8 && zArr2[2]) {
                int i55 = 0;
                int iMax5 = 0;
                int iMax6 = 0;
                while (i55 < size2) {
                    C1522h c1522h14 = (C1522h) this.f6204p0.get(i55);
                    iMax6 = Math.max(iMax6, c1522h14.m3390o() + c1522h14.f6150Y);
                    iMax5 = Math.max(iMax5, c1522h14.m3386i() + c1522h14.f6151Z);
                    i55++;
                    size2 = size2;
                }
                size2 = size2;
                int iMax7 = Math.max(this.f6155b0, iMax6);
                int iMax8 = Math.max(this.f6157c0, iMax5);
                EnumC1521g enumC1521g18 = EnumC1521g.WRAP_CONTENT;
                r15 = r15;
                z12 = z12;
                if (enumC1521g5 == enumC1521g18) {
                    r15 = r15;
                    z12 = z12;
                    if (m3390o() < iMax7) {
                        m3377K(iMax7);
                        enumC1521gArr[0] = enumC1521g18;
                        r15 = 1;
                        z12 = true;
                    }
                }
                if (enumC1521g4 == enumC1521g18 && m3386i() < iMax8) {
                    m3374H(iMax8);
                    enumC1521gArr[1] = enumC1521g18;
                    r15 = 1;
                    z12 = true;
                }
            } else {
                size2 = size2;
            }
            iMax = Math.max(this.f6155b0, m3390o());
            r13 = r15;
            z13 = z12;
            if (iMax > m3390o()) {
                m3377K(iMax);
                enumC1521gArr[0] = EnumC1521g.FIXED;
                r13 = 1;
                z13 = true;
            }
            iMax2 = Math.max(this.f6157c0, m3386i());
            if (iMax2 > m3386i()) {
                m3374H(iMax2);
                r5 = 1;
                enumC1521gArr[1] = EnumC1521g.FIXED;
                r14 = 1;
                z14 = true;
            } else {
                r5 = 1;
                r14 = r13;
                z14 = z13;
            }
            if (r14 == 0) {
                enumC1521g = enumC1521gArr[0];
                enumC1521g2 = EnumC1521g.WRAP_CONTENT;
                r14 = r14;
                r14 = r14;
                z14 = z14;
                z14 = z14;
                if (enumC1521g == enumC1521g2 && i11 > 0) {
                    r14 = r14;
                    z14 = z14;
                    if (m3390o() > i11) {
                        this.f6196D0 = r5;
                        enumC1521gArr[0] = EnumC1521g.FIXED;
                        m3377K(i11);
                        ?? r19 = r5;
                        z14 = r19 == true ? 1 : 0;
                        r14 = r19;
                    }
                }
                if (enumC1521gArr[r5] == enumC1521g2 || iMax4 <= 0 || m3386i() <= iMax4) {
                    i13 = 8;
                    r15 = r14;
                    z28 = z14;
                } else {
                    this.f6197E0 = r5;
                    enumC1521gArr[r5] = EnumC1521g.FIXED;
                    m3374H(iMax4);
                    i13 = 8;
                    r15 = 1;
                    z28 = true;
                }
            } else {
                i13 = 8;
                r15 = r14;
                z28 = z14;
            }
            if (i48 > i13) {
                z28 = false;
            }
        }
        this.f6204p0 = arrayList23;
        if (r15 != 0) {
            enumC1521gArr[0] = enumC1521g5;
            enumC1521gArr[1] = enumC1521g4;
        }
        mo3371C(c0077e.f194l);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m3405S(int i11) {
        return (this.f6195C0 & i11) == i11;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: l */
    public final void mo3389l(StringBuilder sb2) {
        sb2.append(this.f6170j + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.f6146U);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f6147V);
        sb2.append("\n");
        Iterator it = this.f6204p0.iterator();
        while (it.hasNext()) {
            ((C1522h) it.next()).mo3389l(sb2);
            sb2.append(",\n");
        }
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
