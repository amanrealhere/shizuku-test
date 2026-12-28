package p006a5;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: a5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0113c {

    /* JADX INFO: renamed from: f */
    public static final Object f296f = new Object();

    /* JADX INFO: renamed from: g */
    public static C0113c f297g;

    /* JADX INFO: renamed from: a */
    public final Context f298a;

    /* JADX INFO: renamed from: b */
    public final HashMap f299b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f300c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f301d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HandlerC0111a f302e;

    public C0113c(Context context) {
        this.f298a = context;
        this.f302e = new HandlerC0111a(this, context.getMainLooper(), 0);
    }

    /* JADX INFO: renamed from: a */
    public static C0113c m332a(Activity activity) {
        C0113c c0113c;
        synchronized (f296f) {
            try {
                if (f297g == null) {
                    f297g = new C0113c(activity.getApplicationContext());
                }
                c0113c = f297g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0113c;
    }

    /* JADX INFO: renamed from: b */
    public final void m333b(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f299b) {
            try {
                ArrayList arrayList = (ArrayList) this.f299b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C0112b c0112b = (C0112b) arrayList.get(size);
                    c0112b.f295d = true;
                    for (int i11 = 0; i11 < c0112b.f292a.countActions(); i11++) {
                        String action = c0112b.f292a.getAction(i11);
                        ArrayList arrayList2 = (ArrayList) this.f300c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                C0112b c0112b2 = (C0112b) arrayList2.get(size2);
                                if (c0112b2.f293b == broadcastReceiver) {
                                    c0112b2.f295d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f300c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
