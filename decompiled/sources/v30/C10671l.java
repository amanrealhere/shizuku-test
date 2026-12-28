package v30;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: v30.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10671l {

    /* JADX INFO: renamed from: b */
    public static final Map f42601b;

    /* JADX INFO: renamed from: a */
    public final String f42602a;

    static {
        HashMap map = new HashMap();
        map.put(m20015a(32, 67, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), new C10671l(16777217, "WOTSP_SHA2-256_W16"));
        map.put(m20015a(64, 131, "SHA-512"), new C10671l(33554434, "WOTSP_SHA2-512_W16"));
        map.put(m20015a(32, 67, "SHAKE128"), new C10671l(50331651, "WOTSP_SHAKE128_W16"));
        map.put(m20015a(64, 131, "SHAKE256"), new C10671l(67108868, "WOTSP_SHAKE256_W16"));
        map.put(m20015a(24, 51, AttestationUtils.PUBKEY_DIGEST_ALGORITHM), new C10671l(83886085, "WOTSP_SHA2-192_W16"));
        map.put(m20015a(32, 67, "SHAKE256-LEN"), new C10671l(100663302, "WOTSP_SHAKE256_256_W16"));
        map.put(m20015a(24, 51, "SHAKE256-LEN"), new C10671l(117440519, "WOTSP_SHAKE256_192_W16"));
        f42601b = Collections.unmodifiableMap(map);
    }

    public C10671l(int i11, String str) {
        this.f42602a = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m20015a(int i11, int i12, String str) {
        return str + "-" + i11 + "-16-" + i12;
    }

    public final String toString() {
        return this.f42602a;
    }
}
