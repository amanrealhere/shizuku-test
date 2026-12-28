package f00;

import java.util.Enumeration;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8738b;
import p410qz.C8778o0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4478f0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4469b f22022a;

    /* JADX INFO: renamed from: b */
    public AbstractC8741c f22023b;

    public C4478f0(C4469b c4469b, AbstractC8741c abstractC8741c) {
        this.f22023b = abstractC8741c;
        this.f22022a = c4469b;
    }

    /* JADX INFO: renamed from: q */
    public static C4478f0 m11895q(Object obj) {
        if (obj instanceof C4478f0) {
            return (C4478f0) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4478f0 c4478f0 = new C4478f0();
        if (abstractC8801wM18046D.size() != 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c4478f0.f22022a = C4469b.m11870q(enumerationMo18043G.nextElement());
        c4478f0.f22023b = AbstractC8741c.m17953D(enumerationMo18043G.nextElement());
        return c4478f0;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f22022a, this.f22023b);
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC8792t m11896r() {
        return AbstractC8792t.m18030y(this.f22023b.m17955E());
    }

    public C4478f0(C4469b c4469b, AbstractC8774n abstractC8774n) {
        AbstractC8792t abstractC8792tMo17943z = abstractC8774n.mo2505f().mo17943z();
        int iMo17942v = abstractC8792tMo17943z.mo17942v(true) + 1;
        byte[] bArr = new byte[iMo17942v];
        C8738b c8738b = new C8738b(bArr);
        abstractC8792tMo17943z.m18031t(c8738b, "DER");
        if (c8738b.f36618b == iMo17942v) {
            this.f22023b = new C8778o0(bArr);
            this.f22022a = c4469b;
            return;
        }
        throw new IllegalStateException("encoded length did not match actual encoding");
    }

    public C4478f0(C4469b c4469b, byte[] bArr) {
        this.f22023b = new C8778o0(bArr, 0);
        this.f22022a = c4469b;
    }
}
