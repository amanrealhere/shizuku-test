package p203hy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import p021ay.AbstractC0867a;
import p021ay.AbstractC0878d0;
import p545x9.AbstractC11698d8;

/* JADX INFO: renamed from: hy.p */
/* JADX INFO: loaded from: classes2.dex */
public class C5531p extends AbstractC0867a implements CoroutineStackFrame {

    /* JADX INFO: renamed from: d */
    public final Continuation f25394d;

    public C5531p(Continuation continuation, CoroutineContext coroutineContext) {
        super(coroutineContext, true, true);
        this.f25394d = continuation;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2417c0() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f25394d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: m */
    public void mo2392m(Object obj) {
        AbstractC5516a.m13050h(AbstractC0878d0.m2347E(obj), AbstractC11698d8.m20977b(this.f25394d));
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: n */
    public void mo2396n(Object obj) {
        this.f25394d.resumeWith(AbstractC0878d0.m2347E(obj));
    }
}
