package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p163g0.InterfaceC4996z0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8389f1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function2 f35558H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ int f35559L;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35560b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f35561c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function3 f35562d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Function2 f35563e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function2 f35564f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC4996z0 f35565s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8389f1(int i11, Function2 function2, Function3 function3, Function2 function4, Function2 function5, InterfaceC4996z0 interfaceC4996z0, Function2 function6, int i12) {
        super(2);
        this.f35560b = i11;
        this.f35561c = function2;
        this.f35562d = function3;
        this.f35563e = function4;
        this.f35564f = function5;
        this.f35565s = interfaceC4996z0;
        this.f35558H = function6;
        this.f35559L = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        AbstractC8393g1.m17500b(this.f35560b, this.f35561c, this.f35562d, this.f35563e, this.f35564f, this.f35565s, this.f35558H, (C9663o) obj, C9629d.m18758P(this.f35559L | 1));
        return Unit.f28134a;
    }
}
