package p522w9;

import af.C0254l;
import hu.AbstractC5471a;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import p004a3.AbstractC0073a;
import p037bu.AbstractC1204b;
import p530wt.AbstractC11520f;
import yt.C12891b;
import yt.C12892c;

/* JADX INFO: renamed from: w9.bb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10980bb {

    /* JADX INFO: renamed from: a */
    public static volatile C0254l f43758a;

    /* JADX INFO: renamed from: a */
    public static AbstractC11520f m20339a(Callable callable) {
        try {
            Object objCall = callable.call();
            AbstractC1204b.m2909a(objCall, "Scheduler Callable result can't be null");
            return (AbstractC11520f) objCall;
        } catch (Throwable th2) {
            throw AbstractC5471a.m13014a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20340b(Throwable th2) {
        C0254l c0254l = f43758a;
        if (!(th2 instanceof C12891b) && !(th2 instanceof IllegalStateException) && !(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof CompositeException)) {
            th2 = new C12892c(AbstractC0073a.m163o("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | ", th2), th2);
        }
        if (c0254l != null) {
            try {
                c0254l.mo574e(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th3);
            }
        }
        th2.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }
}
