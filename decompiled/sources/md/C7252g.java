package md;

import android.os.HandlerThread;
import android.os.Looper;
import ca.C1610h;
import ca.C1615m;
import java.util.concurrent.Callable;
import p005a4.RunnableC0089a;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: md.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7252g {

    /* JADX INFO: renamed from: b */
    public static final Object f30713b = new Object();

    /* JADX INFO: renamed from: c */
    public static C7252g f30714c;

    /* JADX INFO: renamed from: a */
    public final HandlerC8928e f30715a;

    public C7252g(Looper looper) {
        HandlerC8928e handlerC8928e = new HandlerC8928e(looper);
        Looper.getMainLooper();
        this.f30715a = handlerC8928e;
    }

    /* JADX INFO: renamed from: a */
    public static C7252g m15602a() {
        C7252g c7252g;
        synchronized (f30713b) {
            try {
                if (f30714c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f30714c = new C7252g(handlerThread.getLooper());
                }
                c7252g = f30714c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7252g;
    }

    /* JADX INFO: renamed from: b */
    public static C1615m m15603b(Callable callable) {
        C1610h c1610h = new C1610h();
        EnumC7258m.zza.execute(new RunnableC0089a(21, callable, c1610h));
        return c1610h.f6535a;
    }
}
