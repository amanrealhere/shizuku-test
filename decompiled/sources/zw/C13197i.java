package zw;

import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p432rv.AbstractC9231w;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p489uw.C10469b;
import p489uw.C10473f;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: zw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C13197i extends AbstractC13195g {

    /* JADX INFO: renamed from: b */
    public final C10469b f48431b;

    /* JADX INFO: renamed from: c */
    public final C10473f f48432c;

    public C13197i(C10469b c10469b, C10473f c10473f) {
        super(new Pair(c10469b, c10473f));
        this.f48431b = c10469b;
        this.f48432c = c10473f;
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC6977b0 abstractC6977b0Mo14055n;
        AbstractC6405j.m14278f(module, "module");
        C10469b c10469b = this.f48431b;
        InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(module, c10469b);
        if (interfaceC9196fM18477d != null) {
            int i11 = AbstractC12138e.f46073a;
            if (!AbstractC12138e.m21578m(interfaceC9196fM18477d, EnumC9199g.ENUM_CLASS)) {
                interfaceC9196fM18477d = null;
            }
            if (interfaceC9196fM18477d != null && (abstractC6977b0Mo14055n = interfaceC9196fM18477d.mo14055n()) != null) {
                return abstractC6977b0Mo14055n;
            }
        }
        EnumC7693k enumC7693k = EnumC7693k.ERROR_ENUM_TYPE;
        String string = c10469b.toString();
        String str = this.f48432c.f41892a;
        AbstractC6405j.m14277e(str, "toString(...)");
        return C7694l.m16251c(enumC7693k, string, str);
    }

    @Override // zw.AbstractC13195g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f48431b.m19758f());
        sb2.append('.');
        sb2.append(this.f48432c);
        return sb2.toString();
    }
}
