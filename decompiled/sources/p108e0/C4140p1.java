package p108e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p040c0.C1271d;
import p040c0.C1293o;
import p104dv.AbstractC4040a;
import p382q0.C8462x2;

/* JADX INFO: renamed from: e0.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4140p1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21151b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f21152c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f21153d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f21154e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4140p1(AbstractC0055s0 abstractC0055s0, C8462x2 c8462x2, float f11) {
        super(1);
        this.f21153d = abstractC0055s0;
        this.f21154e = c8462x2;
        this.f21152c = f11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f21151b) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                C4143q1 c4143q1 = (C4143q1) this.f21153d;
                if (c4143q1.f21158b == Long.MIN_VALUE) {
                    c4143q1.f21158b = jLongValue;
                }
                float f11 = c4143q1.f21161e;
                C1293o c1293o = new C1293o(f11);
                float f12 = this.f21152c;
                C1293o c1293o2 = C4143q1.f21156f;
                long jMo2251f = f12 == 0.0f ? c4143q1.f21157a.mo2251f(new C1293o(f11), c1293o2, c4143q1.f21159c) : AbstractC4040a.m11466c((jLongValue - c4143q1.f21158b) / f12);
                float f13 = ((C1293o) c4143q1.f21157a.mo318o(jMo2251f, c1293o, c1293o2, c4143q1.f21159c)).f5345a;
                c4143q1.f21159c = (C1293o) c4143q1.f21157a.mo325v(jMo2251f, c1293o, c1293o2, c4143q1.f21159c);
                c4143q1.f21158b = jLongValue;
                float f14 = c4143q1.f21161e - f13;
                c4143q1.f21161e = f13;
                ((Function1) this.f21154e).invoke(Float.valueOf(f14));
                break;
            default:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) this.f21153d;
                C1271d c1271d = ((C8462x2) this.f21154e).f35900i2;
                AbstractC0053r0.m129f(abstractC0053r0, abstractC0055s0, (int) (c1271d != null ? ((Number) c1271d.m3001d()).floatValue() : this.f21152c), 0);
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4140p1(C4143q1 c4143q1, float f11, Function1 function1) {
        super(1);
        this.f21153d = c4143q1;
        this.f21152c = f11;
        this.f21154e = function1;
    }
}
