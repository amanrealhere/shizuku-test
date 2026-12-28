package j50;

import h50.InterfaceC5323a;
import i50.C5644a;
import i50.C5645b;
import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: j50.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6102c implements InterfaceC5323a {

    /* JADX INFO: renamed from: a */
    public final String f27186a;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC5323a f27187b;

    /* JADX INFO: renamed from: c */
    public Boolean f27188c;

    /* JADX INFO: renamed from: d */
    public Method f27189d;

    /* JADX INFO: renamed from: e */
    public C5644a f27190e;

    /* JADX INFO: renamed from: f */
    public final Queue f27191f;

    /* JADX INFO: renamed from: s */
    public final boolean f27192s;

    public C6102c(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z9) {
        this.f27186a = str;
        this.f27191f = linkedBlockingQueue;
        this.f27192s = z9;
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: a */
    public final void mo12795a(Throwable th2) {
        m13875e().mo12795a(th2);
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: b */
    public final void mo12796b(String str) {
        m13875e().mo12796b(str);
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: c */
    public final void mo12797c(String str) {
        m13875e().mo12797c(str);
    }

    @Override // h50.InterfaceC5323a
    /* JADX INFO: renamed from: d */
    public final void mo12798d(String str) {
        m13875e().mo12798d(str);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC5323a m13875e() {
        if (this.f27187b != null) {
            return this.f27187b;
        }
        if (this.f27192s) {
            return C6100a.f27185a;
        }
        if (this.f27190e == null) {
            Queue queue = this.f27191f;
            C5644a c5644a = new C5644a();
            c5644a.f25729b = this;
            c5644a.f25728a = this.f27186a;
            c5644a.f25730c = queue;
            this.f27190e = c5644a;
        }
        return this.f27190e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C6102c.class == obj.getClass() && this.f27186a.equals(((C6102c) obj).f27186a);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13876f() {
        Boolean bool = this.f27188c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f27189d = this.f27187b.getClass().getMethod("log", C5645b.class);
            this.f27188c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f27188c = Boolean.FALSE;
        }
        return this.f27188c.booleanValue();
    }

    @Override // h50.InterfaceC5323a
    public final String getName() {
        return this.f27186a;
    }

    public final int hashCode() {
        return this.f27186a.hashCode();
    }
}
