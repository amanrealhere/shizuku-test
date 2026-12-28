package p250jw;

import androidx.fragment.app.C0436e0;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p271kx.C6455o;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.EnumC6981c1;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: jw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6204f {
    /* JADX INFO: renamed from: a */
    public static AbstractC7007p0 m14010a(InterfaceC9224s0 interfaceC9224s0, C6199a typeAttr, C6455o typeParameterUpperBoundEraser, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(typeAttr, "typeAttr");
        AbstractC6405j.m14278f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!typeAttr.f27544c) {
            typeAttr = typeAttr.m14009b(EnumC6200b.INFLEXIBLE);
        }
        int i11 = AbstractC6203e.f27554a[typeAttr.f27543b.ordinal()];
        if (i11 == 1) {
            return new C6989g0(abstractC7022x, EnumC6981c1.INVARIANT);
        }
        if (i11 != 2 && i11 != 3) {
            throw new C0436e0(7);
        }
        if (!interfaceC9224s0.mo18457G().m15169a()) {
            return new C6989g0(AbstractC1226e.m2944e(interfaceC9224s0).m17093n(), EnumC6981c1.INVARIANT);
        }
        List parameters = abstractC7022x.mo15168i0().getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new C6989g0(abstractC7022x, EnumC6981c1.OUT_VARIANCE) : AbstractC7027z0.m15236k(interfaceC9224s0, typeAttr);
    }
}
