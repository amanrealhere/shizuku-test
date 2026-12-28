package p578y9;

import com.samsung.android.security.keystore.AttestationUtils;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: y9.u0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12655u0 {
    /* JADX INFO: renamed from: a */
    public static C8783q m22176a(String str) {
        if (str.equals(AttestationUtils.PUBKEY_DIGEST_ALGORITHM)) {
            return InterfaceC11575d.f44751a;
        }
        if (str.equals("SHA-512")) {
            return InterfaceC11575d.f44755c;
        }
        if (str.equals("SHAKE128")) {
            return InterfaceC11575d.f44771k;
        }
        if (str.equals("SHAKE256")) {
            return InterfaceC11575d.f44773l;
        }
        if (str.equals("SHAKE256-LEN")) {
            return InterfaceC11575d.f44783q;
        }
        throw new IllegalArgumentException("unrecognized digest: ".concat(str));
    }
}
