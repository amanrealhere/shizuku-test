package l10;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l10.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6523b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public byte[] f28613a;

    /* JADX INFO: renamed from: b */
    public int f28614b;

    public C6523b(byte[] bArr, int i11) {
        this.f28613a = AbstractC1064d.m2647h(bArr);
        m14545r(i11);
        this.f28614b = i11;
    }

    /* JADX INFO: renamed from: q */
    public static C6523b m14544q(Object obj) {
        if (obj instanceof C6523b) {
            return (C6523b) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C6523b c6523b = new C6523b();
        int size = abstractC8801wM18046D.size();
        if (size < 1 || size > 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "Bad sequence size: "));
        }
        c6523b.f28613a = AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a;
        C8768l c8768lM17994B = abstractC8801wM18046D.size() >= 2 ? C8768l.m17994B(abstractC8801wM18046D.mo18042F(1)) : null;
        int iM18002H = c8768lM17994B == null ? 12 : c8768lM17994B.m18002H();
        m14545r(iM18002H);
        c6523b.f28614b = iM18002H;
        return c6523b;
    }

    /* JADX INFO: renamed from: r */
    public static void m14545r(int i11) {
        if (i11 < (AbstractC1068h.m2669c("org.bouncycastle.gcm.allow_short_tags") ? 4 : 12) || i11 > 16) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid ICV length: "));
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(new C8805x0(this.f28613a));
        int i11 = this.f28614b;
        if (i11 != 12) {
            c8756h.m17969a(C8768l.m17997K(i11));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
