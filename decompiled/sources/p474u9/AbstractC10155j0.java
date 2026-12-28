package p474u9;

import com.google.common.util.concurrent.C1740o;
import java.util.concurrent.Future;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: u9.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10155j0 {
    /* JADX INFO: renamed from: a */
    public static Object m19407a(Future future) {
        Object obj;
        AbstractC12580pf.m22116m("Future was expected to be done: %s", future, future.isDone());
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th2) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static C1740o m19408b(Object obj) {
        return obj == null ? C1740o.f7367b : new C1740o(obj);
    }
}
