package p106dy;

import ec.C4223b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.Channel;
import p021ay.AbstractC0867a;
import p021ay.C0869a1;
import p160fy.C4927q;
import p271kx.C6455o;
import ru.EnumC9174a;

/* JADX INFO: renamed from: dy.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4065n extends AbstractC0867a implements Channel {

    /* JADX INFO: renamed from: d */
    public final C4061j f20954d;

    public AbstractC4065n(CoroutineContext coroutineContext, C4061j c4061j, boolean z9, boolean z11) {
        super(coroutineContext, z9, z11);
        this.f20954d = c4061j;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: B */
    public final void mo2400B(CancellationException cancellationException) {
        this.f20954d.m11493l(cancellationException, true);
        m2399A(cancellationException);
    }

    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: b */
    public boolean mo11472b(Throwable th2) {
        return this.f20954d.m11493l(th2, false);
    }

    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: c */
    public Object mo11473c(Object obj) {
        return this.f20954d.mo11473c(obj);
    }

    @Override // p021ay.C0891h1, kotlinx.coroutines.Job
    /* JADX INFO: renamed from: e */
    public final void mo2419e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C0869a1(mo2326E(), null, this);
        }
        mo2400B(cancellationException);
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: f */
    public final C6455o mo11469f() {
        return this.f20954d.mo11469f();
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: g */
    public final Object mo11470g(C4927q c4927q) {
        C4061j c4061j = this.f20954d;
        c4061j.getClass();
        Object objM11477D = C4061j.m11477D(c4061j, c4927q);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM11477D;
    }

    @Override // p106dy.InterfaceC4051b0
    /* JADX INFO: renamed from: i */
    public final Object mo11471i() {
        return this.f20954d.mo11471i();
    }

    @Override // p106dy.InterfaceC4051b0
    public final C4056e iterator() {
        C4061j c4061j = this.f20954d;
        c4061j.getClass();
        return new C4056e(c4061j);
    }

    @Override // p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: k */
    public Object mo11474k(Object obj, Continuation continuation) {
        return this.f20954d.mo11474k(obj, continuation);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m11508t0(C4075x c4075x) {
        C4223b c4223b;
        C4061j c4061j = this.f20954d;
        c4061j.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4061j.f20924M;
        if (atomicReferenceFieldUpdater.compareAndSet(c4061j, null, c4075x)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(c4061j);
            c4223b = AbstractC4063l.f20949q;
            if (obj != c4223b) {
                if (obj == AbstractC4063l.f20950r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(c4061j, c4223b, AbstractC4063l.f20950r));
        c4075x.invoke(c4061j.m11498q());
    }
}
