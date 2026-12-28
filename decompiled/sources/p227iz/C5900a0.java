package p227iz;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.a0 */
/* JADX INFO: loaded from: classes2.dex */
public class C5900a0 {

    /* JADX INFO: renamed from: d */
    public static final C5925z f26491d = new C5925z();

    /* JADX INFO: renamed from: a */
    public boolean f26492a;

    /* JADX INFO: renamed from: b */
    public long f26493b;

    /* JADX INFO: renamed from: c */
    public long f26494c;

    /* JADX INFO: renamed from: a */
    public C5900a0 mo13484a() {
        this.f26492a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5900a0 mo13485b() {
        this.f26494c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo13486c() {
        if (this.f26492a) {
            return this.f26493b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* JADX INFO: renamed from: d */
    public C5900a0 mo13487d(long j11) {
        this.f26492a = true;
        this.f26493b = j11;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo13488e() {
        return this.f26492a;
    }

    /* JADX INFO: renamed from: f */
    public void mo13489f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f26492a && this.f26493b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public C5900a0 mo13490g(long j11, TimeUnit unit) {
        AbstractC6405j.m14278f(unit, "unit");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "timeout < 0: ").toString());
        }
        this.f26494c = unit.toNanos(j11);
        return this;
    }
}
