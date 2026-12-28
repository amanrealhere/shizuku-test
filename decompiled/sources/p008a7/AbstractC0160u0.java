package p008a7;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0904m;
import p545x9.AbstractC11698d8;
import p606z6.AbstractC13065x;
import p606z6.C13066y;
import p606z6.EnumC13044k;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: a7.u0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0160u0 {

    /* JADX INFO: renamed from: a */
    public static final String f460a;

    static {
        String strM22548g = C13066y.m22548g("WorkerWrapper");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f460a = strM22548g;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m389a(ListenableFuture listenableFuture, AbstractC13065x abstractC13065x, AbstractC9534h abstractC9534h) throws Throwable {
        Object obj;
        try {
            int i11 = 0;
            if (!listenableFuture.isDone()) {
                C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9534h));
                c0904m.m2459p();
                listenableFuture.addListener(new RunnableC0145n(listenableFuture, c0904m, 0), EnumC13044k.INSTANCE);
                c0904m.m2461s(new C0158t0(i11, abstractC13065x, listenableFuture));
                Object objM2458o = c0904m.m2458o();
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                return objM2458o;
            }
            while (true) {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    i11 = 1;
                } catch (Throwable th2) {
                    if (i11 != 0) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (i11 != 0) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            AbstractC6405j.m14275c(cause);
            throw cause;
        }
    }
}
