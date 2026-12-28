package d20;

import a00.InterfaceC0005c;
import com.samsung.android.security.keystore.AttestationUtils;
import f00.C4469b;
import java.util.HashMap;
import p10.InterfaceC8104a;
import p410qz.C8783q;
import p410qz.C8799v0;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import r10.InterfaceC8823a;
import t10.InterfaceC9705c;
import tz.InterfaceC9928a;
import uz.InterfaceC10491b;
import w10.InterfaceC10920b;

/* JADX INFO: renamed from: d20.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3823c {

    /* JADX INFO: renamed from: a */
    public static final HashMap f20312a;

    static {
        HashMap map = new HashMap();
        f20312a = map;
        HashMap map2 = new HashMap();
        map.put(InterfaceC12916o.f47776p1, "MD2");
        map.put(InterfaceC12916o.f47777q1, "MD4");
        map.put(InterfaceC12916o.f47778r1, "MD5");
        C8783q c8783q = InterfaceC10920b.f43526f;
        map.put(c8783q, "SHA-1");
        C8783q c8783q2 = InterfaceC11575d.f44757d;
        map.put(c8783q2, "SHA-224");
        C8783q c8783q3 = InterfaceC11575d.f44751a;
        map.put(c8783q3, AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        C8783q c8783q4 = InterfaceC11575d.f44753b;
        map.put(c8783q4, "SHA-384");
        C8783q c8783q5 = InterfaceC11575d.f44755c;
        map.put(c8783q5, "SHA-512");
        map.put(InterfaceC11575d.f44759e, "SHA-512(224)");
        map.put(InterfaceC11575d.f44761f, "SHA-512(256)");
        map.put(InterfaceC0005c.f9b, "RIPEMD-128");
        map.put(InterfaceC0005c.f8a, "RIPEMD-160");
        map.put(InterfaceC0005c.f10c, "RIPEMD-256");
        map.put(InterfaceC8823a.f36791b, "RIPEMD-128");
        map.put(InterfaceC8823a.f36790a, "RIPEMD-160");
        map.put(InterfaceC9928a.f40633a, "GOST3411");
        map.put(InterfaceC8104a.f34272a, "Tiger");
        map.put(InterfaceC8823a.f36792c, "Whirlpool");
        C8783q c8783q6 = InterfaceC11575d.f44763g;
        map.put(c8783q6, "SHA3-224");
        C8783q c8783q7 = InterfaceC11575d.f44765h;
        map.put(c8783q7, "SHA3-256");
        C8783q c8783q8 = InterfaceC11575d.f44767i;
        map.put(c8783q8, "SHA3-384");
        C8783q c8783q9 = InterfaceC11575d.f44769j;
        map.put(c8783q9, "SHA3-512");
        map.put(InterfaceC11575d.f44771k, "SHAKE128");
        map.put(InterfaceC11575d.f44773l, "SHAKE256");
        map.put(InterfaceC10491b.f41969u, "SM3");
        C8783q c8783q10 = InterfaceC9705c.f40062s;
        map.put(c8783q10, "BLAKE3-256");
        map2.put("SHA-1", new C4469b(c8783q, C8799v0.f36735b));
        map2.put("SHA-224", new C4469b(c8783q2));
        map2.put("SHA224", new C4469b(c8783q2));
        map2.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, new C4469b(c8783q3));
        map2.put("SHA256", new C4469b(c8783q3));
        map2.put("SHA-384", new C4469b(c8783q4));
        map2.put("SHA384", new C4469b(c8783q4));
        map2.put("SHA-512", new C4469b(c8783q5));
        map2.put("SHA512", new C4469b(c8783q5));
        map2.put("SHA3-224", new C4469b(c8783q6));
        map2.put("SHA3-256", new C4469b(c8783q7));
        map2.put("SHA3-384", new C4469b(c8783q8));
        map2.put("SHA3-512", new C4469b(c8783q9));
        map2.put("BLAKE3-256", new C4469b(c8783q10));
    }

    /* JADX INFO: renamed from: a */
    public static String m11179a(C8783q c8783q) {
        String str = (String) f20312a.get(c8783q);
        return str != null ? str : c8783q.m18019E();
    }
}
