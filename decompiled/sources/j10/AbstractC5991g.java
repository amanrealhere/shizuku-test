package j10;

import c10.C1384s;
import c10.C1396w;
import d30.C3849d;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import m00.AbstractC7036b;
import p410qz.C8783q;
import p625zz.InterfaceC13231d;

/* JADX INFO: renamed from: j10.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5991g {

    /* JADX INFO: renamed from: a */
    public static final Map f26840a;

    /* JADX INFO: renamed from: b */
    public static final Map f26841b;

    /* JADX INFO: renamed from: c */
    public static final Map f26842c;

    /* JADX INFO: renamed from: d */
    public static final C3849d f26843d;

    static {
        C3849d c3849d = new C3849d();
        c3849d.put("nistp256", InterfaceC13231d.f48528H);
        c3849d.put("nistp384", InterfaceC13231d.f48521A);
        c3849d.put("nistp521", InterfaceC13231d.f48522B);
        c3849d.put("nistk163", InterfaceC13231d.f48542b);
        c3849d.put("nistp192", InterfaceC13231d.f48527G);
        c3849d.put("nistp224", InterfaceC13231d.f48566z);
        c3849d.put("nistk233", InterfaceC13231d.f48559s);
        c3849d.put("nistb233", InterfaceC13231d.f48560t);
        c3849d.put("nistk283", InterfaceC13231d.f48553m);
        c3849d.put("nistk409", InterfaceC13231d.f48523C);
        c3849d.put("nistb409", InterfaceC13231d.f48524D);
        c3849d.put("nistt571", InterfaceC13231d.f48525E);
        f26841b = Collections.unmodifiableMap(c3849d);
        C3849d c3849d2 = new C3849d();
        String[][] strArr = {new String[]{"secp256r1", "nistp256"}, new String[]{"secp384r1", "nistp384"}, new String[]{"secp521r1", "nistp521"}, new String[]{"sect163k1", "nistk163"}, new String[]{"secp192r1", "nistp192"}, new String[]{"secp224r1", "nistp224"}, new String[]{"sect233k1", "nistk233"}, new String[]{"sect233r1", "nistb233"}, new String[]{"sect283k1", "nistk283"}, new String[]{"sect409k1", "nistk409"}, new String[]{"sect409r1", "nistb409"}, new String[]{"sect571k1", "nistt571"}};
        for (int i11 = 0; i11 != 12; i11++) {
            String[] strArr2 = strArr[i11];
            c3849d2.put(strArr2[0], strArr2[1]);
        }
        f26842c = Collections.unmodifiableMap(c3849d2);
        C3849d c3849d3 = new C3849d();
        Enumeration enumerationElements = AbstractC7036b.f30148e.elements();
        while (enumerationElements.hasMoreElements()) {
            String str = (String) enumerationElements.nextElement();
            c3849d3.put(AbstractC7036b.m15242e(str).m12421c(), str);
        }
        f26843d = c3849d3;
        C3849d c3849d4 = new C3849d();
        for (String str2 : f26841b.keySet()) {
            c3849d4.put((C8783q) f26841b.get(str2), str2);
        }
        f26840a = Collections.unmodifiableMap(c3849d4);
    }

    /* JADX INFO: renamed from: a */
    public static String m13705a(C1384s c1384s) {
        if (c1384s instanceof C1396w) {
            return (String) f26840a.get(((C1396w) c1384s).f5662s);
        }
        return (String) f26842c.get(f26843d.get(c1384s.f5640a));
    }
}
