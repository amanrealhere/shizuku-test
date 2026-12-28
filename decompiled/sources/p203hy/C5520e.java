package p203hy;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: hy.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5520e extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final transient CoroutineContext f25367a;

    public C5520e(CoroutineContext coroutineContext) {
        this.f25367a = coroutineContext;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f25367a.toString();
    }
}
