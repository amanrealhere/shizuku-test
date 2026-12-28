package v30;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.InterfaceC5263v;
import java.util.HashMap;
import l00.C6479c0;
import l00.C6485f0;
import l00.C6489h0;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: v30.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10665f {

    /* JADX INFO: renamed from: a */
    public static final HashMap f42586a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f42587b;

    static {
        HashMap map = new HashMap();
        f42586a = map;
        HashMap map2 = new HashMap();
        f42587b = map2;
        C8783q c8783q = InterfaceC11575d.f44751a;
        map.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, c8783q);
        C8783q c8783q2 = InterfaceC11575d.f44755c;
        map.put("SHA-512", c8783q2);
        C8783q c8783q3 = InterfaceC11575d.f44771k;
        map.put("SHAKE128", c8783q3);
        C8783q c8783q4 = InterfaceC11575d.f44773l;
        map.put("SHAKE256", c8783q4);
        C8783q c8783q5 = InterfaceC11575d.f44783q;
        map.put("SHAKE256-LEN", c8783q5);
        map2.put(c8783q, AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        map2.put(c8783q2, "SHA-512");
        map2.put(c8783q3, "SHAKE128");
        map2.put(c8783q4, "SHAKE256");
        map2.put(c8783q5, "SHAKE256-LEN");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5263v m20011a(C8783q c8783q) {
        if (c8783q.m18033x(InterfaceC11575d.f44751a)) {
            return new C6479c0();
        }
        if (c8783q.m18033x(InterfaceC11575d.f44755c)) {
            return new C6485f0();
        }
        if (c8783q.m18033x(InterfaceC11575d.f44771k)) {
            return new C6489h0(128);
        }
        if (!c8783q.m18033x(InterfaceC11575d.f44773l) && !c8783q.m18033x(InterfaceC11575d.f44783q)) {
            throw new IllegalArgumentException(AbstractC2834b.m8495l("unrecognized digest OID: ", c8783q));
        }
        return new C6489h0(256);
    }

    /* JADX INFO: renamed from: b */
    public static String m20012b(C8783q c8783q) {
        String str = (String) f42587b.get(c8783q);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException(AbstractC2834b.m8495l("unrecognized digest oid: ", c8783q));
    }

    /* JADX INFO: renamed from: c */
    public static C8783q m20013c(String str) {
        C8783q c8783q = (C8783q) f42586a.get(str);
        if (c8783q != null) {
            return c8783q;
        }
        throw new IllegalArgumentException(AbstractC2834b.m8492i("unrecognized digest name: ", str));
    }
}
