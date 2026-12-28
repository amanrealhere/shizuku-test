package p305m7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.concurrent.Executor;
import p236j7.C6115i;
import p522w9.AbstractC11173lf;
import p602z2.C12978n;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7223l {

    /* JADX INFO: renamed from: e */
    public static final String f30657e = C13066y.m22548g("ListenableWorkerImplClient");

    /* JADX INFO: renamed from: a */
    public final Context f30658a;

    /* JADX INFO: renamed from: b */
    public final Executor f30659b;

    /* JADX INFO: renamed from: c */
    public final Object f30660c = new Object();

    /* JADX INFO: renamed from: d */
    public ServiceConnectionC7222k f30661d;

    public C7223l(Context context, Executor executor) {
        this.f30658a = context;
        this.f30659b = executor;
    }

    /* JADX INFO: renamed from: a */
    public final C12978n m15534a(ComponentName componentName, InterfaceC7225n interfaceC7225n) {
        C6115i c6115i;
        synchronized (this.f30660c) {
            try {
                if (this.f30661d == null) {
                    C13066y c13066yM22547e = C13066y.m22547e();
                    String str = f30657e;
                    c13066yM22547e.m22549a(str, "Binding to " + componentName.getPackageName() + ArcCommonLog.TAG_COMMA + componentName.getClassName());
                    this.f30661d = new ServiceConnectionC7222k();
                    try {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        if (!this.f30658a.bindService(intent, this.f30661d, 1)) {
                            ServiceConnectionC7222k serviceConnectionC7222k = this.f30661d;
                            RuntimeException runtimeException = new RuntimeException("Unable to bind to service");
                            C13066y.m22547e().m22552d(str, "Unable to bind to service", runtimeException);
                            serviceConnectionC7222k.f30656a.m13894h(runtimeException);
                        }
                    } catch (Throwable th2) {
                        ServiceConnectionC7222k serviceConnectionC7222k2 = this.f30661d;
                        C13066y.m22547e().m22552d(f30657e, "Unable to bind to service", th2);
                        serviceConnectionC7222k2.f30656a.m13894h(th2);
                    }
                }
                c6115i = this.f30661d.f30656a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return AbstractC11173lf.m20474b(this.f30659b, c6115i, interfaceC7225n);
    }

    /* JADX INFO: renamed from: b */
    public final void m15535b() {
        synchronized (this.f30660c) {
            try {
                ServiceConnectionC7222k serviceConnectionC7222k = this.f30661d;
                if (serviceConnectionC7222k != null) {
                    this.f30658a.unbindService(serviceConnectionC7222k);
                    this.f30661d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
