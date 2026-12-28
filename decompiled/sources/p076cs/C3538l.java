package p076cs;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p021ay.C0873b1;

/* JADX INFO: renamed from: cs.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C3538l extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19330b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0873b1 f19331c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3538l(C0873b1 c0873b1, int i11) {
        super(1);
        this.f19330b = i11;
        this.f19331c = c0873b1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19330b) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    this.f19331c.mo2400B(new CancellationException(th2.getMessage()));
                }
                break;
            default:
                this.f19331c.m2335q0();
                break;
        }
        return Unit.f28134a;
    }
}
