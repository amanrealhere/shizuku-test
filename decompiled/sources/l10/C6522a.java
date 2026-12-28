package l10;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6522a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public byte[] f28611a;

    /* JADX INFO: renamed from: b */
    public int f28612b;

    public C6522a(byte[] bArr, int i11) {
        this.f28611a = AbstractC1064d.m2647h(bArr);
        m14543r(i11);
        this.f28612b = i11;
    }

    /* JADX INFO: renamed from: q */
    public static C6522a m14542q(Object obj) {
        if (obj instanceof C6522a) {
            return (C6522a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C6522a c6522a = new C6522a();
        int size = abstractC8801wM18046D.size();
        if (size < 1 || size > 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "Bad sequence size: "));
        }
        c6522a.f28611a = AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a;
        C8768l c8768lM17994B = abstractC8801wM18046D.size() >= 2 ? C8768l.m17994B(abstractC8801wM18046D.mo18042F(1)) : null;
        int iM18002H = c8768lM17994B == null ? 12 : c8768lM17994B.m18002H();
        m14543r(iM18002H);
        c6522a.f28612b = iM18002H;
        return c6522a;
    }

    /* JADX INFO: renamed from: r */
    public static void m14543r(int i11) {
        if (i11 < 4 || i11 > 16 || (i11 & 1) != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid ICV length: "));
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(new C8805x0(this.f28611a));
        int i11 = this.f28612b;
        if (i11 != 12) {
            c8756h.m17969a(C8768l.m17997K(i11));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
