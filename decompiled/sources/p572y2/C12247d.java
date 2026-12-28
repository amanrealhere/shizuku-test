package p572y2;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.AbstractC0977g;
import p135f1.C4516i;
import p208i2.AbstractC5613j;
import p450t0.C9663o;
import p450t0.InterfaceC9679t0;
import p578y9.AbstractC12596qd;

/* JADX INFO: renamed from: y2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12247d extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46452b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC9679t0 f46453c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12247d(InterfaceC9679t0 interfaceC9679t0, int i11) {
        super(2);
        this.f46452b = i11;
        this.f46453c = interfaceC9679t0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46452b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    ((Function2) this.f46453c.getValue()).invoke(c9663o, 0);
                }
                break;
            default:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    AbstractC12596qd.m22127b(AbstractC5613j.m13123a(C4516i.f22167a, C12246c.f46451b), AbstractC0977g.m2520b(-533674951, new C12247d(this.f46453c, 0), c9663o2), c9663o2, 48);
                }
                break;
        }
        return Unit.f28134a;
    }
}
