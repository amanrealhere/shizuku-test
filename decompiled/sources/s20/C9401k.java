package s20;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: s20.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9401k extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public final byte[] f38732H;

    /* JADX INFO: renamed from: a */
    public final int f38733a;

    /* JADX INFO: renamed from: b */
    public final long f38734b;

    /* JADX INFO: renamed from: c */
    public final long f38735c;

    /* JADX INFO: renamed from: d */
    public final byte[] f38736d;

    /* JADX INFO: renamed from: e */
    public final byte[] f38737e;

    /* JADX INFO: renamed from: f */
    public final byte[] f38738f;

    /* JADX INFO: renamed from: s */
    public final byte[] f38739s;

    public C9401k(long j11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f38733a = 0;
        this.f38734b = j11;
        this.f38736d = AbstractC1064d.m2647h(bArr);
        this.f38737e = AbstractC1064d.m2647h(bArr2);
        this.f38738f = AbstractC1064d.m2647h(bArr3);
        this.f38739s = AbstractC1064d.m2647h(bArr4);
        this.f38732H = AbstractC1064d.m2647h(bArr5);
        this.f38735c = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8768l c8768l;
        C8768l c8768l2;
        C8756h c8756h = new C8756h();
        long j11 = this.f38735c;
        c8756h.m17969a(j11 >= 0 ? C8768l.f36675f : C8768l.f36674e);
        C8756h c8756h2 = new C8756h();
        long j12 = this.f38734b;
        if (j12 >= 0) {
            C8768l[] c8768lArr = C8768l.f36673d;
            if (j12 < 17) {
                c8768l = c8768lArr[(int) j12];
            } else {
                c8768l = new C8768l(j12);
            }
        } else {
            c8768l = new C8768l(j12);
        }
        c8756h2.m17969a(c8768l);
        c8756h2.m17969a(new C8805x0(this.f38736d));
        c8756h2.m17969a(new C8805x0(this.f38737e));
        c8756h2.m17969a(new C8805x0(this.f38738f));
        c8756h2.m17969a(new C8805x0(this.f38739s));
        if (j11 >= 0) {
            if (j11 >= 0) {
                C8768l[] c8768lArr2 = C8768l.f36673d;
                if (j11 < 17) {
                    c8768l2 = c8768lArr2[(int) j11];
                } else {
                    c8768l2 = new C8768l(j11);
                }
            } else {
                c8768l2 = new C8768l(j11);
            }
            c8756h2.m17969a(new C8746d1(2, 128, 0, c8768l2));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h2);
        c8737a1.f36616c = -1;
        c8756h.m17969a(c8737a1);
        c8756h.m17969a(new C8746d1(true, 0, new C8805x0(this.f38732H)));
        C8737a1 c8737a2 = new C8737a1(c8756h);
        c8737a2.f36616c = -1;
        return c8737a2;
    }

    public C9401k(long j11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j12) {
        this.f38733a = 1;
        this.f38734b = j11;
        this.f38736d = AbstractC1064d.m2647h(bArr);
        this.f38737e = AbstractC1064d.m2647h(bArr2);
        this.f38738f = AbstractC1064d.m2647h(bArr3);
        this.f38739s = AbstractC1064d.m2647h(bArr4);
        this.f38732H = AbstractC1064d.m2647h(bArr5);
        this.f38735c = j12;
    }

    public C9401k(AbstractC8801w abstractC8801w) {
        long jM18003J;
        C8768l c8768lM17994B = C8768l.m17994B(abstractC8801w.mo18042F(0));
        if (!c8768lM17994B.m18000E(0) && !c8768lM17994B.m18000E(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f38733a = c8768lM17994B.m18002H();
        if (abstractC8801w.size() != 2 && abstractC8801w.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w.mo18042F(1));
        this.f38734b = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m18003J();
        this.f38736d = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        this.f38737e = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(2)).f36714a);
        this.f38738f = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(3)).f36714a);
        this.f38739s = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(4)).f36714a);
        if (abstractC8801wM18046D.size() == 6) {
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(5));
            if (abstractC8808zM18056F.f36750c != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            C8735a c8735a = C8768l.f36672c;
            AbstractC11757i7.m21070a(abstractC8808zM18056F);
            AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
            c8735a.m2700J0(abstractC8792tM18058C);
            jM18003J = ((C8768l) abstractC8792tM18058C).m18003J();
        } else {
            if (abstractC8801wM18046D.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            jM18003J = -1;
        }
        this.f38735c = jM18003J;
        if (abstractC8801w.size() != 3) {
            this.f38732H = null;
        } else {
            this.f38732H = AbstractC1064d.m2647h(((AbstractC8786r) AbstractC8786r.f36712b.m2707Q0(AbstractC8808z.m18056F(abstractC8801w.mo18042F(2)), true)).f36714a);
        }
    }
}
