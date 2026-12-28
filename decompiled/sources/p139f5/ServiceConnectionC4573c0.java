package p139f5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import java.util.Objects;
import p015ak.RunnableC0272g;
import p084d5.AbstractC3927a;

/* JADX INFO: renamed from: f5.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC4573c0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Bundle f22520a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4610v f22521b;

    public ServiceConnectionC4573c0(C4610v c4610v, Bundle bundle) {
        this.f22521b = c4610v;
        this.f22520a = bundle;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C4604s c4604s = this.f22521b.f22718y;
        Objects.requireNonNull(c4604s);
        c4604s.m12057c(new RunnableC0272g(25, c4604s));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C4604s c4604s;
        RunnableC0272g runnableC0272g;
        C4610v c4610v = this.f22521b;
        C4619z0 c4619z0 = c4610v.f22698e;
        try {
            try {
                if (c4619z0.f22775a.mo12006g().equals(componentName.getPackageName())) {
                    InterfaceC4590l interfaceC4590lM12024m = AbstractBinderC4588k.m12024m(iBinder);
                    if (interfaceC4590lM12024m != null) {
                        String packageName = c4610v.f22697d.getPackageName();
                        int iMyPid = Process.myPid();
                        Bundle bundle = this.f22520a;
                        c4610v.f22694a.getClass();
                        ((C4586j) interfaceC4590lM12024m).m12023m(c4610v.f22696c, new C4572c(iMyPid, packageName, bundle).m12009a());
                        return;
                    }
                    AbstractC3927a.m11355f("MCImplBase", "Service interface is missing.");
                    c4604s = c4610v.f22718y;
                    Objects.requireNonNull(c4604s);
                    runnableC0272g = new RunnableC0272g(25, c4604s);
                } else {
                    AbstractC3927a.m11355f("MCImplBase", "Expected connection to " + c4619z0.f22775a.mo12006g() + " but is connected to " + componentName);
                    c4604s = c4610v.f22718y;
                    Objects.requireNonNull(c4604s);
                    runnableC0272g = new RunnableC0272g(25, c4604s);
                }
            } catch (RemoteException unused) {
                AbstractC3927a.m11358i("MCImplBase", "Service " + componentName + " has died prematurely");
                c4604s = c4610v.f22718y;
                Objects.requireNonNull(c4604s);
                runnableC0272g = new RunnableC0272g(25, c4604s);
            }
            c4604s.m12057c(runnableC0272g);
        } catch (Throwable th2) {
            C4604s c4604s2 = c4610v.f22718y;
            Objects.requireNonNull(c4604s2);
            c4604s2.m12057c(new RunnableC0272g(25, c4604s2));
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C4604s c4604s = this.f22521b.f22718y;
        Objects.requireNonNull(c4604s);
        c4604s.m12057c(new RunnableC0272g(25, c4604s));
    }
}
