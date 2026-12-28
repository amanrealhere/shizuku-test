package mq;

import com.google.protobuf.C1832g6;
import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3474m;
import com.sec.spac.shaded.google.protobuf.C3462j;
import io.grpc.Metadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import p008a7.RunnableC0127e;
import p008a7.RunnableC0139k;
import p099dq.AbstractC4012c;
import p244jq.C6181a;
import p244jq.C6182b;
import p271kx.C6455o;
import p316n5.C7480a;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8660r;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.EnumC8623e1;
import p624zy.C13224i;

/* JADX INFO: renamed from: mq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7293b extends AbstractC8618d {

    /* JADX INFO: renamed from: w */
    public static final C8676w0 f30836w;

    /* JADX INFO: renamed from: x */
    public static final C8676w0 f30837x;

    /* JADX INFO: renamed from: j */
    public final C7480a f30838j;

    /* JADX INFO: renamed from: k */
    public final Set f30839k;

    /* JADX INFO: renamed from: l */
    public final C6182b f30840l;

    /* JADX INFO: renamed from: m */
    public final C8610b f30841m;

    /* JADX INFO: renamed from: n */
    public final C7294c f30842n;

    /* JADX INFO: renamed from: o */
    public final C7294c f30843o;

    /* JADX INFO: renamed from: p */
    public volatile C6181a f30844p;

    /* JADX INFO: renamed from: q */
    public volatile AbstractC8618d f30845q;

    /* JADX INFO: renamed from: r */
    public final AtomicBoolean f30846r;

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f30847s;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f30848t;

    /* JADX INFO: renamed from: u */
    public final AtomicBoolean f30849u;

    /* JADX INFO: renamed from: v */
    public final C1832g6 f30850v;

    static {
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        f30836w = new C8676w0("grpc-status", c8633i);
        f30837x = new C8676w0("grpc-message", c8633i);
    }

    public C7293b(C7480a method, Set preEncryptedFieldNumbers, C6182b ohttpClient, C8610b callOptions, C7294c c7294c, C7294c c7294c2) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(preEncryptedFieldNumbers, "preEncryptedFieldNumbers");
        AbstractC6405j.m14278f(ohttpClient, "ohttpClient");
        AbstractC6405j.m14278f(callOptions, "callOptions");
        this.f30838j = method;
        this.f30839k = preEncryptedFieldNumbers;
        this.f30840l = ohttpClient;
        this.f30841m = callOptions;
        this.f30842n = c7294c;
        this.f30843o = c7294c2;
        this.f30846r = new AtomicBoolean(false);
        this.f30847s = new AtomicBoolean(false);
        this.f30848t = new AtomicBoolean(false);
        this.f30849u = new AtomicBoolean(false);
        Executor executor = callOptions.f36306b;
        C1832g6 c1832g6 = new C1832g6();
        c1832g6.f7591c = executor;
        c1832g6.f7592d = new Object();
        c1832g6.f7593e = new ArrayDeque();
        this.f30850v = c1832g6;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: F */
    public final void mo12612F(int i11) {
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: H */
    public final void mo12613H(Object obj) {
        C6181a c6181a = this.f30844p;
        if (c6181a == null) {
            AbstractC4012c.m11454f("OhttpClientCall", "RequestSender is null, cannot send message", null);
            return;
        }
        try {
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.google.protobuf.MessageLite");
            byte[] bArrM10433c = ((AbstractC3426a) obj).m10433c();
            boolean z9 = false;
            try {
                Set targetFieldNumbers = this.f30839k;
                AbstractC6405j.m14278f(targetFieldNumbers, "targetFieldNumbers");
                C3462j c3462jM10642f = AbstractC3474m.m10642f(bArrM10433c, 0, bArrM10433c.length, false);
                while (!c3462jM10642f.mo10602e()) {
                    int iMo10620x = c3462jM10642f.mo10620x();
                    if (targetFieldNumbers.contains(Integer.valueOf(iMo10620x >>> 3))) {
                        z9 = true;
                        break;
                    }
                    c3462jM10642f.mo10589A(iMo10620x);
                }
            } catch (IOException e2) {
                AbstractC4012c.m11454f("OhttpClientCall", "Failed to check pre-encrypted fields", e2);
            }
            if (z9) {
                c6181a.m13994t(bArrM10433c);
            } else {
                c6181a.m13992r(bArrM10433c);
            }
            c6181a.flush();
        } catch (IOException e11) {
            mo12614h("Failed to send message", e11);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d responseListener, Metadata headers) {
        Long lValueOf;
        AbstractC6405j.m14278f(responseListener, "responseListener");
        AbstractC6405j.m14278f(headers, "headers");
        this.f30845q = responseListener;
        if (this.f30848t.get()) {
            this.f30850v.m4046h(true, new RunnableC7292a(responseListener, this, 0));
            return;
        }
        if (!((Boolean) this.f30842n.invoke()).booleanValue()) {
            if (this.f30846r.compareAndSet(false, true)) {
                this.f30850v.m4046h(true, new RunnableC7272e(1, responseListener));
                return;
            }
            return;
        }
        this.f30849u.set(true);
        if (this.f30846r.get()) {
            m15615O();
            return;
        }
        C8660r c8660r = this.f30841m.f36305a;
        if (c8660r != null && c8660r.m17825b()) {
            if (this.f30846r.compareAndSet(false, true)) {
                this.f30850v.m4046h(true, new RunnableC7292a(responseListener, this, 1));
                return;
            }
            return;
        }
        if (c8660r != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jM17826c = c8660r.m17826c();
            lValueOf = Long.valueOf(jM17826c > 0 ? 1 + timeUnit.toMillis(jM17826c - 1) : 1L);
        } else {
            lValueOf = null;
        }
        try {
            C6181a c6181aM13997a = this.f30840l.m13997a(new C6455o(9, this, responseListener), lValueOf);
            this.f30844p = c6181aM13997a;
            if (!this.f30846r.get()) {
                String str = this.f30838j.f31295b;
                AbstractC6405j.m14277e(str, "getFullMethodName(...)");
                c6181aM13997a.m13989h(headers, str, ((EnumC8623e1) this.f30838j.f31297d).name());
            } else {
                c6181aM13997a.m13990j(new IOException("OHTTP request cancelled"));
                C13224i c13224i = c6181aM13997a.f27500M;
                if (c13224i != null) {
                    c13224i.cancel();
                }
                m15615O();
            }
        } catch (Exception e2) {
            if (this.f30846r.compareAndSet(false, true)) {
                C8660r c8660r2 = this.f30841m.f36305a;
                this.f30850v.m4046h(true, new RunnableC0127e(responseListener, (c8660r2 == null || !c8660r2.m17825b()) ? C8668t1.f36457m.m17841h(e2.getMessage()).m17840g(e2) : C8668t1.f36452h.m17841h("OHTTP call exceeded its deadline").m17840g(e2), this, 10));
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m15615O() {
        if (this.f30849u.compareAndSet(true, false) && this.f30847s.compareAndSet(false, true)) {
            this.f30843o.invoke();
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public final void mo12614h(String str, Throwable th2) {
        this.f30848t.set(true);
        if (this.f30846r.compareAndSet(false, true)) {
            C6181a c6181a = this.f30844p;
            if (c6181a != null) {
                c6181a.m13990j(new IOException("OHTTP request cancelled"));
                C13224i c13224i = c6181a.f27500M;
                if (c13224i != null) {
                    c13224i.cancel();
                }
            }
            AbstractC8618d abstractC8618d = this.f30845q;
            if (abstractC8618d != null) {
                this.f30850v.m4046h(true, new RunnableC0139k(abstractC8618d, str, th2, this, 4));
            } else {
                m15615O();
            }
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: q */
    public final void mo12615q() {
        C6181a c6181a = this.f30844p;
        if (c6181a != null) {
            try {
                c6181a.m13995x();
            } catch (IOException e2) {
                AbstractC4012c.m11454f("OhttpClientCall", "Failed to half-close request sender", e2);
            }
        }
    }
}
