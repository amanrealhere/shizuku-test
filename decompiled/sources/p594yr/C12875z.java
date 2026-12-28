package p594yr;

import java.util.List;
import java.util.Map;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8635i1;
import p403qr.C8668t1;
import p430rr.AbstractC9027h5;
import p430rr.C9144z0;
import p474u9.AbstractC10278u8;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C12875z extends AbstractC8658q0 {
    /* JADX INFO: renamed from: Q */
    public static C8635i1 m22367Q(Map map) {
        Long lValueOf;
        List list = null;
        if (map.containsKey("subsetSize")) {
            Object obj = map.get("subsetSize");
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                long jLongValue = d11.longValue();
                if (jLongValue != d11.doubleValue()) {
                    throw new ClassCastException("Number expected to be long: " + d11);
                }
                lValueOf = Long.valueOf(jLongValue);
            } else {
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a long integer", obj, "subsetSize"));
                }
                try {
                    lValueOf = Long.valueOf(Long.parseLong((String) obj));
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a long integer", obj, "subsetSize"));
                }
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return new C8635i1(C8668t1.f36457m.m17841h("Subset size missing in random_subsetting_experimental, LB policy config=" + map));
        }
        List listM18329d = AbstractC9027h5.m18329d("childPolicy", map);
        if (listM18329d != null) {
            AbstractC9027h5.m18326a(listM18329d);
            list = listM18329d;
        }
        C8635i1 c8635i1M22353O = C12855f.m22353O(list);
        C8668t1 c8668t1 = c8635i1M22353O.f36383a;
        if (c8668t1 != null) {
            return new C8635i1(C8668t1.f36457m.m17841h("Failed to parse child in random_subsetting_experimental, LB policy config=" + map).m17840g(c8668t1.m17837a()));
        }
        long jLongValue2 = lValueOf.longValue();
        AbstractC12580pf.m22108e(jLongValue2 > 0, "Subset size must be greater than 0");
        int iM19544a = AbstractC10278u8.m19544a(jLongValue2);
        Object obj2 = c8635i1M22353O.f36384b;
        AbstractC12580pf.m22112i(obj2, "childConfig");
        AbstractC12580pf.m22117n("Subset size must be set before building the config", ((long) iM19544a) != 0);
        return new C8635i1(new C12874y(iM19544a, obj2));
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "random_subsetting_experimental";
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: P */
    public final C8635i1 mo13234P(Map map) {
        try {
            return m22367Q(map);
        } catch (RuntimeException e2) {
            return new C8635i1(C8668t1.f36457m.m17840g(e2).m17841h("Failed parsing configuration for random_subsetting_experimental"));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return new C9144z0(abstractC8618d);
    }
}
