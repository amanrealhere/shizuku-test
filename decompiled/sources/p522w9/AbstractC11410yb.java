package p522w9;

import ao.C0714t;
import ao.C0715u;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: w9.yb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11410yb {
    /* JADX INFO: renamed from: a */
    public static PublicMetadata m20678a(AbstractC3458i abstractC3458i) {
        C0715u c0715uM2200z = C0715u.m2200z(abstractC3458i);
        String strM2203x = c0715uM2200z.m2203x();
        AbstractC6405j.m14277e(strM2203x, "getTokenValidationPolicyId(...)");
        C3520y1 c3520y1M2202w = c0715uM2200z.m2202w();
        AbstractC6405j.m14277e(c3520y1M2202w, "getExpiresAtSeconds(...)");
        String strM2201v = c0715uM2200z.m2201v();
        AbstractC6405j.m14277e(strM2201v, "getAppId(...)");
        return new PublicMetadata(strM2203x, c3520y1M2202w, strM2201v);
    }

    /* JADX INFO: renamed from: b */
    public static C3454h m20679b(PublicMetadata publicMetadata) {
        AbstractC6405j.m14278f(publicMetadata, "publicMetadata");
        C0714t c0714tM2199y = C0715u.m2199y();
        c0714tM2199y.m2195i(publicMetadata.getTokenValidationPolicyId());
        c0714tM2199y.m2194g(publicMetadata.getExpiresAtSeconds());
        c0714tM2199y.m2193f(publicMetadata.getAppId());
        byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
        AbstractC6405j.m14277e(c3454hM10582h, "copyFrom(...)");
        return c3454hM10582h;
    }
}
