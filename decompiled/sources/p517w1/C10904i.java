package p517w1;

import java.util.concurrent.CancellationException;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: w1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10904i extends CancellationException {
    public C10904i(long j11) {
        super(AbstractC10177l0.m19438d(j11, "Timed out waiting for ", " ms"));
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC10914s.f43499a);
        return this;
    }
}
