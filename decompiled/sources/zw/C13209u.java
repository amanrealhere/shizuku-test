package zw;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.EnumC6981c1;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p489uw.C10469b;
import p545x9.AbstractC11732g6;

/* JADX INFO: renamed from: zw.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C13209u extends AbstractC13195g {
    public C13209u(C10469b c10469b, int i11) {
        super(new C13207s(new C13194f(c10469b, i11)));
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC7022x abstractC7022xM16251c;
        AbstractC6405j.m14278f(module, "module");
        C6993i0.f30074b.getClass();
        C6993i0 c6993i0 = C6993i0.f30075c;
        AbstractC8039i abstractC8039iMo16225e = module.mo16225e();
        abstractC8039iMo16225e.getClass();
        InterfaceC9196f interfaceC9196fM17089j = abstractC8039iMo16225e.m17089j(AbstractC8046p.f34045Q.m19770i());
        if (interfaceC9196fM17089j == null) {
            AbstractC8039i.m17075a(21);
            throw null;
        }
        Object obj = this.f48430a;
        AbstractC13208t abstractC13208t = (AbstractC13208t) obj;
        if (abstractC13208t instanceof C13206r) {
            abstractC7022xM16251c = ((C13206r) obj).f48438a;
        } else {
            if (!(abstractC13208t instanceof C13207s)) {
                throw new C0436e0(7);
            }
            C13194f c13194f = ((C13207s) obj).f48439a;
            C10469b c10469b = c13194f.f48428a;
            int i11 = c13194f.f48429b;
            InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(module, c10469b);
            if (interfaceC9196fM18477d == null) {
                abstractC7022xM16251c = C7694l.m16251c(EnumC7693k.UNRESOLVED_KCLASS_CONSTANT_VALUE, c10469b.toString(), String.valueOf(i11));
            } else {
                AbstractC6977b0 abstractC6977b0Mo14055n = interfaceC9196fM18477d.mo14055n();
                AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
                AbstractC7022x abstractC7022xM21032j = AbstractC11732g6.m21032j(abstractC6977b0Mo14055n);
                for (int i12 = 0; i12 < i11; i12++) {
                    abstractC7022xM21032j = module.mo16225e().m17087h(abstractC7022xM21032j, EnumC6981c1.INVARIANT);
                }
                abstractC7022xM16251c = abstractC7022xM21032j;
            }
        }
        return AbstractC6979c.m15158t(c6993i0, interfaceC9196fM17089j, AbstractC7333p.m15779i(new C6989g0(abstractC7022xM16251c)));
    }
}
