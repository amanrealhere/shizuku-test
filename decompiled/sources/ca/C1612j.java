package ca;

import java.util.concurrent.Executor;
import p005a4.RunnableC0089a;
import p012ab.RunnableC0209u;

/* JADX INFO: renamed from: ca.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1612j implements InterfaceC1607e, InterfaceC1606d, InterfaceC1604b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6538a;

    /* JADX INFO: renamed from: b */
    public final Executor f6539b;

    /* JADX INFO: renamed from: c */
    public final Object f6540c;

    /* JADX INFO: renamed from: d */
    public final Object f6541d;

    public C1612j(Executor executor, InterfaceC1604b interfaceC1604b) {
        this.f6538a = 0;
        this.f6540c = new Object();
        this.f6539b = executor;
        this.f6541d = interfaceC1604b;
    }

    /* JADX INFO: renamed from: a */
    public final void m3455a(C1615m c1615m) {
        switch (this.f6538a) {
            case 0:
                if (c1615m.f6548d) {
                    synchronized (this.f6540c) {
                        break;
                    }
                    this.f6539b.execute(new RunnableC0209u(7, this));
                    return;
                }
                return;
            case 1:
                synchronized (this.f6540c) {
                    break;
                }
                this.f6539b.execute(new RunnableC0089a(4, this, c1615m, false));
                return;
            case 2:
                if (c1615m.m3461f() || c1615m.f6548d) {
                    return;
                }
                synchronized (this.f6540c) {
                    break;
                }
                this.f6539b.execute(new RunnableC0089a(5, this, c1615m, false));
                return;
            case 3:
                if (c1615m.m3461f()) {
                    synchronized (this.f6540c) {
                        break;
                    }
                    this.f6539b.execute(new RunnableC0089a(6, this, c1615m, false));
                    return;
                }
                return;
            default:
                this.f6539b.execute(new RunnableC0089a(7, this, c1615m, false));
                return;
        }
    }

    @Override // ca.InterfaceC1604b
    /* JADX INFO: renamed from: n */
    public void mo3453n() {
        ((C1615m) this.f6541d).m3464i();
    }

    @Override // ca.InterfaceC1607e
    public void onSuccess(Object obj) {
        ((C1615m) this.f6541d).m3463h(obj);
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        ((C1615m) this.f6541d).m3462g(exc);
    }

    public C1612j(Executor executor, InterfaceC1605c interfaceC1605c) {
        this.f6538a = 1;
        this.f6540c = new Object();
        this.f6539b = executor;
        this.f6541d = interfaceC1605c;
    }

    public C1612j(Executor executor, InterfaceC1606d interfaceC1606d) {
        this.f6538a = 2;
        this.f6540c = new Object();
        this.f6539b = executor;
        this.f6541d = interfaceC1606d;
    }

    public C1612j(Executor executor, InterfaceC1607e interfaceC1607e) {
        this.f6538a = 3;
        this.f6540c = new Object();
        this.f6539b = executor;
        this.f6541d = interfaceC1607e;
    }

    public C1612j(Executor executor, InterfaceC1609g interfaceC1609g, C1615m c1615m) {
        this.f6538a = 4;
        this.f6539b = executor;
        this.f6540c = interfaceC1609g;
        this.f6541d = c1615m;
    }
}
