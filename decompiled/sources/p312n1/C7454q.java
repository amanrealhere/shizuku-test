package p312n1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: n1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7454q extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f31187b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7455r f31188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7454q(C7455r c7455r, int i11) {
        super(1);
        this.f31187b = i11;
        this.f31188c = c7455r;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f31187b) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                C7455r c7455r = this.f31188c;
                return Double.valueOf(c7455r.f31200n.mo15314g(AbstractC11346v1.m20594a(dDoubleValue, c7455r.f31191e, c7455r.f31192f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                C7455r c7455r2 = this.f31188c;
                return Double.valueOf(AbstractC11346v1.m20594a(c7455r2.f31197k.mo15314g(dDoubleValue2), c7455r2.f31191e, c7455r2.f31192f));
        }
    }
}
