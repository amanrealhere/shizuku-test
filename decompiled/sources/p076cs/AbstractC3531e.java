package p076cs;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import lu.C6866o;
import mu.C7341x;
import p003a2.C0069z0;
import p021ay.AbstractC0899k0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p021ay.InterfaceC0922s;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p405qu.InterfaceC8701e;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: cs.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3531e implements InterfaceC3530d {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19319d = AtomicIntegerFieldUpdater.newUpdater(AbstractC3531e.class, "closed");

    /* JADX INFO: renamed from: a */
    public final String f19320a;

    /* JADX INFO: renamed from: b */
    public final ExecutorC6236e f19321b;

    /* JADX INFO: renamed from: c */
    public final C6866o f19322c;
    private volatile /* synthetic */ int closed = 0;

    public AbstractC3531e(String str) {
        this.f19320a = str;
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f19321b = ExecutorC6236e.f27668c;
        this.f19322c = AbstractC11248pe.m20529b(new C0069z0(8, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (f19319d.compareAndSet(this, 0, 1)) {
            InterfaceC8701e interfaceC8701eMo2090U = mo1514d().mo2090U(C0940y.f3999b);
            InterfaceC0922s interfaceC0922s = interfaceC8701eMo2090U instanceof InterfaceC0922s ? (InterfaceC0922s) interfaceC8701eMo2090U : null;
            if (interfaceC0922s == null) {
                return;
            }
            ((C0873b1) interfaceC0922s).m2335q0();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public CoroutineContext mo1514d() {
        return (CoroutineContext) this.f19322c.getValue();
    }

    @Override // p076cs.InterfaceC3530d
    /* JADX INFO: renamed from: p */
    public Set mo10770p() {
        return C7341x.f30923a;
    }
}
