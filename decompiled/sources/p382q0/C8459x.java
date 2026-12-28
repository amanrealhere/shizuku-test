package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.C0020d0;
import p024b1.AbstractC0977g;
import p163g0.C4970m0;
import p412r0.AbstractC8814d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C8459x extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f35885b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4970m0 f35886c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function3 f35887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8459x(long j11, C4970m0 c4970m0, Function3 function3) {
        super(2);
        this.f35885b = j11;
        this.f35886c = c4970m0;
        this.f35887d = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C9663o c9663o = (C9663o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC8814d.m18061a(this.f35885b, ((C8368a3) c9663o.m18866k(AbstractC8378c3.f35491a)).f35447m, AbstractC0977g.m2520b(1327513942, new C0020d0(9, this.f35886c, this.f35887d), c9663o), c9663o, 384);
        }
        return Unit.f28134a;
    }
}
