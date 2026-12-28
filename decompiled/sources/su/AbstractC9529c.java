package su;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p021ay.C0904m;
import p203hy.AbstractC5516a;
import p203hy.C5521f;
import p405qu.C8699c;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;

/* JADX INFO: renamed from: su.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9529c extends AbstractC9527a {
    private final CoroutineContext _context;
    private transient Continuation<Object> intercepted;

    public AbstractC9529c(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation);
        this._context = coroutineContext;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        AbstractC6405j.m14275c(coroutineContext);
        return coroutineContext;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        InterfaceC8700d interfaceC8700d = (InterfaceC8700d) getContext().mo2090U(C8699c.f36529a);
        Continuation<Object> c5521f = interfaceC8700d != null ? new C5521f((AbstractC6422a) interfaceC8700d, this) : this;
        this.intercepted = c5521f;
        return c5521f;
    }

    @Override // su.AbstractC9527a
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            InterfaceC8701e interfaceC8701eMo2090U = getContext().mo2090U(C8699c.f36529a);
            AbstractC6405j.m14275c(interfaceC8701eMo2090U);
            C5521f c5521f = (C5521f) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5521f.f25368H;
            while (atomicReferenceFieldUpdater.get(c5521f) == AbstractC5516a.f25357c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(c5521f);
            C0904m c0904m = obj instanceof C0904m ? (C0904m) obj : null;
            if (c0904m != null) {
                c0904m.m2456l();
            }
        }
        this.intercepted = C9528b.f39164a;
    }

    public AbstractC9529c(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }
}
