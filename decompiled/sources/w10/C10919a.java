package w10;

import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8768l;

/* JADX INFO: renamed from: w10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10919a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8768l f43519a;

    /* JADX INFO: renamed from: b */
    public C8768l f43520b;

    public C10919a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f43519a = new C8768l(bigInteger);
        this.f43520b = new C8768l(bigInteger2);
    }

    /* JADX INFO: renamed from: q */
    public static C10919a m20309q(Object obj) {
        if (obj instanceof C10919a) {
            return (C10919a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C10919a c10919a = new C10919a();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c10919a.f43519a = (C8768l) enumerationMo18043G.nextElement();
        c10919a.f43520b = (C8768l) enumerationMo18043G.nextElement();
        return c10919a;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f43519a, this.f43520b);
    }
}
