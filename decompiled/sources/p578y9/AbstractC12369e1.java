package p578y9;

import com.sec.spac.core.domain.model.Nonce;
import com.sec.spac.core.domain.model.TpmEvidence;
import g10.C5031p;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p099dq.AbstractC4012c;
import p376pp.C8251j;

/* JADX INFO: renamed from: y9.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12369e1 {
    /* JADX INFO: renamed from: a */
    public static boolean m21896a(C5031p c5031p, byte[] reportDataProtoDeterministic, Nonce nonce, TpmEvidence tpmEvidence) throws NoSuchAlgorithmException, C8251j {
        byte[] encoded;
        AbstractC6405j.m14278f(reportDataProtoDeterministic, "reportDataProtoDeterministic");
        byte[] bArrM21927b = AbstractC12405g1.m21927b(tpmEvidence);
        if (tpmEvidence == null || tpmEvidence.getEkCertificateDer().length == 0) {
            encoded = new byte[0];
        } else {
            encoded = AbstractC12405g1.m21926a(tpmEvidence.getEkCertificateDer()).getPublicKey().getEncoded();
            AbstractC6405j.m14277e(encoded, "getEncoded(...)");
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
        if (nonce != null) {
            messageDigest.update(nonce.getValue());
            messageDigest.update(nonce.getIat());
        }
        messageDigest.update(reportDataProtoDeterministic);
        messageDigest.update(bArrM21927b);
        messageDigest.update(encoded);
        boolean zEquals = Arrays.equals(AbstractC7329l.m15697n(520, 584, (byte[]) c5031p.f23750f), messageDigest.digest());
        if (!zEquals) {
            AbstractC4012c.m11454f("ReportDataBindingVerifier", "report data binding mismatch", null);
        }
        return zEquals;
    }
}
