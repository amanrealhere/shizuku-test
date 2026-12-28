package f00;

import b50.AbstractC1068h;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8747e;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4499r extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public Hashtable f22121a;

    /* JADX INFO: renamed from: b */
    public Vector f22122b;

    /* JADX INFO: renamed from: r */
    public static AbstractC8786r m11918r(C4499r c4499r, C8783q c8783q) {
        C4498q c4498qM11920q;
        if (c4499r == null || (c4498qM11920q = c4499r.m11920q(c8783q)) == null) {
            return null;
        }
        return c4498qM11920q.f22120c;
    }

    /* JADX INFO: renamed from: s */
    public static C4499r m11919s(InterfaceC8753g interfaceC8753g) {
        C4498q c4498q;
        InterfaceC8753g interfaceC8753gMo18042F;
        if (interfaceC8753g instanceof C4499r) {
            return (C4499r) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C4499r c4499r = new C4499r();
        Hashtable hashtable = new Hashtable();
        c4499r.f22121a = hashtable;
        c4499r.f22122b = new Vector();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        while (enumerationMo18043G.hasMoreElements()) {
            Object objNextElement = enumerationMo18043G.nextElement();
            C8783q c8783q = C4498q.f22105d;
            if (objNextElement instanceof C4498q) {
                c4498q = (C4498q) objNextElement;
            } else if (objNextElement != null) {
                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(objNextElement);
                C4498q c4498q2 = new C4498q();
                if (abstractC8801wM18046D2.size() == 2) {
                    c4498q2.f22118a = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(0));
                    c4498q2.f22119b = false;
                    interfaceC8753gMo18042F = abstractC8801wM18046D2.mo18042F(1);
                } else {
                    if (abstractC8801wM18046D2.size() != 3) {
                        throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D2, new StringBuilder("Bad sequence size: ")));
                    }
                    c4498q2.f22118a = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(0));
                    c4498q2.f22119b = C8747e.m17962B(abstractC8801wM18046D2.mo18042F(1)).m17963C();
                    interfaceC8753gMo18042F = abstractC8801wM18046D2.mo18042F(2);
                }
                c4498q2.f22120c = AbstractC8786r.m18027B(interfaceC8753gMo18042F);
                c4498q = c4498q2;
            } else {
                c4498q = null;
            }
            C8783q c8783q2 = c4498q.f22118a;
            if (hashtable.containsKey(c8783q2) && !AbstractC1068h.m2669c("org.bouncycastle.x509.ignore_repeated_extensions")) {
                throw new IllegalArgumentException(AbstractC2834b.m8495l("repeated extension found: ", c8783q2));
            }
            hashtable.put(c8783q2, c4498q);
            c4499r.f22122b.addElement(c8783q2);
        }
        return c4499r;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        Vector vector = this.f22122b;
        C8756h c8756h = new C8756h(vector.size());
        Enumeration enumerationElements = vector.elements();
        while (enumerationElements.hasMoreElements()) {
            c8756h.m17969a((C4498q) this.f22121a.get((C8783q) enumerationElements.nextElement()));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: q */
    public final C4498q m11920q(C8783q c8783q) {
        return (C4498q) this.f22121a.get(c8783q);
    }
}
