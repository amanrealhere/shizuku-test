package p382q0;

import androidx.compose.foundation.layout.AbstractC0290c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p025b2.C0988h;
import p079d0.C3665q;
import p135f1.AbstractC4520m;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4948c1;
import p163g0.AbstractC4961i;
import p163g0.InterfaceC4996z0;
import p256k2.C6286c0;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p522w9.AbstractC11131jb;

/* JADX INFO: renamed from: q0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C8407k extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f35644H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f35645L;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35646b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0972b f35647c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function2 f35648d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f35649e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4996z0 f35650f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8466y2 f35651s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8407k(C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function3 function3, float f11, InterfaceC4996z0 interfaceC4996z0, C8466y2 c8466y2, int i11) {
        super(2);
        this.f35647c = c0972b;
        this.f35644H = interfaceC4519l;
        this.f35648d = function2;
        this.f35645L = function3;
        this.f35649e = f11;
        this.f35650f = interfaceC4996z0;
        this.f35651s = c8466y2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f35646b;
        Unit unit = Unit.f28134a;
        Object obj3 = this.f35645L;
        Object obj4 = this.f35644H;
        switch (i11) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    C0988h c0988h = AbstractC4948c1.f23465a;
                    InterfaceC4519l interfaceC4519lM755c = AbstractC0290c.m755c(AbstractC11131jb.m20428b(AbstractC4520m.m11934a(C4516i.f22167a, new C3665q(2, this.f35650f))), this.f35649e);
                    boolean zM18861f = c9663o.m18861f(null);
                    Object objM18834G = c9663o.m18834G();
                    if (zM18861f || objM18834G == C9654l.f39858a) {
                        objM18834G = new C8403j();
                        c9663o.m18852Z(objM18834G);
                    }
                    C8466y2 c8466y2 = this.f35651s;
                    AbstractC8427p.m17516c(interfaceC4519lM755c, (C8403j) objM18834G, c8466y2.f35919c, c8466y2.f35920d, c8466y2.f35921e, this.f35647c, (C6286c0) obj3, AbstractC4961i.f23490e, AbstractC4961i.f23486a, this.f35648d, (C0972b) obj4, c9663o, 113246208, 3126);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iM18758P = C9629d.m18758P(7);
                C0972b c0972b = this.f35647c;
                Function2 function2 = this.f35648d;
                AbstractC8427p.m17515b(c0972b, (InterfaceC4519l) obj4, function2, (Function3) obj3, this.f35649e, this.f35650f, this.f35651s, (C9663o) obj, iM18758P);
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8407k(InterfaceC4996z0 interfaceC4996z0, float f11, C8466y2 c8466y2, C0972b c0972b, C6286c0 c6286c0, Function2 function2, C0972b c0972b2) {
        super(2);
        this.f35650f = interfaceC4996z0;
        this.f35649e = f11;
        this.f35651s = c8466y2;
        this.f35647c = c0972b;
        this.f35645L = c6286c0;
        this.f35648d = function2;
        this.f35644H = c0972b2;
    }
}
