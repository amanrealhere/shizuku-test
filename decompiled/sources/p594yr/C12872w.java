package p594yr;

import java.util.List;
import java.util.Map;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8635i1;
import p403qr.C8668t1;
import p403qr.EnumC8665s1;
import p430rr.AbstractC9023h1;
import p430rr.AbstractC9027h5;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C12872w extends AbstractC8658q0 {
    /* JADX INFO: renamed from: Q */
    public static C8635i1 m22366Q(Map map) {
        Long lM18337l = AbstractC9027h5.m18337l("interval", map);
        Long lM18337l2 = AbstractC9027h5.m18337l("baseEjectionTime", map);
        Long lM18337l3 = AbstractC9027h5.m18337l("maxEjectionTime", map);
        Integer numM18334i = AbstractC9027h5.m18334i("maxEjectionPercentage", map);
        C12864o c12864o = new C12864o();
        c12864o.f47599a = 10000000000L;
        c12864o.f47600b = 30000000000L;
        c12864o.f47601c = 300000000000L;
        c12864o.f47602d = 10;
        if (lM18337l != null) {
            c12864o.f47599a = lM18337l.longValue();
        }
        if (lM18337l2 != null) {
            c12864o.f47600b = lM18337l2.longValue();
        }
        if (lM18337l3 != null) {
            c12864o.f47601c = lM18337l3.longValue();
        }
        if (numM18334i != null) {
            c12864o.f47602d = numM18334i.intValue();
        }
        Map mapM18335j = AbstractC9027h5.m18335j("successRateEjection", map);
        if (mapM18335j != null) {
            C12865p c12865p = new C12865p();
            c12865p.f47606a = 1900;
            c12865p.f47607b = 100;
            c12865p.f47608c = 5;
            c12865p.f47609d = 100;
            Integer numM18334i2 = AbstractC9027h5.m18334i("stdevFactor", mapM18335j);
            Integer numM18334i3 = AbstractC9027h5.m18334i("enforcementPercentage", mapM18335j);
            Integer numM18334i4 = AbstractC9027h5.m18334i("minimumHosts", mapM18335j);
            Integer numM18334i5 = AbstractC9027h5.m18334i("requestVolume", mapM18335j);
            if (numM18334i2 != null) {
                c12865p.f47606a = numM18334i2.intValue();
            }
            if (numM18334i3 != null) {
                int iIntValue = numM18334i3.intValue();
                AbstractC12580pf.m22107d(iIntValue >= 0 && iIntValue <= 100);
                c12865p.f47607b = iIntValue;
            }
            if (numM18334i4 != null) {
                int iIntValue2 = numM18334i4.intValue();
                AbstractC12580pf.m22107d(iIntValue2 >= 0);
                c12865p.f47608c = iIntValue2;
            }
            if (numM18334i5 != null) {
                int iIntValue3 = numM18334i5.intValue();
                AbstractC12580pf.m22107d(iIntValue3 >= 0);
                c12865p.f47609d = iIntValue3;
            }
            C12865p c12865p2 = new C12865p();
            c12865p2.f47606a = c12865p.f47606a;
            c12865p2.f47607b = c12865p.f47607b;
            c12865p2.f47608c = c12865p.f47608c;
            c12865p2.f47609d = c12865p.f47609d;
            c12864o.f47603e = c12865p2;
        }
        Map mapM18335j2 = AbstractC9027h5.m18335j("failurePercentageEjection", map);
        if (mapM18335j2 != null) {
            C12865p c12865p3 = new C12865p();
            c12865p3.f47606a = 85;
            c12865p3.f47607b = 100;
            c12865p3.f47608c = 5;
            c12865p3.f47609d = 50;
            Integer numM18334i6 = AbstractC9027h5.m18334i("threshold", mapM18335j2);
            Integer numM18334i7 = AbstractC9027h5.m18334i("enforcementPercentage", mapM18335j2);
            Integer numM18334i8 = AbstractC9027h5.m18334i("minimumHosts", mapM18335j2);
            Integer numM18334i9 = AbstractC9027h5.m18334i("requestVolume", mapM18335j2);
            if (numM18334i6 != null) {
                int iIntValue4 = numM18334i6.intValue();
                AbstractC12580pf.m22107d(iIntValue4 >= 0 && iIntValue4 <= 100);
                c12865p3.f47606a = iIntValue4;
            }
            if (numM18334i7 != null) {
                int iIntValue5 = numM18334i7.intValue();
                AbstractC12580pf.m22107d(iIntValue5 >= 0 && iIntValue5 <= 100);
                c12865p3.f47607b = iIntValue5;
            }
            if (numM18334i8 != null) {
                int iIntValue6 = numM18334i8.intValue();
                AbstractC12580pf.m22107d(iIntValue6 >= 0);
                c12865p3.f47608c = iIntValue6;
            }
            if (numM18334i9 != null) {
                int iIntValue7 = numM18334i9.intValue();
                AbstractC12580pf.m22107d(iIntValue7 >= 0);
                c12865p3.f47609d = iIntValue7;
            }
            C12865p c12865p4 = new C12865p();
            c12865p4.f47606a = c12865p3.f47606a;
            c12865p4.f47607b = c12865p3.f47607b;
            c12865p4.f47608c = c12865p3.f47608c;
            c12865p4.f47609d = c12865p3.f47609d;
            c12864o.f47604f = c12865p4;
        }
        List listM18329d = AbstractC9027h5.m18329d("childPolicy", map);
        if (listM18329d == null) {
            listM18329d = null;
        } else {
            AbstractC9027h5.m18326a(listM18329d);
        }
        C8635i1 c8635i1M22353O = C12855f.m22353O(listM18329d);
        C8668t1 c8668t1 = c8635i1M22353O.f36383a;
        if (c8668t1 != null) {
            return new C8635i1(AbstractC9023h1.m18321h(EnumC8665s1.UNAVAILABLE, "Failed to parse child in outlier_detection_experimental", c8668t1));
        }
        Object obj = c8635i1M22353O.f36384b;
        AbstractC12580pf.m22118o(obj != null);
        c12864o.f47605g = obj;
        AbstractC12580pf.m22118o(obj != null);
        return new C8635i1(new C12866q(c12864o));
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "outlier_detection_experimental";
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: P */
    public final C8635i1 mo13234P(Map map) {
        try {
            return m22366Q(map);
        } catch (RuntimeException e2) {
            return new C8635i1(C8668t1.f36457m.m17840g(e2).m17841h("Failed parsing configuration for outlier_detection_experimental"));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return new C12871v(abstractC8618d);
    }
}
