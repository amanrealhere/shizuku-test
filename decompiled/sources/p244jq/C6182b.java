package p244jq;

import a10.C0009b;
import aq.C0726b0;
import c10.AbstractC1333b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import okhttp3.Call;
import p010a9.C0179d;
import p035bp.C1188e;
import p099dq.AbstractC4012c;
import p143f9.C4679l;
import p271kx.C6455o;
import p325nq.C7637a;
import p403qr.C8642l;
import p504vm.C10762a;
import p513vy.C10852a0;
import p513vy.C10887z;
import p513vy.EnumC10856c0;
import p559xq.C12077q;
import p566xx.AbstractC12165o;
import p593yq.C12832l;
import p624zy.C13223h;
import p624zy.C13224i;
import q00.AbstractC8471a;
import r00.C8821d;

/* JADX INFO: renamed from: jq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6182b implements AutoCloseable {

    /* JADX INFO: renamed from: H */
    public final String f27508H;

    /* JADX INFO: renamed from: L */
    public final C0009b f27509L;

    /* JADX INFO: renamed from: a */
    public final String f27510a;

    /* JADX INFO: renamed from: b */
    public final C10852a0 f27511b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f27512c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f27513d;

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f27514e;

    /* JADX INFO: renamed from: f */
    public final long f27515f;

    /* JADX INFO: renamed from: s */
    public final String f27516s;

    public C6182b(String url, String str, String keyId, boolean z9, C1188e c1188e) {
        C10852a0 c10852a0M14000a;
        ExecutorService executor = Executors.newCachedThreadPool();
        AbstractC6405j.m14278f(url, "url");
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(executor, "executor");
        this.f27513d = new AtomicBoolean(false);
        this.f27514e = new ConcurrentHashMap();
        AbstractC4012c.m11453e("OhttpClient", "OhttpClient initializing with URL: ".concat(url));
        this.f27510a = url;
        this.f27516s = str;
        this.f27508H = keyId;
        Duration durationOfMinutes = c1188e.f5057a;
        durationOfMinutes = durationOfMinutes == null ? Duration.ofMinutes(1L) : durationOfMinutes;
        Duration durationOfMinutes2 = c1188e.f5058b;
        durationOfMinutes2 = durationOfMinutes2 == null ? Duration.ofMinutes(10L) : durationOfMinutes2;
        Duration durationOfMinutes3 = c1188e.f5059c;
        durationOfMinutes3 = durationOfMinutes3 == null ? Duration.ofMinutes(5L) : durationOfMinutes3;
        List list = AbstractC6185e.f27518a;
        AbstractC6405j.m14275c(durationOfMinutes);
        AbstractC6405j.m14275c(durationOfMinutes2);
        AbstractC6405j.m14275c(durationOfMinutes3);
        synchronized (AbstractC6185e.f27520c) {
            c10852a0M14000a = AbstractC6185e.f27521d;
            if (c10852a0M14000a == null) {
                c10852a0M14000a = AbstractC6185e.m14000a();
                AbstractC6185e.f27521d = c10852a0M14000a;
            }
        }
        C10887z c10887zM20226a = c10852a0M14000a.m20226a();
        List protocols = z9 ? AbstractC6185e.f27518a : AbstractC6185e.f27519b;
        c10887zM20226a.getClass();
        AbstractC6405j.m14278f(protocols, "protocols");
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(protocols);
        EnumC10856c0 enumC10856c0 = EnumC10856c0.H2_PRIOR_KNOWLEDGE;
        if (!arrayListM15766x0.contains(enumC10856c0) && !arrayListM15766x0.contains(EnumC10856c0.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayListM15766x0).toString());
        }
        if (arrayListM15766x0.contains(enumC10856c0) && arrayListM15766x0.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayListM15766x0).toString());
        }
        if (arrayListM15766x0.contains(EnumC10856c0.HTTP_1_0)) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayListM15766x0).toString());
        }
        if (arrayListM15766x0.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        arrayListM15766x0.remove(EnumC10856c0.SPDY_3);
        if (!arrayListM15766x0.equals(c10887zM20226a.f43375r)) {
            c10887zM20226a.f43357A = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayListM15766x0);
        AbstractC6405j.m14277e(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
        c10887zM20226a.f43375r = listUnmodifiableList;
        long millis = durationOfMinutes.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c10887zM20226a.m20280a(millis, timeUnit);
        c10887zM20226a.m20281b(durationOfMinutes2.toMillis(), timeUnit);
        c10887zM20226a.m20282c(durationOfMinutes3.toMillis(), timeUnit);
        this.f27511b = new C10852a0(c10887zM20226a);
        this.f27515f = durationOfMinutes.isZero() ? 0L : durationOfMinutes.toMillis() + 5000;
        this.f27512c = executor;
        this.f27509L = new C0009b(22);
        AbstractC4012c.m11453e("OhttpClient", "OhttpClient initialized successfully");
    }

    /* JADX INFO: renamed from: a */
    public final C6181a m13997a(C6455o c6455o, Long l11) {
        Long lValueOf;
        if (this.f27513d.get()) {
            throw new IOException("OHTTP client is closed");
        }
        AbstractC4012c.m11453e("OhttpClient", "Starting OHTTP call to URL: " + this.f27510a);
        AbstractC4012c.m11451c("OhttpClient", "Creating HPKE request sealer");
        C0009b c0009b = this.f27509L;
        String recipientPublicKey = this.f27516s;
        c0009b.getClass();
        AbstractC6405j.m14278f(recipientPublicKey, "recipientPublicKey");
        C8821d c8821d = (C8821d) c0009b.f33b;
        AbstractC1333b abstractC1333bM18069a = c8821d.m18069a(Base64.getDecoder().decode(recipientPublicKey));
        Charset charset = StandardCharsets.UTF_8;
        C8642l c8642l = new C8642l(23, new C4679l(c8821d.m18070b(abstractC1333bM18069a, AbstractC8471a.m17564y(charset, "UTF_8", "application/ohttp-arcane", charset, "getBytes(...)"))));
        C4679l c4679l = new C4679l(c8642l, this.f27508H);
        C0726b0 c0726b0 = new C0726b0(c8642l, this.f27509L, c6455o);
        AbstractC4012c.m11451c("OhttpClient", "Creating request body and HTTP request");
        long j11 = this.f27515f;
        Long lValueOf2 = Long.valueOf(j11);
        if (j11 <= 0) {
            lValueOf2 = null;
        }
        if (l11 != null) {
            long jLongValue = l11.longValue();
            if (jLongValue < 1) {
                jLongValue = 1;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = null;
        }
        Long l12 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{lValueOf2, lValueOf}));
        C6181a c6181a = new C6181a(this.f27512c, c4679l, this.f27516s, l12 != null ? l12.longValue() : 0L);
        C0179d c0179d = new C0179d(14);
        c0179d.m425P(this.f27510a);
        c0179d.m414E(c6181a);
        C12832l c12832l = C12832l.f47463a;
        C12077q c12077qM22330z = C12832l.m22330z();
        String strM10396e = c12077qM22330z.f45976b.m10396e("ohttp_relay_kid", null);
        String strM10396e2 = c12077qM22330z.f45976b.m10396e("ohttp_relay_secret", null);
        if (strM10396e != null && !AbstractC12165o.m21648C(strM10396e) && strM10396e2 != null && !AbstractC12165o.m21648C(strM10396e2)) {
            c0179d.m433f("OHTTP-Relay-Authentication", C7637a.m16162a(strM10396e, strM10396e2));
        }
        String string = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        c0179d.m433f("x-relay-request-id", string);
        c0179d.m433f("relay-request-id", string);
        AbstractC4012c.m11451c("OhttpClient", "Added outer relay request id");
        C10762a c10762aM434g = c0179d.m434g();
        AbstractC4012c.m11451c("OhttpClient", "Creating OkHttp call and enqueueing request");
        C13224i c13224iM20227b = this.f27511b.m20227b(c10762aM434g);
        if (l11 != null) {
            C13223h c13223h = c13224iM20227b.f48492f;
            long jLongValue2 = l11.longValue();
            c13223h.mo13490g(jLongValue2 >= 1 ? jLongValue2 : 1L, TimeUnit.MILLISECONDS);
        }
        c6181a.f27500M = c13224iM20227b;
        C0726b0 c0726b1 = new C0726b0(this, c6181a, c6455o, c0726b0, 14);
        this.f27514e.put(c13224iM20227b, c6181a);
        if (this.f27513d.get()) {
            this.f27514e.remove(c13224iM20227b);
            c13224iM20227b.cancel();
            IOException iOException = new IOException("OHTTP client is closed");
            c6181a.m13990j(iOException);
            throw iOException;
        }
        c13224iM20227b.m22685e(c0726b1);
        AbstractC4012c.m11451c("OhttpClient", "Sending key configuration");
        try {
            c6181a.m13986D();
            AbstractC4012c.m11453e("OhttpClient", "OHTTP call setup completed successfully");
            return c6181a;
        } catch (IOException e2) {
            c13224iM20227b.cancel();
            throw e2;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        m13998d(false);
    }

    /* JADX INFO: renamed from: d */
    public final void m13998d(boolean z9) {
        if (this.f27513d.compareAndSet(false, true)) {
            AbstractC4012c.m11453e("OhttpClient", "Closing OhttpClient");
            ExecutorService executorService = this.f27512c;
            if (z9) {
                IOException iOException = new IOException("OHTTP client closed");
                for (Map.Entry entry : this.f27514e.entrySet()) {
                    Call call = (Call) entry.getKey();
                    ((C6181a) entry.getValue()).m13990j(iOException);
                    call.cancel();
                }
                executorService.shutdownNow();
            } else {
                executorService.shutdown();
            }
            AbstractC4012c.m11453e("OhttpClient", "OhttpClient closed successfully");
        }
    }
}
