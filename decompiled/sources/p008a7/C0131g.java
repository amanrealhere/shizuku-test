package p008a7;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import aq.C0726b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p170g7.C5090b;
import p170g7.InterfaceC5089a;
import p606z6.C13066y;

/* JADX INFO: renamed from: a7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0131g implements InterfaceC5089a {

    /* JADX INFO: renamed from: l */
    public static final String f352l = C13066y.m22548g("Processor");

    /* JADX INFO: renamed from: b */
    public final Context f354b;

    /* JADX INFO: renamed from: c */
    public final Configuration f355c;

    /* JADX INFO: renamed from: d */
    public final C0726b0 f356d;

    /* JADX INFO: renamed from: e */
    public final WorkDatabase f357e;

    /* JADX INFO: renamed from: g */
    public final HashMap f359g = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f358f = new HashMap();

    /* JADX INFO: renamed from: i */
    public final HashSet f361i = new HashSet();

    /* JADX INFO: renamed from: j */
    public final ArrayList f362j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f353a = null;

    /* JADX INFO: renamed from: k */
    public final Object f363k = new Object();

    /* JADX INFO: renamed from: h */
    public final HashMap f360h = new HashMap();

    public C0131g(Context context, Configuration configuration, C0726b0 c0726b0, WorkDatabase workDatabase) {
        this.f354b = context;
        this.f355c = configuration;
        this.f356d = c0726b0;
        this.f357e = workDatabase;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m352d(String str, C0156s0 c0156s0, int i11) {
        String str2 = f352l;
        if (c0156s0 == null) {
            C13066y.m22547e().m22549a(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        c0156s0.f453n.mo2400B(new C0128e0(i11));
        C13066y.m22547e().m22549a(str2, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m353a(InterfaceC0121b interfaceC0121b) {
        synchronized (this.f363k) {
            this.f362j.add(interfaceC0121b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0156s0 m354b(String str) {
        C0156s0 c0156s0 = (C0156s0) this.f358f.remove(str);
        boolean z9 = c0156s0 != null;
        if (!z9) {
            c0156s0 = (C0156s0) this.f359g.remove(str);
        }
        this.f360h.remove(str);
        if (z9) {
            synchronized (this.f363k) {
                try {
                    if (this.f358f.isEmpty()) {
                        Context context = this.f354b;
                        String str2 = C5090b.f23926M;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f354b.startService(intent);
                        } catch (Throwable th2) {
                            C13066y.m22547e().m22552d(f352l, "Unable to stop foreground service", th2);
                        }
                        PowerManager.WakeLock wakeLock = this.f353a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f353a = null;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return c0156s0;
    }

    /* JADX INFO: renamed from: c */
    public final C0156s0 m355c(String str) {
        C0156s0 c0156s0 = (C0156s0) this.f358f.get(str);
        return c0156s0 == null ? (C0156s0) this.f359g.get(str) : c0156s0;
    }
}
