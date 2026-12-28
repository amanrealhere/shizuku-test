package p382q0;

import androidx.compose.material3.AbstractC0296a;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8446t2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f35827H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35828b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f35829c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35830d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8438r2 f35831e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4462i f35832f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC7052h0 f35833s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8446t2(InterfaceC4519l interfaceC4519l, boolean z9, boolean z11, C8438r2 c8438r2, C4462i c4462i, InterfaceC7052h0 interfaceC7052h0, int i11) {
        super(2);
        this.f35828b = interfaceC4519l;
        this.f35829c = z9;
        this.f35830d = z11;
        this.f35831e = c8438r2;
        this.f35832f = c4462i;
        this.f35833s = interfaceC7052h0;
        this.f35827H = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        AbstractC0296a.m774b(this.f35828b, this.f35829c, this.f35830d, this.f35831e, this.f35832f, this.f35833s, (C9663o) obj, C9629d.m18758P(this.f35827H | 1));
        return Unit.f28134a;
    }
}
