package p227iz;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5911l extends C5900a0 {

    /* JADX INFO: renamed from: e */
    public C5900a0 f26518e;

    public C5911l(C5900a0 delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f26518e = delegate;
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: a */
    public final C5900a0 mo13484a() {
        return this.f26518e.mo13484a();
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: b */
    public final C5900a0 mo13485b() {
        return this.f26518e.mo13485b();
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: c */
    public final long mo13486c() {
        return this.f26518e.mo13486c();
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: d */
    public final C5900a0 mo13487d(long j11) {
        return this.f26518e.mo13487d(j11);
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: e */
    public final boolean mo13488e() {
        return this.f26518e.mo13488e();
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: f */
    public final void mo13489f() throws InterruptedIOException {
        this.f26518e.mo13489f();
    }

    @Override // p227iz.C5900a0
    /* JADX INFO: renamed from: g */
    public final C5900a0 mo13490g(long j11, TimeUnit unit) {
        AbstractC6405j.m14278f(unit, "unit");
        return this.f26518e.mo13490g(j11, unit);
    }
}
