package p382q0;

import androidx.compose.foundation.selection.AbstractC0295b;
import androidx.compose.material3.MinimumInteractiveModifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3663p;
import p081d2.AbstractC3740e1;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p299m1.InterfaceC7052h0;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: q0.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8430p2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4462i f35760H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f35761L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function0 f35762M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ float f35763Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C0972b f35764X;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC7052h0 f35766c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35767d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f35768e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3663p f35769f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f35770s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8430p2(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, long j11, float f11, C3663p c3663p, boolean z9, C4462i c4462i, boolean z11, Function0 function0, float f12, C0972b c0972b) {
        super(2);
        this.f35765b = interfaceC4519l;
        this.f35766c = interfaceC7052h0;
        this.f35767d = j11;
        this.f35768e = f11;
        this.f35769f = c3663p;
        this.f35770s = z9;
        this.f35760H = c4462i;
        this.f35761L = z11;
        this.f35762M = function0;
        this.f35763Q = f12;
        this.f35764X = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9663o c9663o = (C9663o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            C9620a2 c9620a2 = AbstractC8440s0.f35815a;
            InterfaceC4519l interfaceC4519lM771a = AbstractC0295b.m771a(AbstractC8434q2.m17521b(this.f35765b.mo11932d(MinimumInteractiveModifier.f1381a), this.f35766c, AbstractC8434q2.m17522c(this.f35767d, this.f35768e, c9663o), this.f35769f, ((InterfaceC10641b) c9663o.m18866k(AbstractC3740e1.f20008f)).mo118N(this.f35763Q)), this.f35770s, this.f35760H, AbstractC8366a1.m17486a(0.0f, c9663o, 0, 7), this.f35761L, null, this.f35762M);
            InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, true);
            int i11 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM771a, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i11))) {
                AbstractC0073a.m173y(i11, c9663o, i11, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            this.f35764X.invoke(c9663o, 0);
            c9663o.m18871p(true);
        }
        return Unit.f28134a;
    }
}
