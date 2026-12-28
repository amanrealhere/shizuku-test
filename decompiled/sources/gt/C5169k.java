package gt;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: gt.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5169k implements Continuation, CoroutineStackFrame {

    /* JADX INFO: renamed from: a */
    public int f24165a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5170l f24166b;

    public C5169k(C5170l c5170l) {
        this.f24166b = c5170l;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = C5168j.f24164a;
        int i11 = this.f24165a;
        C5170l c5170l = this.f24166b;
        if (i11 == Integer.MIN_VALUE) {
            this.f24165a = c5170l.f24171f;
        }
        int i12 = this.f24165a;
        if (i12 < 0) {
            this.f24165a = Integer.MIN_VALUE;
            continuation = null;
        } else {
            try {
                Continuation continuation2 = c5170l.f24170e[i12];
                if (continuation2 != null) {
                    this.f24165a = i12 - 1;
                    continuation = continuation2;
                }
            } catch (Throwable unused) {
            }
        }
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        C5170l c5170l = this.f24166b;
        Continuation[] continuationArr = c5170l.f24170e;
        int i11 = c5170l.f24171f;
        Continuation continuation = continuationArr[i11];
        if (continuation != this && continuation != null) {
            return continuation.getContext();
        }
        int i12 = i11 - 1;
        while (i12 >= 0) {
            int i13 = i12 - 1;
            Continuation continuation2 = continuationArr[i12];
            if (continuation2 != this && continuation2 != null) {
                return continuation2.getContext();
            }
            i12 = i13;
        }
        throw new IllegalStateException("Not started");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        boolean z9 = obj instanceof C6864m;
        C5170l c5170l = this.f24166b;
        if (!z9) {
            c5170l.m12630f(false);
            return;
        }
        Throwable thM14262a = Result.m14262a(obj);
        AbstractC6405j.m14275c(thM14262a);
        c5170l.m12631g(AbstractC11267qe.m20541a(thM14262a));
    }
}
