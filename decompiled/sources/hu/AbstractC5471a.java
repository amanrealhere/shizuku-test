package hu;

import com.google.common.util.concurrent.C1728c;

/* JADX INFO: renamed from: hu.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5471a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f25212a = 0;

    static {
        new C1728c("No further exceptions", 2);
    }

    /* JADX INFO: renamed from: a */
    public static RuntimeException m13014a(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
        return th2 instanceof RuntimeException ? (RuntimeException) th2 : new RuntimeException(th2);
    }
}
