package r50;

import java.io.IOException;
import p227iz.C5918s;
import p227iz.InterfaceC5908i;
import p513vy.AbstractC10866h0;
import p513vy.C10884w;

/* JADX INFO: renamed from: r50.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8890v extends AbstractC10866h0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC10866h0 f37043b;

    /* JADX INFO: renamed from: c */
    public final C5918s f37044c;

    /* JADX INFO: renamed from: d */
    public IOException f37045d;

    public C8890v(AbstractC10866h0 abstractC10866h0) {
        this.f37043b = abstractC10866h0;
        this.f37044c = new C5918s(new C8889u(this, abstractC10866h0.mo2500h()));
    }

    @Override // p513vy.AbstractC10866h0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f37043b.close();
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: d */
    public final long mo2498d() {
        return this.f37043b.mo2498d();
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: e */
    public final C10884w mo2499e() {
        return this.f37043b.mo2499e();
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: h */
    public final InterfaceC5908i mo2500h() {
        return this.f37044c;
    }
}
