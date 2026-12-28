package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.EnumC8042l;
import p432rv.InterfaceC9182a0;

/* JADX INFO: renamed from: zw.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C13210v extends AbstractC13205q {
    public C13210v(long j11) {
        super(Long.valueOf(j11));
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC6405j.m14278f(module, "module");
        AbstractC8039i abstractC8039iMo16225e = module.mo16225e();
        abstractC8039iMo16225e.getClass();
        return abstractC8039iMo16225e.m17097s(EnumC8042l.LONG);
    }

    @Override // zw.AbstractC13195g
    public final String toString() {
        return ((Number) this.f48430a).longValue() + ".toLong()";
    }
}
