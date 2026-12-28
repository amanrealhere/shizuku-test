package mq;

import io.grpc.ManagedChannel;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC6405j;
import p035bp.C1188e;
import p244jq.C6182b;
import p316n5.C7480a;
import p376pp.C8243b;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: mq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7295d extends ManagedChannel {

    /* JADX INFO: renamed from: j */
    public final String f30853j;

    /* JADX INFO: renamed from: k */
    public final Map f30854k;

    /* JADX INFO: renamed from: l */
    public final Object f30855l;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f30856m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f30857n;

    /* JADX INFO: renamed from: o */
    public final CountDownLatch f30858o;

    /* JADX INFO: renamed from: p */
    public int f30859p;

    /* JADX INFO: renamed from: q */
    public final C6182b f30860q;

    public C7295d(String gatewayUrl, String str, String keyId, Map map, C1188e c1188e) {
        AbstractC6405j.m14278f(gatewayUrl, "gatewayUrl");
        AbstractC6405j.m14278f(keyId, "keyId");
        this.f30855l = new Object();
        this.f30856m = new AtomicBoolean(false);
        this.f30857n = new AtomicBoolean(false);
        this.f30858o = new CountDownLatch(1);
        String strM19443i = AbstractC10177l0.m19443i("^https?://", "compile(...)", gatewayUrl, "", "replaceAll(...)");
        int iM21679z = AbstractC12165o.m21679z(strM19443i, '/', 0, 6);
        if (iM21679z != -1) {
            strM19443i = strM19443i.substring(0, iM21679z);
            AbstractC6405j.m14277e(strM19443i, "substring(...)");
        }
        this.f30853j = strM19443i;
        this.f30854k = Collections.unmodifiableMap(map);
        this.f30860q = new C6182b(gatewayUrl, str, keyId, AbstractC12172v.m21694o(gatewayUrl, "https://", false) || !AbstractC12172v.m21694o(gatewayUrl, "http://", false), c1188e);
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: O */
    public final boolean mo13216O() {
        TimeUnit unit = TimeUnit.SECONDS;
        AbstractC6405j.m14278f(unit, "unit");
        return this.f30858o.await(3L, unit);
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: R */
    public final boolean mo13219R() {
        return this.f30856m.get();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: S */
    public final boolean mo13220S() {
        return this.f30857n.get();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: U */
    public final ManagedChannel mo13222U() {
        boolean z9;
        synchronized (this.f30855l) {
            this.f30856m.set(true);
            z9 = this.f30859p == 0;
        }
        if (z9) {
            m15616W(false);
        }
        return this;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: V */
    public final ManagedChannel mo13223V() {
        synchronized (this.f30855l) {
            this.f30856m.set(true);
        }
        m15616W(true);
        return this;
    }

    /* JADX INFO: renamed from: W */
    public final void m15616W(boolean z9) {
        if (this.f30857n.compareAndSet(false, true)) {
            CountDownLatch countDownLatch = this.f30858o;
            C6182b c6182b = this.f30860q;
            try {
                if (z9) {
                    c6182b.m13998d(true);
                } else {
                    c6182b.m13998d(false);
                }
                countDownLatch.countDown();
            } catch (Throwable th2) {
                countDownLatch.countDown();
                throw th2;
            }
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f30853j;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a method, C8610b callOptions) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(callOptions, "callOptions");
        synchronized (this.f30855l) {
            if (this.f30856m.get()) {
                throw new C8243b("Channel is shutdown", 0, 6);
            }
        }
        Map map = this.f30854k;
        String str = method.f31295b;
        AbstractC6405j.m14277e(str, "getFullMethodName(...)");
        Set set = Collections.EMPTY_SET;
        AbstractC6405j.m14277e(set, "emptySet(...)");
        return new C7293b(method, (Set) map.getOrDefault(str, set), this.f30860q, callOptions, new C7294c(this, 0), new C7294c(this, 1));
    }
}
