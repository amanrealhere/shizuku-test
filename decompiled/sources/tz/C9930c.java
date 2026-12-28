package tz;

import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;

/* JADX INFO: renamed from: tz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9930c extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8786r f40661a;

    /* JADX INFO: renamed from: b */
    public C8783q f40662b;

    /* JADX INFO: renamed from: q */
    public static C9930c m19188q(Object obj) {
        if (obj instanceof C9930c) {
            return (C9930c) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C9930c c9930c = new C9930c();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c9930c.f40661a = (AbstractC8786r) enumerationMo18043G.nextElement();
        c9930c.f40662b = (C8783q) enumerationMo18043G.nextElement();
        return c9930c;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f40661a, this.f40662b);
    }
}
