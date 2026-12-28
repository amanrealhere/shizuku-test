package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import p461tq.C9854p;

/* JADX INFO: renamed from: y9.m1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12512m1 {
    /* JADX INFO: renamed from: a */
    public static C9854p m22028a(String name, RekorKey rekorKey) {
        int i11;
        byte[] bArrDecode = Base64.getDecoder().decode(rekorKey.getRekorVk());
        String lowerCase = rekorKey.getRekorVkAlgo().toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("ed25519")) {
            i11 = 1;
        } else {
            if (!lowerCase.equals("pkix_ecdsa_p256_sha_256")) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("unsupported rekorVkAlgo: ", rekorKey.getRekorVkAlgo()));
            }
            i11 = 2;
        }
        int i12 = i11;
        AbstractC6405j.m14275c(bArrDecode);
        Instant validFrom = rekorKey.getValidFrom();
        AbstractC6405j.m14278f(name, "name");
        return new C9854p(name, C7247b.m15591x(bArrDecode, name, i12), i12, bArrDecode, validFrom);
    }
}
