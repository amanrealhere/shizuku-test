package ca;

import com.samsung.android.app.bixby2.Constants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import je.C6146a;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: ca.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1615m {

    /* JADX INFO: renamed from: a */
    public final Object f6545a = new Object();

    /* JADX INFO: renamed from: b */
    public final C6146a f6546b = new C6146a(1);

    /* JADX INFO: renamed from: c */
    public boolean f6547c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f6548d;

    /* JADX INFO: renamed from: e */
    public Object f6549e;

    /* JADX INFO: renamed from: f */
    public Exception f6550f;

    /* JADX INFO: renamed from: a */
    public final void m3456a(Executor executor, InterfaceC1606d interfaceC1606d) {
        this.f6546b.m13933m(new C1612j(executor, interfaceC1606d));
        m3467l();
    }

    /* JADX INFO: renamed from: b */
    public final void m3457b(Executor executor, InterfaceC1607e interfaceC1607e) {
        this.f6546b.m13933m(new C1612j(executor, interfaceC1607e));
        m3467l();
    }

    /* JADX INFO: renamed from: c */
    public final Exception m3458c() {
        Exception exc;
        synchronized (this.f6545a) {
            exc = this.f6550f;
        }
        return exc;
    }

    /* JADX INFO: renamed from: d */
    public final Object m3459d() {
        Object obj;
        synchronized (this.f6545a) {
            try {
                AbstractC5116s.m12597g("Task is not yet complete", this.f6547c);
                if (this.f6548d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f6550f;
                if (exc != null) {
                    throw new C1608f(exc);
                }
                obj = this.f6549e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3460e() {
        boolean z9;
        synchronized (this.f6545a) {
            z9 = this.f6547c;
        }
        return z9;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3461f() {
        boolean z9;
        synchronized (this.f6545a) {
            try {
                z9 = false;
                if (this.f6547c && !this.f6548d && this.f6550f == null) {
                    z9 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: g */
    public final void m3462g(Exception exc) {
        AbstractC5116s.m12596f(exc, "Exception must not be null");
        synchronized (this.f6545a) {
            m3466k();
            this.f6547c = true;
            this.f6550f = exc;
        }
        this.f6546b.m13934n(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m3463h(Object obj) {
        synchronized (this.f6545a) {
            m3466k();
            this.f6547c = true;
            this.f6549e = obj;
        }
        this.f6546b.m13934n(this);
    }

    /* JADX INFO: renamed from: i */
    public final void m3464i() {
        synchronized (this.f6545a) {
            try {
                if (this.f6547c) {
                    return;
                }
                this.f6547c = true;
                this.f6548d = true;
                this.f6546b.m13934n(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3465j(Object obj) {
        synchronized (this.f6545a) {
            try {
                if (this.f6547c) {
                    return false;
                }
                this.f6547c = true;
                this.f6549e = obj;
                this.f6546b.m13934n(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3466k() {
        String strConcat;
        if (this.f6547c) {
            int i11 = C1603a.f6533b;
            if (!m3460e()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excM3458c = m3458c();
            if (excM3458c != null) {
                strConcat = Constants.BixbyResponse.RESULT_FAIL;
            } else if (m3461f()) {
                strConcat = "result ".concat(String.valueOf(m3459d()));
            } else {
                strConcat = this.f6548d ? "cancellation" : "unknown issue";
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3467l() {
        synchronized (this.f6545a) {
            try {
                if (this.f6547c) {
                    this.f6546b.m13934n(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
