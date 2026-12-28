package p430rr;

import androidx.fragment.app.C0468m0;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p316n5.C7480a;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: rr.b3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8983b3 {

    /* JADX INFO: renamed from: a */
    public final C9146z2 f37334a;

    /* JADX INFO: renamed from: b */
    public final Map f37335b;

    /* JADX INFO: renamed from: c */
    public final Map f37336c;

    /* JADX INFO: renamed from: d */
    public final C9130w4 f37337d;

    /* JADX INFO: renamed from: e */
    public final Object f37338e;

    /* JADX INFO: renamed from: f */
    public final Map f37339f;

    public C8983b3(C9146z2 c9146z2, HashMap map, HashMap map2, C9130w4 c9130w4, Object obj, Map map3) {
        this.f37334a = c9146z2;
        this.f37335b = AbstractC8471a.m17559t(map);
        this.f37336c = AbstractC8471a.m17559t(map2);
        this.f37337d = c9130w4;
        this.f37338e = obj;
        this.f37339f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    /* JADX INFO: renamed from: a */
    public static C8983b3 m18270a(Map map, boolean z9, int i11, int i12, Object obj) {
        C9130w4 c9130w4;
        Map mapM18335j;
        C9130w4 c9130w5;
        if (z9) {
            if (map == null || (mapM18335j = AbstractC9027h5.m18335j("retryThrottling", map)) == null) {
                c9130w5 = null;
            } else {
                float fFloatValue = AbstractC9027h5.m18333h("maxTokens", mapM18335j).floatValue();
                float fFloatValue2 = AbstractC9027h5.m18333h("tokenRatio", mapM18335j).floatValue();
                AbstractC12580pf.m22117n("maxToken should be greater than zero", fFloatValue > 0.0f);
                AbstractC12580pf.m22117n("tokenRatio should be greater than zero", fFloatValue2 > 0.0f);
                c9130w5 = new C9130w4(fFloatValue, fFloatValue2);
            }
            c9130w4 = c9130w5;
        } else {
            c9130w4 = null;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map mapM18335j2 = map == null ? null : AbstractC9027h5.m18335j("healthCheckConfig", map);
        List<Map> listM18329d = AbstractC9027h5.m18329d("methodConfig", map);
        if (listM18329d == null) {
            listM18329d = null;
        } else {
            AbstractC9027h5.m18326a(listM18329d);
        }
        if (listM18329d == null) {
            return new C8983b3(null, map2, map3, c9130w4, obj, mapM18335j2);
        }
        C9146z2 c9146z2 = null;
        for (Map map4 : listM18329d) {
            C9146z2 c9146z3 = new C9146z2(map4, z9, i11, i12);
            List<Map> listM18329d2 = AbstractC9027h5.m18329d("name", map4);
            if (listM18329d2 == null) {
                listM18329d2 = null;
            } else {
                AbstractC9027h5.m18326a(listM18329d2);
            }
            if (listM18329d2 != null && !listM18329d2.isEmpty()) {
                for (Map map5 : listM18329d2) {
                    String strM18336k = AbstractC9027h5.m18336k(ServiceManagerUtil.PHOTO_EDIT_EXTRA_SERVICE_KEY, map5);
                    String strM18336k2 = AbstractC9027h5.m18336k("method", map5);
                    if (AbstractC12562of.m22086a(strM18336k)) {
                        AbstractC12580pf.m22106c("missing service name for method %s", strM18336k2, AbstractC12562of.m22086a(strM18336k2));
                        AbstractC12580pf.m22106c("Duplicate default method config in service config %s", map, c9146z2 == null);
                        c9146z2 = c9146z3;
                    } else if (AbstractC12562of.m22086a(strM18336k2)) {
                        AbstractC12580pf.m22106c("Duplicate service %s", strM18336k, !map3.containsKey(strM18336k));
                        map3.put(strM18336k, c9146z3);
                    } else {
                        String strM16004a = C7480a.m16004a(strM18336k, strM18336k2);
                        AbstractC12580pf.m22106c("Duplicate method name %s", strM16004a, !map2.containsKey(strM16004a));
                        map2.put(strM16004a, c9146z3);
                    }
                }
            }
        }
        return new C8983b3(c9146z2, map2, map3, c9130w4, obj, mapM18335j2);
    }

    /* JADX INFO: renamed from: b */
    public final C8976a3 m18271b() {
        if (this.f37336c.isEmpty() && this.f37335b.isEmpty() && this.f37334a == null) {
            return null;
        }
        return new C8976a3(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8983b3.class == obj.getClass()) {
            C8983b3 c8983b3 = (C8983b3) obj;
            if (Objects.equals(this.f37334a, c8983b3.f37334a) && Objects.equals(this.f37335b, c8983b3.f37335b) && Objects.equals(this.f37336c, c8983b3.f37336c) && Objects.equals(this.f37337d, c8983b3.f37337d) && Objects.equals(this.f37338e, c8983b3.f37338e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f37334a, this.f37335b, this.f37336c, this.f37337d, this.f37338e);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37334a, "defaultMethodConfig");
        c0468m0M22073b.m1372j(this.f37335b, "serviceMethodMap");
        c0468m0M22073b.m1372j(this.f37336c, "serviceMap");
        c0468m0M22073b.m1372j(this.f37337d, "retryThrottling");
        c0468m0M22073b.m1372j(this.f37338e, "loadBalancingConfig");
        return c0468m0M22073b.toString();
    }
}
