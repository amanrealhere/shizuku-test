package sz;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8749e1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: sz.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9599k extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8749e1 f39659a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8786r f39660b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8786r f39661c;

    /* JADX INFO: renamed from: d */
    public final C8768l f39662d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8786r f39663e;

    public C9599k(int i11, String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f39659a = new C8749e1(str);
        C8805x0 c8805x0 = C8805x0.f36747d;
        this.f39660b = bArr.length < 1 ? C8805x0.f36747d : new C8805x0(AbstractC1064d.m2647h(bArr));
        this.f39661c = bArr2 == null ? null : bArr2.length < 1 ? C8805x0.f36747d : new C8805x0(AbstractC1064d.m2647h(bArr2));
        this.f39662d = i11 > 0 ? new C8768l(i11) : null;
        this.f39663e = bArr3 != null ? bArr3.length < 1 ? C8805x0.f36747d : new C8805x0(AbstractC1064d.m2647h(bArr3)) : null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(5);
        c8756h.m17969a(this.f39659a);
        c8756h.m17969a(this.f39660b);
        AbstractC8786r abstractC8786r = this.f39661c;
        if (abstractC8786r != null) {
            c8756h.m17969a(new C8746d1(false, 0, abstractC8786r));
        }
        C8768l c8768l = this.f39662d;
        if (c8768l != null) {
            c8756h.m17969a(new C8746d1(false, 1, c8768l));
        }
        AbstractC8786r abstractC8786r2 = this.f39663e;
        if (abstractC8786r2 != null) {
            c8756h.m17969a(new C8746d1(false, 2, abstractC8786r2));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9599k(AbstractC8801w abstractC8801w) {
        this.f39659a = C8749e1.m17965B(abstractC8801w.mo18042F(0));
        this.f39660b = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1));
        AbstractC8786r abstractC8786r = null;
        C8768l c8768l = null;
        AbstractC8786r abstractC8786r2 = null;
        for (int i11 = 2; i11 != abstractC8801w.size(); i11++) {
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801w.mo18042F(i11));
            int i12 = abstractC8808zM18056F.f36750c;
            C8735a c8735a = AbstractC8786r.f36712b;
            if (i12 == 0) {
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C);
                abstractC8786r = (AbstractC8786r) abstractC8792tM18058C;
            } else if (i12 == 1) {
                C8735a c8735a2 = C8768l.f36672c;
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C2);
                c8768l = (C8768l) abstractC8792tM18058C2;
            } else if (i12 == 2) {
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C3 = abstractC8808zM18056F.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C3);
                abstractC8786r2 = (AbstractC8786r) abstractC8792tM18058C3;
            } else {
                throw new IllegalArgumentException("unknown tag in PbkdKeyData: " + abstractC8808zM18056F.f36750c);
            }
        }
        this.f39661c = abstractC8786r;
        this.f39662d = c8768l;
        this.f39663e = abstractC8786r2;
    }
}
