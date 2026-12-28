package t20;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import f00.InterfaceC4496o0;
import java.util.HashMap;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: t20.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9710a {

    /* JADX INFO: renamed from: a */
    public static final HashMap f40080a;

    static {
        HashMap map = new HashMap();
        f40080a = map;
        map.put("SHA-1", InterfaceC4496o0.f22084l);
        map.put("SHA-224", InterfaceC11575d.f44757d);
        map.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, InterfaceC11575d.f44751a);
        map.put("SHA-384", InterfaceC11575d.f44753b);
        map.put("SHA-512", InterfaceC11575d.f44755c);
        map.put("SHA-512/224", InterfaceC11575d.f44759e);
        map.put("SHA-512/256", InterfaceC11575d.f44761f);
        map.put("SHA3-224", InterfaceC11575d.f44763g);
        map.put("SHA3-256", InterfaceC11575d.f44765h);
        map.put("SHA3-384", InterfaceC11575d.f44767i);
        map.put("SHA3-512", InterfaceC11575d.f44769j);
        map.put("SHAKE128", InterfaceC11575d.f44771k);
        map.put("SHAKE256", InterfaceC11575d.f44773l);
    }

    /* JADX INFO: renamed from: a */
    public static C8783q m18992a(String str) {
        HashMap map = f40080a;
        if (map.containsKey(str)) {
            return (C8783q) map.get(str);
        }
        throw new IllegalArgumentException(AbstractC2834b.m8492i("unrecognised digest algorithm: ", str));
    }
}
