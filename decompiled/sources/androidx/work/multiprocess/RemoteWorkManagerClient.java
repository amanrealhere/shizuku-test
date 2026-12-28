package androidx.work.multiprocess;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.room.ExecutorC0625a1;
import androidx.work.Configuration;
import fj.RunnableC4750h;
import p008a7.C0120a0;
import p112e5.C4193a;
import p236j7.C6115i;
import p261kb.RunnableC6343c;
import p305m7.AbstractC7230s;
import p305m7.InterfaceC7225n;
import p305m7.RunnableC7232u;
import p305m7.ServiceConnectionC7231t;
import p522w9.AbstractC11173lf;
import p602z2.C12978n;
import p606z6.C13066y;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerClient extends AbstractC7230s {

    /* JADX INFO: renamed from: j */
    public static final String f3477j = C13066y.m22548g("RemoteWorkManagerClient");

    /* JADX INFO: renamed from: k */
    public static final C4193a f3478k = new C4193a(28);

    /* JADX INFO: renamed from: b */
    public final Context f3480b;

    /* JADX INFO: renamed from: c */
    public final C0120a0 f3481c;

    /* JADX INFO: renamed from: d */
    public final ExecutorC0625a1 f3482d;

    /* JADX INFO: renamed from: f */
    public volatile long f3484f;

    /* JADX INFO: renamed from: g */
    public final long f3485g;

    /* JADX INFO: renamed from: h */
    public final C9809a f3486h;

    /* JADX INFO: renamed from: e */
    public final Object f3483e = new Object();

    /* JADX INFO: renamed from: a */
    public ServiceConnectionC7231t f3479a = null;

    /* JADX INFO: renamed from: i */
    public final RunnableC7232u f3487i = new RunnableC7232u(this);

    public RemoteWorkManagerClient(Context context, C0120a0 c0120a0) {
        this.f3480b = context.getApplicationContext();
        this.f3481c = c0120a0;
        this.f3482d = (ExecutorC0625a1) c0120a0.f316d.f3519b;
        Configuration configuration = c0120a0.f314b;
        this.f3485g = configuration.f3433m;
        this.f3486h = configuration.f3427g;
    }

    /* JADX INFO: renamed from: c */
    public final void m2149c() {
        synchronized (this.f3483e) {
            C13066y.m22547e().m22549a(f3477j, "Cleaning up.");
            this.f3479a = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final C12978n m2150d(InterfaceC7225n interfaceC7225n) {
        C6115i c6115i;
        Intent intent = new Intent(this.f3480b, (Class<?>) RemoteWorkManagerService.class);
        synchronized (this.f3483e) {
            try {
                this.f3484f++;
                if (this.f3479a == null) {
                    C13066y c13066yM22547e = C13066y.m22547e();
                    String str = f3477j;
                    c13066yM22547e.m22549a(str, "Creating a new session");
                    ServiceConnectionC7231t serviceConnectionC7231t = new ServiceConnectionC7231t(this);
                    this.f3479a = serviceConnectionC7231t;
                    try {
                        if (!this.f3480b.bindService(intent, serviceConnectionC7231t, 1)) {
                            ServiceConnectionC7231t serviceConnectionC7231t2 = this.f3479a;
                            RuntimeException runtimeException = new RuntimeException("Unable to bind to service");
                            C13066y.m22547e().m22552d(str, "Unable to bind to service", runtimeException);
                            serviceConnectionC7231t2.f30679a.m13894h(runtimeException);
                        }
                    } catch (Throwable th2) {
                        ServiceConnectionC7231t serviceConnectionC7231t3 = this.f3479a;
                        C13066y.m22547e().m22552d(f3477j, "Unable to bind to service", th2);
                        serviceConnectionC7231t3.f30679a.m13894h(th2);
                    }
                }
                ((Handler) this.f3486h.f40245b).removeCallbacks(this.f3487i);
                c6115i = this.f3479a.f30679a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        RunnableC6343c runnableC6343c = new RunnableC6343c(5, this, c6115i);
        ExecutorC0625a1 executorC0625a1 = this.f3482d;
        c6115i.addListener(runnableC6343c, executorC0625a1);
        C12978n c12978nM20474b = AbstractC11173lf.m20474b(executorC0625a1, c6115i, interfaceC7225n);
        c12978nM20474b.f47981b.addListener(new RunnableC4750h(26, this), executorC0625a1);
        return c12978nM20474b;
    }
}
