package lu;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p405qu.C8703g;
import p463ty.C9919r;

/* JADX INFO: renamed from: lu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6853b implements Continuation {

    /* JADX INFO: renamed from: a */
    public C9919r f29823a;

    /* JADX INFO: renamed from: b */
    public Continuation f29824b;

    /* JADX INFO: renamed from: c */
    public Object f29825c;

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return C8703g.f36530a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f29824b = null;
        this.f29825c = obj;
    }
}
