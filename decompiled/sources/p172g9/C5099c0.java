package p172g9;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import p282l9.C6662a;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: g9.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5099c0 {

    /* JADX INFO: renamed from: g */
    public static final Object f23965g = new Object();

    /* JADX INFO: renamed from: h */
    public static C5099c0 f23966h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f23967i;

    /* JADX INFO: renamed from: a */
    public final HashMap f23968a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f23969b;

    /* JADX INFO: renamed from: c */
    public volatile HandlerC8928e f23970c;

    /* JADX INFO: renamed from: d */
    public final C6662a f23971d;

    /* JADX INFO: renamed from: e */
    public final long f23972e;

    /* JADX INFO: renamed from: f */
    public final long f23973f;

    public C5099c0(Context context, Looper looper) {
        C5097b0 c5097b0 = new C5097b0(this);
        this.f23969b = context.getApplicationContext();
        HandlerC8928e handlerC8928e = new HandlerC8928e(looper, c5097b0);
        Looper.getMainLooper();
        this.f23970c = handlerC8928e;
        if (C6662a.f29060b == null) {
            synchronized (C6662a.f29059a) {
                try {
                    if (C6662a.f29060b == null) {
                        C6662a c6662a = new C6662a();
                        new ConcurrentHashMap();
                        C6662a.f29060b = c6662a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6662a c6662a2 = C6662a.f29060b;
        AbstractC5116s.m12595e(c6662a2);
        this.f23971d = c6662a2;
        this.f23972e = 5000L;
        this.f23973f = 300000L;
    }

    /* JADX INFO: renamed from: a */
    public final void m12577a(String str, ServiceConnection serviceConnection, boolean z9) {
        C5123z c5123z = new C5123z(str, z9);
        AbstractC5116s.m12596f(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f23968a) {
            try {
                ServiceConnectionC5095a0 serviceConnectionC5095a0 = (ServiceConnectionC5095a0) this.f23968a.get(c5123z);
                if (serviceConnectionC5095a0 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(c5123z.toString()));
                }
                if (!serviceConnectionC5095a0.f23951a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(c5123z.toString()));
                }
                serviceConnectionC5095a0.f23951a.remove(serviceConnection);
                if (serviceConnectionC5095a0.f23951a.isEmpty()) {
                    this.f23970c.sendMessageDelayed(this.f23970c.obtainMessage(0, c5123z), this.f23972e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12578b(C5123z c5123z, ServiceConnectionC5119v serviceConnectionC5119v, String str) {
        boolean z9;
        synchronized (this.f23968a) {
            try {
                ServiceConnectionC5095a0 serviceConnectionC5095a0 = (ServiceConnectionC5095a0) this.f23968a.get(c5123z);
                if (serviceConnectionC5095a0 == null) {
                    serviceConnectionC5095a0 = new ServiceConnectionC5095a0(this, c5123z);
                    serviceConnectionC5095a0.f23951a.put(serviceConnectionC5119v, serviceConnectionC5119v);
                    serviceConnectionC5095a0.m12576a(str, null);
                    this.f23968a.put(c5123z, serviceConnectionC5095a0);
                } else {
                    this.f23970c.removeMessages(0, c5123z);
                    if (serviceConnectionC5095a0.f23951a.containsKey(serviceConnectionC5119v)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(c5123z.toString()));
                    }
                    serviceConnectionC5095a0.f23951a.put(serviceConnectionC5119v, serviceConnectionC5119v);
                    int i11 = serviceConnectionC5095a0.f23952b;
                    if (i11 == 1) {
                        serviceConnectionC5119v.onServiceConnected(serviceConnectionC5095a0.f23956f, serviceConnectionC5095a0.f23954d);
                    } else if (i11 == 2) {
                        serviceConnectionC5095a0.m12576a(str, null);
                    }
                }
                z9 = serviceConnectionC5095a0.f23953c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }
}
