package p206i0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p004a3.AbstractC0073a;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4977q;
import p163g0.C4949d;
import p163g0.C4981s;
import p163g0.C4983t;
import p382q0.AbstractC8399i;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p522w9.AbstractC11066g2;

/* JADX INFO: renamed from: i0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5565k0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25472b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0972b f25473c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5565k0(C0972b c0972b) {
        super(2);
        this.f25472b = 2;
        this.f25473c = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f25472b;
        Unit unit = Unit.f28134a;
        C0972b c0972b = this.f25473c;
        switch (i11) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC11066g2.m20387a(c0972b, (C9663o) obj, C9629d.m18758P(7));
                break;
            case 1:
                ((Number) obj2).intValue();
                float f11 = AbstractC8399i.f35610a;
                float f12 = AbstractC8399i.f35610a;
                AbstractC8399i.m17502b(c0972b, (C9663o) obj, C9629d.m18758P(439));
                break;
            default:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    C4949d c4949d = AbstractC4961i.f23486a;
                    C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
                    int i12 = c9663o.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(C4516i.f22167a, c9663o);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i = C1438j.f5799b;
                    c9663o.m18846T();
                    if (c9663o.f39892O) {
                        c9663o.m18867l(c1435i);
                    } else {
                        c9663o.m18858c0();
                    }
                    C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
                    C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
                    C1432h c1432h = C1438j.f5804g;
                    if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                        AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
                    c0972b.invoke(C4983t.f23550a, c9663o, 6);
                    c9663o.m18871p(true);
                }
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5565k0(C0972b c0972b, int i11, int i12) {
        super(2);
        this.f25472b = i12;
        switch (i12) {
            case 1:
                float f11 = AbstractC8399i.f35610a;
                float f12 = AbstractC8399i.f35610a;
                this.f25473c = c0972b;
                super(2);
                break;
            default:
                this.f25473c = c0972b;
                break;
        }
    }
}
