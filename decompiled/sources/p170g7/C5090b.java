package p170g7;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;
import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.Job;
import p008a7.C0120a0;
import p008a7.C0131g;
import p008a7.C0143m;
import p008a7.InterfaceC0121b;
import p086d7.AbstractC3945c;
import p086d7.C3944b;
import p086d7.C3953k;
import p086d7.InterfaceC3948f;
import p187h7.C5342k;
import p187h7.C5349r;
import p213i7.RunnableC5656j;
import p522w9.AbstractC11103i1;
import p606z6.C13050n;
import p606z6.C13066y;

/* JADX INFO: renamed from: g7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5090b implements InterfaceC3948f, InterfaceC0121b {

    /* JADX INFO: renamed from: M */
    public static final String f23926M = C13066y.m22548g("SystemFgDispatcher");

    /* JADX INFO: renamed from: H */
    public final C3953k f23927H;

    /* JADX INFO: renamed from: L */
    public SystemForegroundService f23928L;

    /* JADX INFO: renamed from: a */
    public final C0120a0 f23929a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f23930b;

    /* JADX INFO: renamed from: c */
    public final Object f23931c = new Object();

    /* JADX INFO: renamed from: d */
    public C5342k f23932d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f23933e;

    /* JADX INFO: renamed from: f */
    public final HashMap f23934f;

    /* JADX INFO: renamed from: s */
    public final HashMap f23935s;

    public C5090b(Context context) {
        C0120a0 c0120a0M341d = C0120a0.m341d(context);
        this.f23929a = c0120a0M341d;
        this.f23930b = c0120a0M341d.f316d;
        this.f23932d = null;
        this.f23933e = new LinkedHashMap();
        this.f23935s = new HashMap();
        this.f23934f = new HashMap();
        this.f23927H = new C3953k(c0120a0M341d.f323k);
        c0120a0M341d.f318f.m353a(this);
    }

    /* JADX INFO: renamed from: c */
    public static Intent m12547c(Context context, C5342k c5342k, C13050n c13050n) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c5342k.f24739a);
        intent.putExtra("KEY_GENERATION", c5342k.f24740b);
        intent.putExtra("KEY_NOTIFICATION_ID", c13050n.f48204a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13050n.f48205b);
        intent.putExtra("KEY_NOTIFICATION", c13050n.f48206c);
        return intent;
    }

    @Override // p008a7.InterfaceC0121b
    /* JADX INFO: renamed from: a */
    public final void mo348a(C5342k c5342k, boolean z9) {
        Map.Entry entry;
        synchronized (this.f23931c) {
            try {
                Job job = ((C5349r) this.f23934f.remove(c5342k)) != null ? (Job) this.f23935s.remove(c5342k) : null;
                if (job != null) {
                    job.mo2419e(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C13050n c13050n = (C13050n) this.f23933e.remove(c5342k);
        if (c5342k.equals(this.f23932d)) {
            if (this.f23933e.size() > 0) {
                Iterator it = this.f23933e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f23932d = (C5342k) entry.getKey();
                if (this.f23928L != null) {
                    C13050n c13050n2 = (C13050n) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f23928L;
                    int i11 = c13050n2.f48204a;
                    int i12 = c13050n2.f48205b;
                    Notification notification = c13050n2.f48206c;
                    systemForegroundService.getClass();
                    String str = SystemForegroundService.f3467e;
                    try {
                        systemForegroundService.startForeground(i11, notification, i12);
                    } catch (ForegroundServiceStartNotAllowedException e2) {
                        if (C13066y.m22547e().f48232a <= 5) {
                            Log.w(str, "Unable to start foreground service", e2);
                        }
                    } catch (SecurityException e11) {
                        if (C13066y.m22547e().f48232a <= 5) {
                            Log.w(str, "Unable to start foreground service", e11);
                        }
                    }
                    this.f23928L.f3470d.cancel(c13050n2.f48204a);
                }
            } else {
                this.f23932d = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f23928L;
        if (c13050n == null || systemForegroundService2 == null) {
            return;
        }
        C13066y.m22547e().m22549a(f23926M, "Removing Notification (id: " + c13050n.f48204a + ", workSpecId: " + c5342k + ", notificationType: " + c13050n.f48205b);
        systemForegroundService2.f3470d.cancel(c13050n.f48204a);
    }

    @Override // p086d7.InterfaceC3948f
    /* JADX INFO: renamed from: b */
    public final void mo2681b(C5349r c5349r, AbstractC3945c abstractC3945c) {
        if (abstractC3945c instanceof C3944b) {
            String str = c5349r.f24770a;
            C13066y.m22547e().m22549a(f23926M, "Constraints unmet for WorkSpec " + str);
            C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349r);
            int i11 = ((C3944b) abstractC3945c).f20554a;
            C0120a0 c0120a0 = this.f23929a;
            c0120a0.f316d.m2228N(new RunnableC5656j(c0120a0.f318f, new C0143m(c5342kM20407a), true, i11));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12548d(Intent intent) {
        if (this.f23928L == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i11 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        C5342k c5342k = new C5342k(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        C13066y c13066yM22547e = C13066y.m22547e();
        StringBuilder sbM8499p = AbstractC2834b.m8499p("Notifying with (id:", intExtra, ", workSpecId: ", stringExtra, ", notificationType :");
        sbM8499p.append(intExtra2);
        sbM8499p.append(")");
        c13066yM22547e.m22549a(f23926M, sbM8499p.toString());
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C13050n c13050n = new C13050n(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f23933e;
        linkedHashMap.put(c5342k, c13050n);
        C13050n c13050n2 = (C13050n) linkedHashMap.get(this.f23932d);
        if (c13050n2 == null) {
            this.f23932d = c5342k;
        } else {
            this.f23928L.f3470d.notify(intExtra, notification);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i11 |= ((C13050n) ((Map.Entry) it.next()).getValue()).f48205b;
            }
            c13050n = new C13050n(c13050n2.f48204a, c13050n2.f48206c, i11);
        }
        SystemForegroundService systemForegroundService = this.f23928L;
        int i12 = c13050n.f48204a;
        int i13 = c13050n.f48205b;
        Notification notification2 = c13050n.f48206c;
        systemForegroundService.getClass();
        String str = SystemForegroundService.f3467e;
        try {
            systemForegroundService.startForeground(i12, notification2, i13);
        } catch (ForegroundServiceStartNotAllowedException e2) {
            if (C13066y.m22547e().f48232a <= 5) {
                Log.w(str, "Unable to start foreground service", e2);
            }
        } catch (SecurityException e11) {
            if (C13066y.m22547e().f48232a <= 5) {
                Log.w(str, "Unable to start foreground service", e11);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12549e() {
        this.f23928L = null;
        synchronized (this.f23931c) {
            try {
                Iterator it = this.f23935s.values().iterator();
                while (it.hasNext()) {
                    ((Job) it.next()).mo2419e(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0131g c0131g = this.f23929a.f318f;
        synchronized (c0131g.f363k) {
            c0131g.f362j.remove(this);
        }
    }
}
