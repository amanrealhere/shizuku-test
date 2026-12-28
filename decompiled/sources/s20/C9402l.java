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

/* JADX INFO: renamed from: s20.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9402l extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public final byte[] f38740H;

    /* JADX INFO: renamed from: a */
    public final int f38741a;

    /* JADX INFO: renamed from: b */
    public final int f38742b;

    /* JADX INFO: renamed from: c */
    public final byte[] f38743c;

    /* JADX INFO: renamed from: d */
    public final byte[] f38744d;

    /* JADX INFO: renamed from: e */
    public final byte[] f38745e;

    /* JADX INFO: renamed from: f */
    public final byte[] f38746f;

    /* JADX INFO: renamed from: s */
    public final int f38747s;

    public C9402l(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f38741a = 0;
        this.f38742b = i11;
        this.f38743c = AbstractC1064d.m2647h(bArr);
        this.f38744d = AbstractC1064d.m2647h(bArr2);
        this.f38745e = AbstractC1064d.m2647h(bArr3);
        this.f38746f = AbstractC1064d.m2647h(bArr4);
        this.f38740H = AbstractC1064d.m2647h(bArr5);
        this.f38747s = -1;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        int i11 = this.f38747s;
        c8756h.m17969a(i11 >= 0 ? C8768l.f36675f : C8768l.f36674e);
        C8756h c8756h2 = new C8756h();
        c8756h2.m17969a(C8768l.m17997K(this.f38742b));
        c8756h2.m17969a(new C8805x0(this.f38743c));
        c8756h2.m17969a(new C8805x0(this.f38744d));
        c8756h2.m17969a(new C8805x0(this.f38745e));
        c8756h2.m17969a(new C8805x0(this.f38746f));
        if (i11 >= 0) {
            c8756h2.m17969a(new C8746d1(false, 0, C8768l.m17997K(i11)));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h2);
        c8737a1.f36616c = -1;
        c8756h.m17969a(c8737a1);
        c8756h.m17969a(new C8746d1(true, 0, new C8805x0(this.f38740H)));
        C8737a1 c8737a2 = new C8737a1(c8756h);
        c8737a2.f36616c = -1;
        return c8737a2;
    }

    public C9402l(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i12) {
        this.f38741a = 1;
        this.f38742b = i11;
        this.f38743c = AbstractC1064d.m2647h(bArr);
        this.f38744d = AbstractC1064d.m2647h(bArr2);
        this.f38745e = AbstractC1064d.m2647h(bArr3);
        this.f38746f = AbstractC1064d.m2647h(bArr4);
        this.f38740H = AbstractC1064d.m2647h(bArr5);
        this.f38747s = i12;
    }

    public C9402l(AbstractC8801w abstractC8801w) {
        int iM18002H;
        C8768l c8768lM17994B = C8768l.m17994B(abstractC8801w.mo18042F(0));
        if (!c8768lM17994B.m18000E(0) && !c8768lM17994B.m18000E(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f38741a = c8768lM17994B.m18002H();
        if (abstractC8801w.size() != 2 && abstractC8801w.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w.mo18042F(1));
        this.f38742b = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m18002H();
        this.f38743c = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        this.f38744d = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(2)).f36714a);
        this.f38745e = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(3)).f36714a);
        this.f38746f = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(4)).f36714a);
        if (abstractC8801wM18046D.size() == 6) {
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(5));
            if (abstractC8808zM18056F.f36750c != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            C8735a c8735a = C8768l.f36672c;
            AbstractC11757i7.m21070a(abstractC8808zM18056F);
            AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
            c8735a.m2700J0(abstractC8792tM18058C);
            iM18002H = ((C8768l) abstractC8792tM18058C).m18002H();
        } else {
            if (abstractC8801wM18046D.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            iM18002H = -1;
        }
        this.f38747s = iM18002H;
        if (abstractC8801w.size() != 3) {
            this.f38740H = null;
        } else {
            this.f38740H = AbstractC1064d.m2647h(((AbstractC8786r) AbstractC8786r.f36712b.m2707Q0(AbstractC8808z.m18056F(abstractC8801w.mo18042F(2)), true)).f36714a);
        }
    }
}
