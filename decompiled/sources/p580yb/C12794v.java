package p580yb;

import java.io.IOException;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p010a9.C0179d;
import p459tb.C9783a;
import p459tb.C9785c;
import p475ub.C10346g;
import p523wb.AbstractC11434a;
import p545x9.AbstractC11939x9;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yb.v */
/* JADX INFO: loaded from: classes.dex */
public final class C12794v extends AbstractC11434a {

    /* JADX INFO: renamed from: L */
    public static final long f47346L = TimeUnit.MINUTES.toSeconds(5);

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f47347M = 0;

    /* JADX INFO: renamed from: H */
    public transient Long f47348H;

    /* JADX INFO: renamed from: a */
    public final byte[] f47349a = new byte[0];

    /* JADX INFO: renamed from: b */
    public final PrivateKey f47350b;

    /* JADX INFO: renamed from: c */
    public final String f47351c;

    /* JADX INFO: renamed from: d */
    public final C12763b f47352d;

    /* JADX INFO: renamed from: e */
    public final Long f47353e;

    /* JADX INFO: renamed from: f */
    public transient C10346g f47354f;

    /* JADX INFO: renamed from: s */
    public transient String f47355s;

    public C12794v(C0179d c0179d) {
        boolean z9 = false;
        PrivateKey privateKey = (PrivateKey) c0179d.f523b;
        privateKey.getClass();
        this.f47350b = privateKey;
        this.f47351c = (String) c0179d.f524c;
        C12763b c12763b = (C12763b) c0179d.f525d;
        c12763b.getClass();
        this.f47352d = c12763b;
        Map map = c12763b.f47203d;
        boolean z11 = map.containsKey("scope") && !((String) map.get("scope")).isEmpty();
        if ((c12763b.f47200a != null || z11) && c12763b.f47201b != null && c12763b.f47202c != null) {
            z9 = true;
        }
        AbstractC12580pf.m22117n("JWT claims must contain audience, issuer, and subject.", z9);
        Long l11 = (Long) c0179d.f527f;
        l11.getClass();
        this.f47353e = l11;
        C10346g c10346g = (C10346g) c0179d.f526e;
        c10346g.getClass();
        this.f47354f = c10346g;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a A[Catch: all -> 0x0047, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:9:0x0011, B:12:0x002d, B:13:0x0045, B:11:0x002a), top: B:18:0x0005 }] */
    @Override // p523wb.AbstractC11434a
    /* JADX INFO: renamed from: a */
    public final Map mo20693a(URI uri) {
        Map mapSingletonMap;
        synchronized (this.f47349a) {
            if (this.f47348H == null) {
                mo20694b();
            } else {
                if (this.f47354f == null) {
                    this.f47354f = C10346g.f41492a;
                }
                this.f47354f.getClass();
                if (System.currentTimeMillis() / 1000 > this.f47348H.longValue() - f47346L) {
                    mo20694b();
                }
            }
            mapSingletonMap = Collections.singletonMap("Authorization", Collections.singletonList("Bearer " + this.f47355s));
        }
        return mapSingletonMap;
    }

    @Override // p523wb.AbstractC11434a
    /* JADX INFO: renamed from: b */
    public final void mo20694b() {
        C9783a c9783a = new C9783a();
        c9783a.m19017k();
        c9783a.m19021i();
        c9783a.m19018m(this.f47351c);
        C9785c c9785c = new C9785c();
        c9785c.m19023g(this.f47352d.f47200a);
        c9785c.m19026m(this.f47352d.f47201b);
        c9785c.m19027n(this.f47352d.f47202c);
        this.f47354f.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        c9785c.m19025k(Long.valueOf(jCurrentTimeMillis));
        c9785c.m19024i(Long.valueOf(this.f47353e.longValue() + jCurrentTimeMillis));
        c9785c.putAll(this.f47352d.f47203d);
        synchronized (this.f47349a) {
            try {
                this.f47348H = c9785c.m19022f();
                try {
                    this.f47355s = AbstractC11939x9.m21326a(this.f47350b, AbstractC12764b0.f47207d, c9783a, c9785c);
                } catch (GeneralSecurityException e2) {
                    throw new IOException("Error signing service account JWT access header with private key.", e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12794v)) {
            return false;
        }
        C12794v c12794v = (C12794v) obj;
        return Objects.equals(this.f47350b, c12794v.f47350b) && Objects.equals(this.f47351c, c12794v.f47351c) && Objects.equals(this.f47352d, c12794v.f47352d) && Objects.equals(this.f47353e, c12794v.f47353e);
    }

    public final int hashCode() {
        return Objects.hash(this.f47350b, this.f47351c, this.f47352d, this.f47353e);
    }
}
