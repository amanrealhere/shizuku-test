package p213i7;

import android.content.Context;
import android.os.PowerManager;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: i7.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5657k {
    static {
        AbstractC6405j.m14277e(C13066y.m22548g("WakeLocks"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final PowerManager.WakeLock m13185a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strConcat = "WorkManager: ".concat("ProcessorForegroundLck");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, strConcat);
        synchronized (C5658l.f25762a) {
        }
        AbstractC6405j.m14275c(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
