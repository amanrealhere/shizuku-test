package p244jq;

import aq.C0731e;
import com.samsung.android.lvmmanager.utils.logger.C2829a;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import h00.C5265x;
import im.C5685a;
import io.grpc.Metadata;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p099dq.AbstractC4012c;
import p143f9.C4679l;
import p197ho.C5432b;
import p197ho.C5433c;
import p197ho.C5438h;
import p197ho.C5439i;
import p197ho.C5442l;
import p197ho.C5444n;
import p227iz.InterfaceC5907h;
import p376pp.C8243b;
import p403qr.C8642l;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10860e0;
import p513vy.C10884w;
import p624zy.C13224i;

/* JADX INFO: renamed from: jq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6181a extends AbstractC10860e0 implements AutoCloseable {

    /* JADX INFO: renamed from: H */
    public boolean f27498H;

    /* JADX INFO: renamed from: L */
    public volatile IOException f27499L;

    /* JADX INFO: renamed from: M */
    public volatile C13224i f27500M;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f27501a;

    /* JADX INFO: renamed from: b */
    public final C4679l f27502b;

    /* JADX INFO: renamed from: c */
    public final long f27503c;

    /* JADX INFO: renamed from: d */
    public final CountDownLatch f27504d;

    /* JADX INFO: renamed from: e */
    public final CompletableFuture f27505e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC5907h f27506f;

    /* JADX INFO: renamed from: s */
    public final Object f27507s;

    public C6181a(ExecutorService executor, C4679l c4679l, String publicKey, long j11) {
        AbstractC6405j.m14278f(executor, "executor");
        AbstractC6405j.m14278f(publicKey, "publicKey");
        this.f27501a = executor;
        this.f27502b = c4679l;
        this.f27503c = j11;
        this.f27504d = new CountDownLatch(1);
        this.f27505e = new CompletableFuture();
        this.f27507s = new Object();
    }

    /* JADX INFO: renamed from: D */
    public final void m13986D() throws IOException {
        AbstractC4012c.m11451c("OhttpClient", "Sending key configuration");
        C4679l c4679l = this.f27502b;
        byte[] bArr = (byte[]) ((C4679l) ((C8642l) c4679l.f22897b).f36396b).f22898c;
        try {
            C5438h c5438hM12987x = C5439i.m12987x();
            String str = (String) c4679l.f22898c;
            c5438hM12987x.m10468c();
            C5439i.m12982s((C5439i) c5438hM12987x.f19181b, str);
            c5438hM12987x.m10468c();
            C5439i.m12984u((C5439i) c5438hM12987x.f19181b);
            c5438hM12987x.m10468c();
            C5439i.m12985v((C5439i) c5438hM12987x.f19181b);
            c5438hM12987x.m10468c();
            C5439i.m12986w((C5439i) c5438hM12987x.f19181b);
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArr.length, bArr);
            c5438hM12987x.m10468c();
            C5439i.m12983t((C5439i) c5438hM12987x.f19181b, c3454hM10582h);
            C5439i c5439i = (C5439i) c5438hM12987x.m10466a();
            C5432b c5432bM12968x = C5433c.m12968x();
            c5432bM12968x.m10468c();
            C5433c.m12963s((C5433c) c5432bM12968x.f19181b, c5439i);
            m13996y(((C5433c) c5432bM12968x.m10466a()).m10433c());
            flush();
            AbstractC4012c.m11451c("OhttpClient", "Key configuration sent successfully");
        } catch (NoSuchAlgorithmException e2) {
            throw new C8243b("Failed to generate key config", 0, e2, 2);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        m13995x();
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: d */
    public final C10884w mo13987d() {
        Pattern pattern = C10884w.f43341d;
        return AbstractC10855c.m20240f("message/ohttp-chunked-req");
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: e */
    public final void mo13988e(InterfaceC5907h interfaceC5907h) throws IOException {
        AbstractC4012c.m11451c("OhttpClient", "Setting up request body sink");
        try {
            this.f27501a.submit(new RunnableC0129f(29, this, interfaceC5907h));
        } catch (RejectedExecutionException e2) {
            IOException iOException = new IOException("OHTTP request body executor rejected the task", e2);
            m13990j(iOException);
            C13224i c13224i = this.f27500M;
            if (c13224i == null) {
                throw iOException;
            }
            c13224i.cancel();
            throw iOException;
        }
    }

    public final void flush() throws IOException {
        m13991l("Flushing request data");
        AbstractC4012c.m11451c("OhttpClient", "Flushing request data");
        synchronized (this.f27507s) {
            InterfaceC5907h interfaceC5907h = this.f27506f;
            if (this.f27498H || interfaceC5907h == null) {
                throw new IOException("Flushing request data failed: OHTTP request stream is closed");
            }
            try {
                interfaceC5907h.flush();
            } catch (IllegalStateException e2) {
                throw new IOException("Flushing request data failed: OHTTP request stream is closed", e2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m13989h(Metadata headers, String fullMethodName, String type) throws IOException {
        AbstractC6405j.m14278f(fullMethodName, "fullMethodName");
        AbstractC6405j.m14278f(type, "type");
        AbstractC6405j.m14278f(headers, "headers");
        AbstractC4012c.m11451c("OhttpClient", "Sending headers for method: " + fullMethodName + ", type: " + type);
        C4679l c4679l = this.f27502b;
        C5442l c5442lM12992v = C5444n.m12992v();
        c5442lM12992v.m10468c();
        C5444n.m12989s((C5444n) c5442lM12992v.f19181b, fullMethodName);
        c5442lM12992v.m10468c();
        C5444n.m12990t((C5444n) c5442lM12992v.f19181b, type);
        Object objCollect = headers.m13228e().stream().filter(new C2740a(10, new C5685a(13))).collect(new C2848a(26), new C2829a(4, new C0731e(3, headers)), new C6183c(0));
        AbstractC6405j.m14277e(objCollect, "collect(...)");
        c5442lM12992v.m10468c();
        C5444n.m12991u((C5444n) c5442lM12992v.f19181b).putAll((Map) objCollect);
        C5444n c5444n = (C5444n) c5442lM12992v.m10466a();
        try {
            C5432b c5432bM12968x = C5433c.m12968x();
            byte[] bArrM17789I = ((C8642l) c4679l.f22897b).m17789I(c5444n.m10433c());
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM17789I.length, bArrM17789I);
            c5432bM12968x.m10468c();
            C5433c.m12964t((C5433c) c5432bM12968x.f19181b, c3454hM10582h);
            m13996y(((C5433c) c5432bM12968x.m10466a()).m10433c());
            flush();
            AbstractC4012c.m11451c("OhttpClient", "Headers sent successfully");
        } catch (C5265x e2) {
            throw new C8243b("Failed to seal request header", 0, e2, 2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13990j(IOException iOException) {
        this.f27499L = iOException;
        this.f27504d.countDown();
        this.f27505e.completeExceptionally(iOException);
    }

    /* JADX INFO: renamed from: l */
    public final void m13991l(String str) throws IOException {
        IOException iOException;
        try {
            long j11 = this.f27503c;
            if (j11 <= 0) {
                this.f27504d.await();
            } else if (!this.f27504d.await(j11, TimeUnit.MILLISECONDS)) {
                AbstractC4012c.m11454f("OhttpClient", str + " timed out waiting " + this.f27503c + "ms for request stream", null);
                throw new IOException("OHTTP request stream did not open within " + this.f27503c + "ms");
            }
            if (this.f27506f != null || (iOException = this.f27499L) == null) {
                return;
            }
            AbstractC4012c.m11454f("OhttpClient", str + " aborted; request stream failed to open: " + iOException.getMessage(), null);
            throw new IOException("OHTTP request stream failed to open", iOException);
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            AbstractC4012c.m11452d("OhttpClient", str.concat(" interrupted"), e2);
            throw new IOException("await interrupted", e2);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m13992r(byte[] bArr) throws IOException {
        AbstractC4012c.m11451c("OhttpClient", "Sending encrypted data, size: " + bArr.length + " bytes");
        try {
            byte[] bArrM17789I = ((C8642l) this.f27502b.f22897b).m17789I(bArr);
            C5432b c5432bM12968x = C5433c.m12968x();
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM17789I.length, bArrM17789I);
            c5432bM12968x.m10468c();
            C5433c.m12965u((C5433c) c5432bM12968x.f19181b, c3454hM10582h);
            m13996y(((C5433c) c5432bM12968x.m10466a()).m10433c());
            AbstractC4012c.m11451c("OhttpClient", "Encrypted data sent successfully");
        } catch (C5265x e2) {
            throw new C8243b("Failed to seal request chunk", 0, e2, 2);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m13993s() {
        synchronized (this.f27507s) {
            if (this.f27498H) {
                return;
            }
            this.f27498H = true;
            try {
                InterfaceC5907h interfaceC5907h = this.f27506f;
                if (interfaceC5907h != null) {
                    interfaceC5907h.close();
                }
            } catch (IOException e2) {
                AbstractC4012c.m11451c("OhttpClient", "Request sink close after completion: " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m13994t(byte[] bArr) throws IOException {
        AbstractC4012c.m11451c("OhttpClient", "Sending pre-encrypted data, size: " + bArr.length + " bytes");
        C5432b c5432bM12968x = C5433c.m12968x();
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArr.length, bArr);
        c5432bM12968x.m10468c();
        C5433c.m12966v((C5433c) c5432bM12968x.f19181b, c3454hM10582h);
        m13996y(((C5433c) c5432bM12968x.m10466a()).m10433c());
        AbstractC4012c.m11451c("OhttpClient", "Pre-encrypted data sent successfully");
    }

    /* JADX INFO: renamed from: x */
    public final void m13995x() throws IOException {
        CompletableFuture completableFuture = this.f27505e;
        AbstractC4012c.m11451c("OhttpClient", "Closing request sender");
        m13991l("Closing request sender");
        try {
            m13993s();
            completableFuture.complete(null);
            AbstractC4012c.m11451c("OhttpClient", "Request sender closed successfully");
        } catch (Throwable th2) {
            completableFuture.complete(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m13996y(byte[] bArr) throws IOException {
        m13991l("Writing framed data");
        int length = bArr.length + 5;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 0;
        ByteBuffer.wrap(bArr2, 1, 4).putInt(bArr.length);
        System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
        AbstractC4012c.m11451c("OhttpClient", "Writing framed data, size: " + length + " bytes");
        synchronized (this.f27507s) {
            InterfaceC5907h interfaceC5907h = this.f27506f;
            if (this.f27498H || interfaceC5907h == null) {
                throw new IOException("Writing framed data failed: OHTTP request stream is closed");
            }
            try {
                interfaceC5907h.write(bArr2);
            } catch (IllegalStateException e2) {
                throw new IOException("Writing framed data failed: OHTTP request stream is closed", e2);
            }
        }
    }
}
