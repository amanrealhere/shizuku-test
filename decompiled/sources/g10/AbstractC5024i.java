package g10;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: g10.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5024i {

    /* JADX INFO: renamed from: a */
    public static final Map f23694a;

    static {
        HashMap map = new HashMap();
        map.put("RIPEMD128", 13004);
        map.put("RIPEMD160", 12748);
        map.put("SHA-1", 13260);
        map.put("SHA-224", 14540);
        map.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, 13516);
        map.put("SHA-384", 14028);
        map.put("SHA-512", 13772);
        map.put("SHA-512/224", 14796);
        map.put("SHA-512/256", 15052);
        map.put("Whirlpool", 14284);
        f23694a = Collections.unmodifiableMap(map);
    }
}
