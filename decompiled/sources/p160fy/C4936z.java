package p160fy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: renamed from: fy.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C4936z implements Continuation, CoroutineStackFrame {

    /* JADX INFO: renamed from: a */
    public final Continuation f23423a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f23424b;

    public C4936z(Continuation continuation, CoroutineContext coroutineContext) {
        this.f23423a = continuation;
        this.f23424b = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f23423a;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f23424b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f23423a.resumeWith(obj);
    }
}
