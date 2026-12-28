package p474u9;

import android.os.Looper;
import ca.AbstractC1611i;
import ca.C1612j;
import ca.C1615m;
import ca.InterfaceC1604b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p403qr.C8642l;

/* JADX INFO: renamed from: u9.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10144i0 {
    /* JADX INFO: renamed from: a */
    public static Object m19390a(C1615m c1615m) throws InterruptedException {
        String name;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && ((name = looperMyLooper.getThread().getName()) == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler")))) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        if (c1615m.m3460e()) {
            return m19391b(c1615m);
        }
        C8642l c8642l = new C8642l((byte) 0, 6);
        Executor executor = AbstractC1611i.f6537b;
        c1615m.m3457b(executor, c8642l);
        c1615m.m3456a(executor, c8642l);
        c1615m.f6546b.m13933m(new C1612j(executor, (InterfaceC1604b) c8642l));
        c1615m.m3467l();
        ((CountDownLatch) c8642l.f36396b).await();
        return m19391b(c1615m);
    }

    /* JADX INFO: renamed from: b */
    public static Object m19391b(C1615m c1615m) throws ExecutionException {
        if (c1615m.m3461f()) {
            return c1615m.m3459d();
        }
        if (c1615m.f6548d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(c1615m.m3458c());
    }
}
