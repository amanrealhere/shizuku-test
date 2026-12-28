package su;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p405qu.C8703g;

/* JADX INFO: renamed from: su.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9532f extends AbstractC9527a {
    public AbstractC9532f(Continuation continuation) {
        super(continuation);
        if (continuation != null && continuation.getContext() != C8703g.f36530a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return C8703g.f36530a;
    }
}
