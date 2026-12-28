package p040c0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;

/* JADX INFO: renamed from: c0.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1292n0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function1 f5338H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6415t f5339b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5340c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC1281i f5341d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC1301s f5342e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1291n f5343f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f5344s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1292n0(C6415t c6415t, Object obj, InterfaceC1281i interfaceC1281i, AbstractC1301s abstractC1301s, C1291n c1291n, float f11, Function1 function1) {
        super(1);
        this.f5339b = c6415t;
        this.f5340c = obj;
        this.f5341d = interfaceC1281i;
        this.f5342e = abstractC1301s;
        this.f5343f = c1291n;
        this.f5344s = f11;
        this.f5338H = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC1281i interfaceC1281i = this.f5341d;
        C1287l c1287l = new C1287l(this.f5340c, interfaceC1281i.mo3017i(), this.f5342e, jLongValue, interfaceC1281i.mo3021m(), jLongValue, new C1290m0(this.f5343f, 0));
        AbstractC1273e.m3008f(c1287l, jLongValue, this.f5344s, this.f5341d, this.f5343f, this.f5338H);
        this.f5339b.f28155a = c1287l;
        return Unit.f28134a;
    }
}
