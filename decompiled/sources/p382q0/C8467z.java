package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p163g0.C4970m0;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C8467z extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f35922H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f35923L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function3 f35924M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35925b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4519l f35926c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35927d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f35928e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f35929f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f35930s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8467z(Object obj, InterfaceC4519l interfaceC4519l, boolean z9, Object obj2, Object obj3, Object obj4, Function3 function3, int i11, int i12) {
        super(2);
        this.f35925b = i12;
        this.f35929f = obj;
        this.f35926c = interfaceC4519l;
        this.f35927d = z9;
        this.f35930s = obj2;
        this.f35922H = obj3;
        this.f35923L = obj4;
        this.f35924M = function3;
        this.f35928e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f35925b) {
            case 0:
                ((Number) obj2).intValue();
                Function0 function0 = (Function0) this.f35929f;
                InterfaceC7052h0 interfaceC7052h0 = (InterfaceC7052h0) this.f35930s;
                C8431q c8431q = (C8431q) this.f35922H;
                C4970m0 c4970m0 = (C4970m0) this.f35923L;
                AbstractC8468z0.m17535f(function0, this.f35926c, this.f35927d, interfaceC7052h0, c8431q, c4970m0, this.f35924M, (C9663o) obj, C9629d.m18758P(this.f35928e | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C8418m2 c8418m2 = (C8418m2) this.f35929f;
                C8453v1 c8453v1 = (C8453v1) this.f35930s;
                C4462i c4462i = (C4462i) this.f35922H;
                C0972b c0972b = (C0972b) this.f35923L;
                C0972b c0972b2 = (C0972b) this.f35924M;
                AbstractC8410k2.m17508c(c8418m2, this.f35926c, this.f35927d, c8453v1, c4462i, c0972b, c0972b2, (C9663o) obj, C9629d.m18758P(this.f35928e | 1));
                break;
        }
        return Unit.f28134a;
    }
}
