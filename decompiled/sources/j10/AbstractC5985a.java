package j10;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.HashMap;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6483e0;
import l00.C6485f0;
import l00.C6489h0;
import l00.C6507r;
import l00.C6515z;
import md.C7247b;
import p088d9.C3977g;
import p191hb.C5374f;
import p263kd.C6359a;
import p321nd.C7539a;
import p457t9.C9781v;
import p500v9.C10736h;
import p509vt.C10806c;

/* JADX INFO: renamed from: j10.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5985a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f26833a = 0;

    static {
        HashMap map = new HashMap();
        new C6507r();
        map.put("MD5", new C3977g(7));
        new C6515z();
        map.put("SHA-1", new C5374f(7));
        new C6477b0();
        map.put("SHA-224", new C6359a(7));
        new C6479c0();
        map.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, new C7247b(7));
        new C6481d0();
        map.put("SHA-384", new C7539a(7));
        new C6485f0();
        map.put("SHA-512", new C9781v());
        map.put(m13688a().mo11224b(), new C10736h(7));
        map.put(m13689b().mo11224b(), new C10806c((byte) 0, 7));
        map.put(m13690c().mo11224b(), new C3977g(8));
        map.put(m13691d().mo11224b(), new C9781v());
        map.put(new C6489h0(128).mo11224b(), new C10736h(6));
        map.put(new C6489h0(256).mo11224b(), new C10806c((byte) 0, 6));
    }

    /* JADX INFO: renamed from: a */
    public static C6483e0 m13688a() {
        return new C6483e0(224);
    }

    /* JADX INFO: renamed from: b */
    public static C6483e0 m13689b() {
        return new C6483e0(256);
    }

    /* JADX INFO: renamed from: c */
    public static C6483e0 m13690c() {
        return new C6483e0(384);
    }

    /* JADX INFO: renamed from: d */
    public static C6483e0 m13691d() {
        return new C6483e0(512);
    }
}
