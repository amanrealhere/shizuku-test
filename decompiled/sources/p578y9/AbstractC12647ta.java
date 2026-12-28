package p578y9;

import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p376pp.C8250i;
import p484uq.C10397c;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.ta */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12647ta {
    /* JADX INFO: renamed from: a */
    public static void m22165a(byte[] data, TufFileMeta expected) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(expected, "expected");
        if (expected.getLength() <= 0 || data.length == expected.getLength()) {
            if (expected.getHashes().isEmpty()) {
                return;
            }
            m22167c(data, expected.getHashes());
        } else {
            throw new C8250i("Length mismatch: expected " + expected.getLength() + ", got " + data.length, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22166b(byte[] data, TufTargetInfo expected) throws C8250i {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(expected, "expected");
        if (expected.getLength() <= 0 || data.length == expected.getLength()) {
            if (expected.getHashes().isEmpty()) {
                throw new C8250i("Missing hash digests for target verification", 0);
            }
            m22167c(data, expected.getHashes());
        } else {
            throw new C8250i("Length mismatch: expected " + expected.getLength() + ", got " + data.length, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22167c(byte[] bArr, Map map) throws C8250i {
        String str;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("sha256")) {
                str = AttestationUtils.PUBKEY_DIGEST_ALGORITHM;
            } else {
                if (!lowerCase.equals("sha512")) {
                    throw new C8250i("Unsupported hash algorithm: ".concat(str2), 0);
                }
                str = "SHA-512";
            }
            byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArr);
            AbstractC6405j.m14275c(bArrDigest);
            String strM15670D = AbstractC7329l.m15670D(bArrDigest, "", new C10397c(6), 30);
            if (!AbstractC12172v.m21687h(strM15670D, str3, true)) {
                StringBuilder sbM17555p = AbstractC8471a.m17555p("Hash mismatch for ", str2, ": expected ", str3, ", got ");
                sbM17555p.append(strM15670D);
                throw new C8250i(sbM17555p.toString(), 0);
            }
        }
    }
}
