package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;

/* JADX INFO: renamed from: q0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8369b extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f35451c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8369b(Function2 function2, int i11) {
        super(2);
        this.f35450b = i11;
        this.f35451c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35450b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    InterfaceC4519l interfaceC4519lMo11932d = AbstractC0289b.m746d(C4516i.f22167a, AbstractC8399i.f35615f).mo11932d(new HorizontalAlignElement(C4508a.f22148X));
                    InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, false);
                    int i11 = c9663o.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lMo11932d, c9663o);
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
                    this.f35451c.invoke(c9663o, 0);
                    c9663o.m18871p(true);
                }
                return Unit.f28134a;
            case 1:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                    }
                    InterfaceC4519l interfaceC4519lMo11932d2 = AbstractC0289b.m746d(new LayoutWeightElement(1.0f, false), AbstractC8399i.f35616g).mo11932d(new HorizontalAlignElement(C4508a.f22148X));
                    InterfaceC0035i0 interfaceC0035i0M12398d2 = AbstractC4969m.m12398d(C4508a.f22151a, false);
                    int i12 = c9663o2.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o2.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lMo11932d2, c9663o2);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i2 = C1438j.f5799b;
                    c9663o2.m18846T();
                    if (c9663o2.f39892O) {
                        c9663o2.m18867l(c1435i2);
                    } else {
                        c9663o2.m18858c0();
                    }
                    C9629d.m18755M(interfaceC0035i0M12398d2, C1438j.f5803f, c9663o2);
                    C9629d.m18755M(interfaceC9631d1M18868m2, C1438j.f5802e, c9663o2);
                    C1432h c1432h2 = C1438j.f5804g;
                    if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i12))) {
                        AbstractC0073a.m173y(i12, c9663o2, i12, c1432h2);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c2, C1438j.f5801d, c9663o2);
                    this.f35451c.invoke(c9663o2, 0);
                    c9663o2.m18871p(true);
                }
                return Unit.f28134a;
            default:
                C9663o c9663o3 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    this.f35451c.invoke(c9663o3, 0);
                }
                return Unit.f28134a;
        }
    }
}
