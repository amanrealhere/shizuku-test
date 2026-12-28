package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p135f1.InterfaceC4519l;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;
import p572y2.C12254k;

/* JADX INFO: renamed from: q0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8395h extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function2 f35586H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC7052h0 f35587L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ long f35588M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ long f35589Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C12254k f35590V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ long f35591X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ long f35592Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ float f35593Z;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35594b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f35595c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0972b f35596d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4519l f35597e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function2 f35598f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ int f35599h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ int f35600i2;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function2 f35601s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8395h(Function0 function0, C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, Function2 function4, InterfaceC7052h0 interfaceC7052h0, long j11, long j12, long j13, long j14, float f11, C12254k c12254k, int i11, int i12, int i13) {
        super(2);
        this.f35594b = i13;
        this.f35595c = function0;
        this.f35596d = c0972b;
        this.f35597e = interfaceC4519l;
        this.f35598f = function2;
        this.f35601s = function3;
        this.f35586H = function4;
        this.f35587L = interfaceC7052h0;
        this.f35588M = j11;
        this.f35589Q = j12;
        this.f35591X = j13;
        this.f35592Y = j14;
        this.f35593Z = f11;
        this.f35590V1 = c12254k;
        this.f35599h2 = i11;
        this.f35600i2 = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f35594b) {
            case 0:
                ((Number) obj2).intValue();
                int iM18758P = C9629d.m18758P(this.f35599h2 | 1);
                int iM18758P2 = C9629d.m18758P(this.f35600i2);
                AbstractC8399i.m17503c(this.f35595c, this.f35596d, this.f35597e, this.f35598f, this.f35601s, this.f35586H, this.f35587L, this.f35588M, this.f35589Q, this.f35591X, this.f35592Y, this.f35593Z, this.f35590V1, (C9663o) obj, iM18758P, iM18758P2);
                break;
            default:
                ((Number) obj2).intValue();
                int iM18758P3 = C9629d.m18758P(this.f35599h2 | 1);
                int i11 = this.f35600i2;
                AbstractC8468z0.m17530a(this.f35595c, this.f35596d, this.f35597e, this.f35598f, this.f35601s, this.f35586H, this.f35587L, this.f35588M, this.f35589Q, this.f35591X, this.f35592Y, this.f35593Z, this.f35590V1, (C9663o) obj, iM18758P3, i11);
                break;
        }
        return Unit.f28134a;
    }
}
