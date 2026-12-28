package p040c0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;

/* JADX INFO: renamed from: c0.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1294o0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6415t f5346b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f5347c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC1281i f5348d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1291n f5349e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function1 f5350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1294o0(C6415t c6415t, float f11, InterfaceC1281i interfaceC1281i, C1291n c1291n, Function1 function1) {
        super(1);
        this.f5346b = c6415t;
        this.f5347c = f11;
        this.f5348d = interfaceC1281i;
        this.f5349e = c1291n;
        this.f5350f = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f5346b.f28155a;
        AbstractC6405j.m14275c(obj2);
        AbstractC1273e.m3008f((C1287l) obj2, jLongValue, this.f5347c, this.f5348d, this.f5349e, this.f5350f);
        return Unit.f28134a;
    }
}
