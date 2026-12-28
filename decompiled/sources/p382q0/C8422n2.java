package p382q0;

import androidx.compose.p017ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p017ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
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
import p081d2.C3791r0;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p208i2.AbstractC5613j;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p494v2.InterfaceC10641b;
import p517w1.AbstractC10913r;
import p517w1.C10902g;

/* JADX INFO: renamed from: q0.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8422n2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0972b f35719H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4519l f35720b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC7052h0 f35721c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35722d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f35723e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3663p f35724f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f35725s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8422n2(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, long j11, float f11, C3663p c3663p, float f12, C0972b c0972b) {
        super(2);
        this.f35720b = interfaceC4519l;
        this.f35721c = interfaceC7052h0;
        this.f35722d = j11;
        this.f35723e = f11;
        this.f35724f = c3663p;
        this.f35725s = f12;
        this.f35719H = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9663o c9663o = (C9663o) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        Unit unit = Unit.f28134a;
        if (iIntValue == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
            return unit;
        }
        InterfaceC4519l interfaceC4519lM17521b = AbstractC8434q2.m17521b(this.f35720b, this.f35721c, AbstractC8434q2.m17522c(this.f35722d, this.f35723e, c9663o), this.f35724f, ((InterfaceC10641b) c9663o.m18866k(AbstractC3740e1.f20008f)).mo118N(this.f35725s));
        C8455w c8455w = C8455w.f35875e;
        AtomicInteger atomicInteger = AbstractC5613j.f25618a;
        InterfaceC4519l interfaceC4519lMo11932d = interfaceC4519lM17521b.mo11932d(new AppendedSemanticsElement(c8455w, false));
        C3791r0 c3791r0 = new C3791r0(2, null, 2);
        C10902g c10902g = AbstractC10913r.f43498a;
        InterfaceC4519l interfaceC4519lMo11932d2 = interfaceC4519lMo11932d.mo11932d(new SuspendPointerInputElement(unit, null, c3791r0, 6));
        InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, true);
        int i11 = c9663o.f39893P;
        InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
        InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lMo11932d2, c9663o);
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
        this.f35719H.invoke(c9663o, 0);
        c9663o.m18871p(true);
        return unit;
    }
}
