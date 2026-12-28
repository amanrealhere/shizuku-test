package p305m7;

import androidx.work.multiprocess.RemoteWorkManagerClient;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.u */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7232u implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final String f30681b = C13066y.m22548g("SessionHandler");

    /* JADX INFO: renamed from: a */
    public final RemoteWorkManagerClient f30682a;

    public RunnableC7232u(RemoteWorkManagerClient remoteWorkManagerClient) {
        this.f30682a = remoteWorkManagerClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j11 = this.f30682a.f3484f;
        synchronized (this.f30682a.f3483e) {
            try {
                long j12 = this.f30682a.f3484f;
                ServiceConnectionC7231t serviceConnectionC7231t = this.f30682a.f3479a;
                if (serviceConnectionC7231t != null) {
                    if (j11 == j12) {
                        C13066y.m22547e().m22549a(f30681b, "Unbinding service");
                        this.f30682a.f3480b.unbindService(serviceConnectionC7231t);
                        C13066y.m22547e().m22549a(ServiceConnectionC7231t.f30678c, "Binding died");
                        serviceConnectionC7231t.f30679a.m13894h(new RuntimeException("Binding died"));
                        serviceConnectionC7231t.f30680b.m2149c();
                    } else {
                        C13066y.m22547e().m22549a(f30681b, "Ignoring request to unbind.");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
