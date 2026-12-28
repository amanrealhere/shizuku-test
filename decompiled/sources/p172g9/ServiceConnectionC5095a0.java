package p172g9;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p282l9.C6662a;

/* JADX INFO: renamed from: g9.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC5095a0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f23951a = new HashMap();

    /* JADX INFO: renamed from: b */
    public int f23952b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f23953c;

    /* JADX INFO: renamed from: d */
    public IBinder f23954d;

    /* JADX INFO: renamed from: e */
    public final C5123z f23955e;

    /* JADX INFO: renamed from: f */
    public ComponentName f23956f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5099c0 f23957g;

    public ServiceConnectionC5095a0(C5099c0 c5099c0, C5123z c5123z) {
        this.f23957g = c5099c0;
        this.f23955e = c5123z;
    }

    /* JADX INFO: renamed from: a */
    public final void m12576a(String str, Executor executor) {
        this.f23952b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        try {
            C5099c0 c5099c0 = this.f23957g;
            C6662a c6662a = c5099c0.f23971d;
            Context context = c5099c0.f23969b;
            boolean zM14748b = c6662a.m14748b(context, str, this.f23955e.m12599a(context), this, executor);
            this.f23953c = zM14748b;
            if (zM14748b) {
                this.f23957g.f23970c.sendMessageDelayed(this.f23957g.f23970c.obtainMessage(1, this.f23955e), this.f23957g.f23973f);
            } else {
                this.f23952b = 2;
                try {
                    C5099c0 c5099c1 = this.f23957g;
                    c5099c1.f23971d.m14747a(c5099c1.f23969b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f23957g.f23968a) {
            try {
                this.f23957g.f23970c.removeMessages(1, this.f23955e);
                this.f23954d = iBinder;
                this.f23956f = componentName;
                Iterator it = this.f23951a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f23952b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f23957g.f23968a) {
            try {
                this.f23957g.f23970c.removeMessages(1, this.f23955e);
                this.f23954d = null;
                this.f23956f = componentName;
                Iterator it = this.f23951a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f23952b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
