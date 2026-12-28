package p517w1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: w1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10896a extends CancellationException {

    /* JADX INFO: renamed from: a */
    public static final C10896a f43444a = new C10896a();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC10914s.f43499a);
        return this;
    }
}
