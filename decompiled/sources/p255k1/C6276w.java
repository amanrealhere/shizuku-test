package p255k1;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: k1.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6276w extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6274u f27743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6276w(C6274u c6274u, int i11) {
        super(0);
        this.f27742b = i11;
        this.f27743c = c6274u;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27742b) {
            case 0:
                this.f27743c.m14122v0();
                break;
            default:
                C6274u c6274u = this.f27743c;
                if (c6274u.f22174a.f22173Y) {
                    AbstractC6258e.m14079A(c6274u);
                }
                break;
        }
        return Unit.f28134a;
    }
}
