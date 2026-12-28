package p129ew;

import gw.C5195f;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p083d4.C3903p0;
import p250jw.C6205g;
import p250jw.C6207i;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p488uv.C10444k0;
import p488uv.C10462u;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p534wx.C11559g;
import p534wx.C11569q;
import p534wx.InterfaceC11562j;
import p565xw.C12147n;
import p565xw.C12148o;
import p565xw.EnumC12139f;
import p565xw.EnumC12140g;
import p565xw.EnumC12146m;
import p565xw.InterfaceC12141h;

/* JADX INFO: renamed from: ew.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4322i implements InterfaceC12141h {
    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: a */
    public final EnumC12139f mo11782a() {
        return EnumC12139f.SUCCESS_ONLY;
    }

    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: b */
    public final EnumC12140g mo11783b(InterfaceC9184b superDescriptor, InterfaceC9184b subDescriptor, InterfaceC9196f interfaceC9196f) {
        AbstractC6405j.m14278f(superDescriptor, "superDescriptor");
        AbstractC6405j.m14278f(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof C5195f) {
            C5195f c5195f = (C5195f) subDescriptor;
            if (c5195f.getTypeParameters().isEmpty()) {
                C12147n c12147nM21603i = C12148o.m21603i(superDescriptor, subDescriptor);
                if ((c12147nM21603i != null ? c12147nM21603i.m21596b() : null) != null) {
                    return EnumC12140g.UNKNOWN;
                }
                List listMo16231Q = c5195f.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                C11569q c11569qM20817j = AbstractC11564l.m20817j(AbstractC7332o.m15765x(listMo16231Q), C4313d.f21588e);
                AbstractC7022x abstractC7022x = c5195f.f41827H;
                AbstractC6405j.m14275c(abstractC7022x);
                C11559g c11559gM20813f = AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{c11569qM20817j, new C3903p0(5, abstractC7022x)}));
                C10462u c10462u = c5195f.f41829M;
                C11557e c11557e = new C11557e(AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{c11559gM20813f, AbstractC7332o.m15765x(AbstractC7333p.m15781k(c10462u != null ? c10462u.getType() : null))})));
                while (c11557e.hasNext()) {
                    AbstractC7022x abstractC7022x2 = (AbstractC7022x) c11557e.next();
                    if (!abstractC7022x2.mo15166R().isEmpty() && !(abstractC7022x2.mo15131s0() instanceof C6207i)) {
                        return EnumC12140g.UNKNOWN;
                    }
                }
                InterfaceC9184b interfaceC9184bBuild = (InterfaceC9184b) superDescriptor.mo14054d(new C7021w0(new C6205g()));
                if (interfaceC9184bBuild == null) {
                    return EnumC12140g.UNKNOWN;
                }
                if (interfaceC9184bBuild instanceof C10444k0) {
                    C10444k0 c10444k0 = (C10444k0) interfaceC9184bBuild;
                    if (!c10444k0.getTypeParameters().isEmpty()) {
                        interfaceC9184bBuild = c10444k0.mo16220v0().mo11637t().build();
                        AbstractC6405j.m14275c(interfaceC9184bBuild);
                    }
                }
                EnumC12146m enumC12146mM21596b = C12148o.f46085c.m21615n(interfaceC9184bBuild, subDescriptor, false).m21596b();
                AbstractC6405j.m14277e(enumC12146mM21596b, "getResult(...)");
                return AbstractC4321h.f21608a[enumC12146mM21596b.ordinal()] == 1 ? EnumC12140g.OVERRIDABLE : EnumC12140g.UNKNOWN;
            }
        }
        return EnumC12140g.UNKNOWN;
    }
}
