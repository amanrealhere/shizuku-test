package p305m7;

import android.content.Context;
import androidx.work.Configuration;
import aq.C0726b0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p010a9.C0179d;
import p191hb.C5374f;
import p263kd.C6359a;
import p606z6.InterfaceC13026b;

/* JADX INFO: renamed from: m7.x */
/* JADX INFO: loaded from: classes.dex */
public final class C7235x {

    /* JADX INFO: renamed from: e */
    public static final Object f30687e = new Object();

    /* JADX INFO: renamed from: f */
    public static volatile C7235x f30688f;

    /* JADX INFO: renamed from: a */
    public final Configuration f30689a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f30690b;

    /* JADX INFO: renamed from: c */
    public final C6359a f30691c;

    /* JADX INFO: renamed from: d */
    public final C5374f f30692d;

    /* JADX WARN: Multi-variable type inference failed */
    public C7235x(AbstractServiceC7236y abstractServiceC7236y) {
        C0120a0 c0120a0;
        synchronized (C0120a0.f312o) {
            try {
                c0120a0 = C0120a0.f310m;
                if (c0120a0 == null) {
                    c0120a0 = C0120a0.f311n;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c0120a0 != null) {
            this.f30689a = c0120a0.f314b;
            this.f30690b = c0120a0.f316d;
        } else {
            Context applicationContext = abstractServiceC7236y.getApplicationContext();
            if (applicationContext instanceof InterfaceC13026b) {
                this.f30689a = ((InterfaceC13026b) applicationContext).getWorkManagerConfiguration();
            } else {
                C0179d c0179d = new C0179d(22, false);
                String processName = applicationContext.getPackageName();
                AbstractC6405j.m14278f(processName, "processName");
                c0179d.f527f = processName;
                this.f30689a = new Configuration(c0179d);
            }
            this.f30690b = new C0726b0(this.f30689a.f3423c);
        }
        this.f30691c = new C6359a(11);
        this.f30692d = new C5374f(11);
    }
}
