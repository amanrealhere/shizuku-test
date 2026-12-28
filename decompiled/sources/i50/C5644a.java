package i50;

import h50.InterfaceC5323a;
import j50.C6102c;
import java.util.Queue;

/* JADX INFO: renamed from: i50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5644a implements InterfaceC5323a {

    /* JADX INFO: renamed from: a */
    public String f25728a;

    /* JADX INFO: renamed from: b */
    public C6102c f25729b;

    /* JADX INFO: renamed from: c */
    public Queue f25730c;

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: a */
    public final void mo12795a(Throwable th2) {
        m13170e();
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: b */
    public final void mo12796b(String str) {
        m13170e();
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: c */
    public final void mo12797c(String str) {
        m13170e();
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: d */
    public final void mo12798d(String str) {
        m13170e();
    }

    /* JADX INFO: renamed from: e */
    public final void m13170e() {
        C5645b c5645b = new C5645b();
        System.currentTimeMillis();
        c5645b.f25731a = this.f25729b;
        Thread.currentThread().getName();
        this.f25730c.add(c5645b);
    }

    @Override // h50.InterfaceC5323a
    public final String getName() {
        return this.f25728a;
    }
}
