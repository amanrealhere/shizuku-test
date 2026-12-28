package p484uq;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.security.MessageDigest;
import java.util.Base64;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p376pp.C8250i;
import p566xx.C12163m;

/* JADX INFO: renamed from: uq.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10398d {

    /* JADX INFO: renamed from: a */
    public static final C12163m f41632a = new C12163m("^[0-9a-f]{10}$");

    /* JADX INFO: renamed from: a */
    public static String m19637a(RekorKey rekorKey) throws C8250i {
        String rekorVkBase64 = rekorKey.getRekorVk();
        AbstractC6405j.m14278f(rekorVkBase64, "rekorVkBase64");
        try {
            byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(Base64.getDecoder().decode(rekorVkBase64));
            AbstractC6405j.m14275c(bArrDigest);
            String strSubstring = AbstractC7329l.m15670D(bArrDigest, "", new C10397c(0), 30).substring(0, 10);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            if (f41632a.m21642d(strSubstring)) {
                return strSubstring;
            }
            throw new IllegalArgumentException("short_rekor_key_id must match ^[0-9a-f]{10}$: ".concat(strSubstring).toString());
        } catch (IllegalArgumentException e2) {
            throw new C8250i(AbstractC2834b.m8492i("Rekor public key is not valid Base64: ", e2.getMessage()), 0);
        }
    }
}
