package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p299m1.InterfaceC7052h0;
import p437s0.AbstractC9365d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8391g extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f35572H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f35573L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function2 f35574M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C0972b f35575Q;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function2 f35576b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f35577c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7052h0 f35578d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f35579e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f35580f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f35581s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8391g(Function2 function2, Function2 function3, InterfaceC7052h0 interfaceC7052h0, long j11, float f11, long j12, long j13, long j14, Function2 function4, C0972b c0972b) {
        super(2);
        this.f35576b = function2;
        this.f35577c = function3;
        this.f35578d = interfaceC7052h0;
        this.f35579e = j11;
        this.f35580f = f11;
        this.f35581s = j12;
        this.f35572H = j13;
        this.f35573L = j14;
        this.f35574M = function4;
        this.f35575Q = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C9663o c9663o = (C9663o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC8399i.m17501a(AbstractC0977g.m2520b(1163543932, new C8387f(this.f35574M, this.f35575Q, 1), c9663o), null, this.f35576b, this.f35577c, this.f35578d, this.f35579e, this.f35580f, AbstractC8392g0.m17497d(AbstractC9365d.f38446a, c9663o), this.f35581s, this.f35572H, this.f35573L, c9663o, 6);
        }
        return Unit.f28134a;
    }
}
