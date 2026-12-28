package p037bu;

import android.os.Trace;
import gu.AbstractC5185o;
import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p336o4.C7801h;

/* JADX INFO: renamed from: bu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1203a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5105a;

    /* JADX INFO: renamed from: a */
    private final void m2906a() {
    }

    /* JADX INFO: renamed from: b */
    private final void m2907b() {
    }

    /* JADX INFO: renamed from: c */
    private final void m2908c() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5105a) {
            case 0:
            case 1:
                return;
            case 2:
                for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : new ArrayList(AbstractC5185o.f24224d.keySet())) {
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        AbstractC5185o.f24224d.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                return;
            case 3:
                return;
            default:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C7801h.m16534c()) {
                        C7801h.m16533a().m16536d();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public String toString() {
        switch (this.f5105a) {
            case 0:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }
}
