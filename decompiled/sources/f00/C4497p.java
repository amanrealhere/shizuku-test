package f00;

import java.util.Enumeration;
import java.util.Hashtable;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: f00.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C4497p extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public Hashtable f22095a;

    /* JADX INFO: renamed from: b */
    public AbstractC8801w f22096b;

    /* JADX INFO: renamed from: q */
    public static C4497p m11915q(Object obj) {
        if (obj instanceof C4497p) {
            return (C4497p) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4497p c4497p = new C4497p();
        c4497p.f22095a = new Hashtable();
        if (abstractC8801wM18046D.size() < 1) {
            throw new IllegalArgumentException("sequence may not be empty");
        }
        c4497p.f22096b = abstractC8801wM18046D;
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        while (enumerationMo18043G.hasMoreElements()) {
            InterfaceC8753g interfaceC8753g = (InterfaceC8753g) enumerationMo18043G.nextElement();
            if (!(interfaceC8753g.mo2505f() instanceof C8783q)) {
                throw new IllegalArgumentException("Only ASN1ObjectIdentifiers allowed in ExtendedKeyUsage.");
            }
            c4497p.f22095a.put(interfaceC8753g, interfaceC8753g);
        }
        return c4497p;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22096b;
    }

    /* JADX INFO: renamed from: r */
    public final C4504w[] m11916r() {
        C4504w c4504w;
        AbstractC8801w abstractC8801w = this.f22096b;
        C4504w[] c4504wArr = new C4504w[abstractC8801w.size()];
        Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
        int i11 = 0;
        while (enumerationMo18043G.hasMoreElements()) {
            int i12 = i11 + 1;
            Object objNextElement = enumerationMo18043G.nextElement();
            C4504w c4504w2 = C4504w.f22137b;
            if (objNextElement instanceof C4504w) {
                c4504w = (C4504w) objNextElement;
            } else {
                c4504w = objNextElement != null ? new C4504w(C8783q.m18012F(objNextElement)) : null;
            }
            c4504wArr[i11] = c4504w;
            i11 = i12;
        }
        return c4504wArr;
    }
}
