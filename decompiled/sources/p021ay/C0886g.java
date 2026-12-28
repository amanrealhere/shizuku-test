package p021ay;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ay.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0886g extends AbstractC0867a {

    /* JADX INFO: renamed from: d */
    public final Thread f3931d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0926t0 f3932e;

    public C0886g(CoroutineContext coroutineContext, Thread thread, AbstractC0926t0 abstractC0926t0) {
        super(coroutineContext, true, true);
        this.f3931d = thread;
        this.f3932e = abstractC0926t0;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: m */
    public final void mo2392m(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f3931d;
        if (AbstractC6405j.m14274b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
