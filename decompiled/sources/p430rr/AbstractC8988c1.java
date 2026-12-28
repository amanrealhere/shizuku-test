package p430rr;

import androidx.fragment.app.C0468m0;
import io.grpc.ManagedChannel;
import java.util.concurrent.TimeUnit;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.EnumC8645m;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: rr.c1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8988c1 extends ManagedChannel {

    /* JADX INFO: renamed from: j */
    public final C9122v2 f37355j;

    public AbstractC8988c1(C9122v2 c9122v2) {
        this.f37355j = c9122v2;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: O */
    public final boolean mo13216O() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return this.f37355j.mo13216O();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: P */
    public final void mo13217P() {
        this.f37355j.mo13217P();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: Q */
    public final EnumC8645m mo13218Q() {
        return this.f37355j.mo13218Q();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: R */
    public final boolean mo13219R() {
        return this.f37355j.f37826P.get();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: S */
    public final boolean mo13220S() {
        return this.f37355j.f37829S;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: T */
    public final void mo13221T() {
        this.f37355j.mo13221T();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f37355j.f37815E.mo15617g();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37355j, "delegate");
        return c0468m0M22073b.toString();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b) {
        return this.f37355j.f37815E.mo15618w(c7480a, c8610b);
    }
}
