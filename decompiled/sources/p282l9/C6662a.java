package p282l9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import p172g9.ServiceConnectionC5095a0;
import p340o9.C7836b;

/* JADX INFO: renamed from: l9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6662a {

    /* JADX INFO: renamed from: a */
    public static final Object f29059a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile C6662a f29060b;

    /* JADX INFO: renamed from: a */
    public final void m14747a(Context context, ServiceConnectionC5095a0 serviceConnectionC5095a0) {
        try {
            context.unbindService(serviceConnectionC5095a0);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14748b(Context context, String str, Intent intent, ServiceConnectionC5095a0 serviceConnectionC5095a0, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C7836b.m16567a(context).f32606a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        return executor != null ? context.bindService(intent, 4225, executor, serviceConnectionC5095a0) : context.bindService(intent, serviceConnectionC5095a0, 4225);
    }
}
