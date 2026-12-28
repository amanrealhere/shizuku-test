package p474u9;

import java.util.concurrent.CancellationException;
import p021ay.AbstractC0878d0;
import p106dy.InterfaceC4051b0;

/* JADX INFO: renamed from: u9.a7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10063a7 {
    /* JADX INFO: renamed from: a */
    public static final void m19324a(InterfaceC4051b0 interfaceC4051b0, Throwable th2) {
        CancellationException cancellationExceptionM2359a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (cancellationExceptionM2359a == null) {
            cancellationExceptionM2359a = AbstractC0878d0.m2359a("Channel was consumed, consumer had failed", th2);
        }
        interfaceC4051b0.mo11468e(cancellationExceptionM2359a);
    }
}
