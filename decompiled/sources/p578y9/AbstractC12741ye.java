package p578y9;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0145n;
import p021ay.C0904m;
import p334o2.C7774e;
import p545x9.AbstractC11698d8;
import p602z2.AbstractC12971g;
import p602z2.EnumC12976l;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: y9.ye */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12741ye {
    /* JADX INFO: renamed from: a */
    public static final Object m22251a(ListenableFuture listenableFuture, AbstractC9534h abstractC9534h) {
        try {
            if (listenableFuture.isDone()) {
                return AbstractC12971g.m22509e(listenableFuture);
            }
            C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9534h));
            c0904m.m2459p();
            listenableFuture.addListener(new RunnableC0145n(listenableFuture, c0904m, 1), EnumC12976l.INSTANCE);
            c0904m.m2461s(new C7774e(10, listenableFuture));
            Object objM2458o = c0904m.m2458o();
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            return objM2458o;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            AbstractC6405j.m14275c(cause);
            throw cause;
        }
    }
}
