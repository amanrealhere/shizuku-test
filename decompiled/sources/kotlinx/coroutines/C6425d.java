package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import p021ay.C0870a2;

/* JADX INFO: renamed from: kotlinx.coroutines.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6425d extends AbstractC6422a {

    /* JADX INFO: renamed from: c */
    public static final C6425d f28167c = new C6425d();

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        C0870a2 c0870a2 = (C0870a2) coroutineContext.mo2090U(C0870a2.f3895c);
        if (c0870a2 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c0870a2.f3896b = true;
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
