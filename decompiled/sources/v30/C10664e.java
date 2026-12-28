package v30;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: v30.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10664e {

    /* JADX INFO: renamed from: c */
    public static final Map f42583c;

    /* JADX INFO: renamed from: a */
    public final int f42584a;

    /* JADX INFO: renamed from: b */
    public final String f42585b;

    static {
        HashMap map = new HashMap();
        AbstractC10177l0.m19433A(1, "XMSS_SHA2_10_256", m20010a(32, 16, 67, 10, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(2, "XMSS_SHA2_16_256", m20010a(32, 16, 67, 16, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(3, "XMSS_SHA2_20_256", m20010a(32, 16, 67, 20, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(4, "XMSS_SHA2_10_512", m20010a(64, 16, 131, 10, "SHA-512"), map);
        AbstractC10177l0.m19433A(5, "XMSS_SHA2_16_512", m20010a(64, 16, 131, 16, "SHA-512"), map);
        AbstractC10177l0.m19433A(6, "XMSS_SHA2_20_512", m20010a(64, 16, 131, 20, "SHA-512"), map);
        AbstractC10177l0.m19433A(7, "XMSS_SHAKE_10_256", m20010a(32, 16, 67, 10, "SHAKE128"), map);
        AbstractC10177l0.m19433A(8, "XMSS_SHAKE_16_256", m20010a(32, 16, 67, 16, "SHAKE128"), map);
        AbstractC10177l0.m19433A(9, "XMSS_SHAKE_20_256", m20010a(32, 16, 67, 20, "SHAKE128"), map);
        AbstractC10177l0.m19433A(10, "XMSS_SHAKE_10_512", m20010a(64, 16, 131, 10, "SHAKE256"), map);
        AbstractC10177l0.m19433A(11, "XMSS_SHAKE_16_512", m20010a(64, 16, 131, 16, "SHAKE256"), map);
        AbstractC10177l0.m19433A(12, "XMSS_SHAKE_20_512", m20010a(64, 16, 131, 20, "SHAKE256"), map);
        AbstractC10177l0.m19433A(13, "XMSS_SHA2_10_192", m20010a(24, 16, 51, 10, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(14, "XMSS_SHA2_16_192", m20010a(24, 16, 51, 16, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(15, "XMSS_SHA2_20_192", m20010a(24, 16, 51, 20, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19433A(16, "XMSS_SHAKE256_10_256", m20010a(32, 16, 67, 10, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19433A(17, "XMSS_SHAKE256_16_256", m20010a(32, 16, 67, 16, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19433A(18, "XMSS_SHAKE256_20_256", m20010a(32, 16, 67, 20, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19433A(19, "XMSS_SHAKE256_10_192", m20010a(24, 16, 51, 10, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19433A(20, "XMSS_SHAKE256_16_192", m20010a(24, 16, 51, 16, "SHAKE256-LEN"), map);
        map.put(m20010a(24, 16, 51, 20, "SHAKE256-LEN"), new C10664e(21, "XMSS_SHAKE256_20_192"));
        f42583c = Collections.unmodifiableMap(map);
    }

    public C10664e(int i11, String str) {
        this.f42584a = i11;
        this.f42585b = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m20010a(int i11, int i12, int i13, int i14, String str) {
        return str + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14;
    }

    public final String toString() {
        return this.f42585b;
    }
}
