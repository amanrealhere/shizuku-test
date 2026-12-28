package v30;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: v30.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10663d {

    /* JADX INFO: renamed from: c */
    public static final Map f42580c;

    /* JADX INFO: renamed from: a */
    public final int f42581a;

    /* JADX INFO: renamed from: b */
    public final String f42582b;

    static {
        HashMap map = new HashMap();
        AbstractC10177l0.m19455u(1, "XMSSMT_SHA2_20/2_256", m20009a(32, 16, 67, 20, 2, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(2, "XMSSMT_SHA2_20/4_256", m20009a(32, 16, 67, 20, 4, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(3, "XMSSMT_SHA2_40/2_256", m20009a(32, 16, 67, 40, 2, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(4, "XMSSMT_SHA2_40/4_256", m20009a(32, 16, 67, 40, 4, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(5, "XMSSMT_SHA2_40/8_256", m20009a(32, 16, 67, 40, 8, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(6, "XMSSMT_SHA2_60/3_256", m20009a(32, 16, 67, 60, 3, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(7, "XMSSMT_SHA2_60/6_256", m20009a(32, 16, 67, 60, 6, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(8, "XMSSMT_SHA2_60/12_256", m20009a(32, 16, 67, 60, 12, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(9, "XMSSMT_SHA2_20/2_512", m20009a(64, 16, 131, 20, 2, "SHA-512"), map);
        AbstractC10177l0.m19455u(10, "XMSSMT_SHA2_20/4_512", m20009a(64, 16, 131, 20, 4, "SHA-512"), map);
        AbstractC10177l0.m19455u(11, "XMSSMT_SHA2_40/2_512", m20009a(64, 16, 131, 40, 2, "SHA-512"), map);
        AbstractC10177l0.m19455u(12, "XMSSMT_SHA2_40/4_512", m20009a(64, 16, 131, 40, 4, "SHA-512"), map);
        AbstractC10177l0.m19455u(13, "XMSSMT_SHA2_40/8_512", m20009a(64, 16, 131, 40, 8, "SHA-512"), map);
        AbstractC10177l0.m19455u(14, "XMSSMT_SHA2_60/3_512", m20009a(64, 16, 131, 60, 3, "SHA-512"), map);
        AbstractC10177l0.m19455u(15, "XMSSMT_SHA2_60/6_512", m20009a(64, 16, 131, 60, 6, "SHA-512"), map);
        AbstractC10177l0.m19455u(16, "XMSSMT_SHA2_60/12_512", m20009a(64, 16, 131, 60, 12, "SHA-512"), map);
        AbstractC10177l0.m19455u(17, "XMSSMT_SHAKE_20/2_256", m20009a(32, 16, 67, 20, 2, "SHAKE128"), map);
        AbstractC10177l0.m19455u(18, "XMSSMT_SHAKE_20/4_256", m20009a(32, 16, 67, 20, 4, "SHAKE128"), map);
        AbstractC10177l0.m19455u(19, "XMSSMT_SHAKE_40/2_256", m20009a(32, 16, 67, 40, 2, "SHAKE128"), map);
        AbstractC10177l0.m19455u(20, "XMSSMT_SHAKE_40/4_256", m20009a(32, 16, 67, 40, 4, "SHAKE128"), map);
        AbstractC10177l0.m19455u(21, "XMSSMT_SHAKE_40/8_256", m20009a(32, 16, 67, 40, 8, "SHAKE128"), map);
        AbstractC10177l0.m19455u(22, "XMSSMT_SHAKE_60/3_256", m20009a(32, 16, 67, 60, 3, "SHAKE128"), map);
        AbstractC10177l0.m19455u(23, "XMSSMT_SHAKE_60/6_256", m20009a(32, 16, 67, 60, 6, "SHAKE128"), map);
        AbstractC10177l0.m19455u(24, "XMSSMT_SHAKE_60/12_256", m20009a(32, 16, 67, 60, 12, "SHAKE128"), map);
        AbstractC10177l0.m19455u(25, "XMSSMT_SHAKE_20/2_512", m20009a(64, 16, 131, 20, 2, "SHAKE256"), map);
        AbstractC10177l0.m19455u(26, "XMSSMT_SHAKE_20/4_512", m20009a(64, 16, 131, 20, 4, "SHAKE256"), map);
        AbstractC10177l0.m19455u(27, "XMSSMT_SHAKE_40/2_512", m20009a(64, 16, 131, 40, 2, "SHAKE256"), map);
        AbstractC10177l0.m19455u(28, "XMSSMT_SHAKE_40/4_512", m20009a(64, 16, 131, 40, 4, "SHAKE256"), map);
        AbstractC10177l0.m19455u(29, "XMSSMT_SHAKE_40/8_512", m20009a(64, 16, 131, 40, 8, "SHAKE256"), map);
        AbstractC10177l0.m19455u(30, "XMSSMT_SHAKE_60/3_512", m20009a(64, 16, 131, 60, 3, "SHAKE256"), map);
        AbstractC10177l0.m19455u(31, "XMSSMT_SHAKE_60/6_512", m20009a(64, 16, 131, 60, 6, "SHAKE256"), map);
        AbstractC10177l0.m19455u(32, "XMSSMT_SHAKE_60/12_512", m20009a(64, 16, 131, 60, 12, "SHAKE256"), map);
        AbstractC10177l0.m19455u(33, "XMSSMT_SHA2_20/2_192", m20009a(24, 16, 51, 20, 2, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(34, "XMSSMT_SHA2_20/4_192", m20009a(24, 16, 51, 20, 4, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(35, "XMSSMT_SHA2_40/2_192", m20009a(24, 16, 51, 40, 2, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(36, "XMSSMT_SHA2_40/4_192", m20009a(24, 16, 51, 40, 4, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(37, "XMSSMT_SHA2_40/8_192", m20009a(24, 16, 51, 40, 8, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(38, "XMSSMT_SHA2_60/3_192", m20009a(24, 16, 51, 60, 3, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(39, "XMSSMT_SHA2_60/6_192", m20009a(24, 16, 51, 60, 6, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(40, "XMSSMT_SHA2_60/12_192", m20009a(24, 16, 51, 60, 12, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), map);
        AbstractC10177l0.m19455u(41, "XMSSMT_SHAKE256_20/2_256", m20009a(32, 16, 67, 20, 2, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(42, "XMSSMT_SHAKE256_20/4_256", m20009a(32, 16, 67, 20, 4, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(43, "XMSSMT_SHAKE256_40/2_256", m20009a(32, 16, 67, 40, 2, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(44, "XMSSMT_SHAKE256_40/4_256", m20009a(32, 16, 67, 40, 4, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(45, "XMSSMT_SHAKE256_40/8_256", m20009a(32, 16, 67, 40, 8, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(46, "XMSSMT_SHAKE256_60/3_256", m20009a(32, 16, 67, 60, 3, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(47, "XMSSMT_SHAKE256_60/6_256", m20009a(32, 16, 67, 60, 6, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(48, "XMSSMT_SHAKE256_60/12_256", m20009a(32, 16, 67, 60, 12, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(49, "XMSSMT_SHAKE256_20/2_192", m20009a(24, 16, 51, 20, 2, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(50, "XMSSMT_SHAKE256_20/4_192", m20009a(24, 16, 51, 20, 4, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(51, "XMSSMT_SHAKE256_40/2_192", m20009a(24, 16, 51, 40, 2, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(52, "XMSSMT_SHAKE256_40/4_192", m20009a(24, 16, 51, 40, 4, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(53, "XMSSMT_SHAKE256_40/8_192", m20009a(24, 16, 51, 40, 8, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(54, "XMSSMT_SHAKE256_60/3_192", m20009a(24, 16, 51, 60, 3, "SHAKE256-LEN"), map);
        AbstractC10177l0.m19455u(55, "XMSSMT_SHAKE256_60/6_192", m20009a(24, 16, 51, 60, 6, "SHAKE256-LEN"), map);
        map.put(m20009a(24, 16, 51, 60, 12, "SHAKE256-LEN"), new C10663d(56, "XMSSMT_SHAKE256_60/12_192"));
        f42580c = Collections.unmodifiableMap(map);
    }

    public C10663d(int i11, String str) {
        this.f42581a = i11;
        this.f42582b = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m20009a(int i11, int i12, int i13, int i14, int i15, String str) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14 + "-" + i15;
    }

    public final String toString() {
        return this.f42582b;
    }
}
