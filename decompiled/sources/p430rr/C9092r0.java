package p430rr;

import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.List;
import p367p5.RunnableC8139i;
import p403qr.C8668t1;
import r50.C8886s;

/* JADX INFO: renamed from: rr.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9092r0 implements InterfaceC9137y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9137y f37699a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f37700b;

    /* JADX INFO: renamed from: c */
    public List f37701c = new ArrayList();

    public C9092r0(InterfaceC9137y interfaceC9137y) {
        this.f37699a = interfaceC9137y;
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: a */
    public final void mo15552a(C8886s c8886s) {
        if (this.f37700b) {
            this.f37699a.mo15552a(c8886s);
        } else {
            m18403c(new RunnableC9043k0(7, this, c8886s));
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: b */
    public final void mo15553b(Metadata metadata) {
        m18403c(new RunnableC9043k0(8, this, metadata));
    }

    /* JADX INFO: renamed from: c */
    public final void m18403c(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f37700b) {
                    runnable.run();
                } else {
                    this.f37701c.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: d */
    public final void mo15554d() {
        if (this.f37700b) {
            this.f37699a.mo15554d();
        } else {
            m18403c(new RunnableC8139i(5, this));
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: g */
    public final void mo15556g(C8668t1 c8668t1, EnumC9131x enumC9131x, Metadata metadata) {
        m18403c(new RunnableC8972a(this, c8668t1, enumC9131x, metadata, 1));
    }
}
