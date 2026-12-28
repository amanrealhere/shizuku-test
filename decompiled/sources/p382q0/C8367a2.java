package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8367a2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function3 f35425H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ float f35426L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ float f35427M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ int f35428Q;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8372b2 f35429b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8418m2 f35430c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519l f35431d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35432e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8453v1 f35433f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function2 f35434s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8367a2(C8372b2 c8372b2, C8418m2 c8418m2, InterfaceC4519l interfaceC4519l, boolean z9, C8453v1 c8453v1, Function2 function2, Function3 function3, float f11, float f12, int i11) {
        super(2);
        this.f35429b = c8372b2;
        this.f35430c = c8418m2;
        this.f35431d = interfaceC4519l;
        this.f35432e = z9;
        this.f35433f = c8453v1;
        this.f35434s = function2;
        this.f35425H = function3;
        this.f35426L = f11;
        this.f35427M = f12;
        this.f35428Q = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        this.f35429b.m17490b(this.f35430c, this.f35431d, this.f35432e, this.f35433f, this.f35434s, this.f35425H, this.f35426L, this.f35427M, (C9663o) obj, C9629d.m18758P(this.f35428Q | 1));
        return Unit.f28134a;
    }
}
