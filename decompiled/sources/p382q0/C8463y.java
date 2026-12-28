package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p163g0.C4970m0;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C8463y extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8451v f35904H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C4970m0 f35905L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function3 f35906M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ int f35907Q;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35908b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f35909c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519l f35910d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35911e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC7052h0 f35912f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8431q f35913s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8463y(Function0 function0, InterfaceC4519l interfaceC4519l, boolean z9, InterfaceC7052h0 interfaceC7052h0, C8431q c8431q, C8451v c8451v, C4970m0 c4970m0, Function3 function3, int i11, int i12) {
        super(2);
        this.f35908b = i12;
        this.f35909c = function0;
        this.f35910d = interfaceC4519l;
        this.f35911e = z9;
        this.f35912f = interfaceC7052h0;
        this.f35913s = c8431q;
        this.f35904H = c8451v;
        this.f35905L = c4970m0;
        this.f35906M = function3;
        this.f35907Q = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f35908b) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC8468z0.m17531b(this.f35909c, this.f35910d, this.f35911e, this.f35912f, this.f35913s, this.f35904H, this.f35905L, this.f35906M, (C9663o) obj, C9629d.m18758P(this.f35907Q | 1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC8468z0.m17533d(this.f35909c, this.f35910d, this.f35911e, this.f35912f, this.f35913s, this.f35904H, this.f35905L, this.f35906M, (C9663o) obj, C9629d.m18758P(this.f35907Q | 1));
                break;
        }
        return Unit.f28134a;
    }
}
