package p076cs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p021ay.InterfaceC0905m0;

/* JADX INFO: renamed from: cs.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3537k extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19328b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0905m0 f19329c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3537k(InterfaceC0905m0 interfaceC0905m0, int i11) {
        super(1);
        this.f19328b = i11;
        this.f19329c = interfaceC0905m0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19328b) {
            case 0:
                this.f19329c.dispose();
                break;
            default:
                this.f19329c.dispose();
                break;
        }
        return Unit.f28134a;
    }
}
