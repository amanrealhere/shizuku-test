package p305m7;

import android.os.RemoteException;
import c20.AbstractC1500l;
import com.google.common.util.concurrent.ListenableFuture;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.h */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7219h implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final String f30640b = C13066y.m22548g("ListenableCallbackRbl");

    /* JADX INFO: renamed from: a */
    public final AbstractC1500l f30641a;

    public RunnableC7219h(AbstractC1500l abstractC1500l) {
        this.f30641a = abstractC1500l;
    }

    /* JADX INFO: renamed from: a */
    public static void m15530a(InterfaceC7218g interfaceC7218g, Throwable th2) {
        try {
            interfaceC7218g.mo15528q(th2.getMessage());
        } catch (RemoteException e2) {
            C13066y.m22547e().m22552d(f30640b, "Unable to notify failures in operation", e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m15531b(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        try {
            interfaceC7218g.mo15529z(bArr);
        } catch (RemoteException e2) {
            C13066y.m22547e().m22552d(f30640b, "Unable to notify successful operation", e2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC1500l abstractC1500l = this.f30641a;
        InterfaceC7218g interfaceC7218g = (InterfaceC7218g) abstractC1500l.f6033c;
        try {
            m15531b(interfaceC7218g, abstractC1500l.mo3346f(((ListenableFuture) abstractC1500l.f6034d).get()));
        } catch (Throwable th2) {
            m15530a(interfaceC7218g, th2);
        }
    }
}
