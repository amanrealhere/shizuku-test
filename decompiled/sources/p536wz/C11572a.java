package p536wz;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;

/* JADX INFO: renamed from: wz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11572a extends AbstractC8774n {

    /* JADX INFO: renamed from: c */
    public static final byte[] f44697c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final int f44698a;

    /* JADX INFO: renamed from: b */
    public final byte[] f44699b;

    public C11572a(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() > 2) {
            throw new IllegalArgumentException("sequence size greater than 2");
        }
        if (abstractC8801w.size() == 2) {
            this.f44698a = C8768l.m17994B(abstractC8801w.mo18042F(0)).m18002H();
            this.f44699b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801w.mo18042F(1)).f36714a);
            return;
        }
        int size = abstractC8801w.size();
        byte[] bArr = f44697c;
        if (size != 1) {
            this.f44698a = 256;
            this.f44699b = bArr;
        } else if (abstractC8801w.mo18042F(0) instanceof C8768l) {
            this.f44698a = C8768l.m17994B(abstractC8801w.mo18042F(0)).m18002H();
            this.f44699b = bArr;
        } else {
            this.f44698a = 256;
            this.f44699b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801w.mo18042F(0)).f36714a);
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        int i11 = this.f44698a;
        if (i11 != 256) {
            c8756h.m17969a(C8768l.m17997K(i11));
        }
        byte[] bArr = this.f44699b;
        if (bArr.length != 0) {
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(bArr)));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
