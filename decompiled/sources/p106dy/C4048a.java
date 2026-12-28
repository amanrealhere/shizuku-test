package p106dy;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0940y;

/* JADX INFO: renamed from: dy.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4048a extends AbstractC4065n implements InterfaceC4050b {
    public C4048a(CoroutineContext coroutineContext, C4061j c4061j, boolean z9) {
        super(coroutineContext, c4061j, false, z9);
        m2414Z((Job) coroutineContext.mo2090U(C0940y.f3999b));
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: V */
    public final boolean mo2412V(Throwable th2) {
        AbstractC0878d0.m2381w(th2, this.f3891c);
        return true;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: i0 */
    public final void mo2424i0(Throwable th2) {
        CancellationException cancellationExceptionM2359a = null;
        if (th2 != null) {
            cancellationExceptionM2359a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionM2359a == null) {
                cancellationExceptionM2359a = AbstractC0878d0.m2359a(getClass().getSimpleName().concat(" was cancelled"), th2);
            }
        }
        this.f20954d.mo11468e(cancellationExceptionM2359a);
    }
}
