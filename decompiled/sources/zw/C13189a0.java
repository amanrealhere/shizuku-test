package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8046p;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;

/* JADX INFO: renamed from: zw.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13189a0 extends AbstractC13205q {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48425b = 0;

    public C13189a0(byte b9) {
        super(Byte.valueOf(b9));
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC6977b0 abstractC6977b0Mo14055n;
        AbstractC6977b0 abstractC6977b0Mo14055n2;
        AbstractC6977b0 abstractC6977b0Mo14055n3;
        AbstractC6977b0 abstractC6977b0Mo14055n4;
        switch (this.f48425b) {
            case 0:
                AbstractC6405j.m14278f(module, "module");
                InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(module, AbstractC8046p.f34047S);
                return (interfaceC9196fM18477d == null || (abstractC6977b0Mo14055n = interfaceC9196fM18477d.mo14055n()) == null) ? C7694l.m16251c(EnumC7693k.NOT_FOUND_UNSIGNED_TYPE, "UByte") : abstractC6977b0Mo14055n;
            case 1:
                AbstractC6405j.m14278f(module, "module");
                InterfaceC9196f interfaceC9196fM18477d2 = AbstractC9231w.m18477d(module, AbstractC8046p.f34049U);
                return (interfaceC9196fM18477d2 == null || (abstractC6977b0Mo14055n2 = interfaceC9196fM18477d2.mo14055n()) == null) ? C7694l.m16251c(EnumC7693k.NOT_FOUND_UNSIGNED_TYPE, "UInt") : abstractC6977b0Mo14055n2;
            case 2:
                AbstractC6405j.m14278f(module, "module");
                InterfaceC9196f interfaceC9196fM18477d3 = AbstractC9231w.m18477d(module, AbstractC8046p.f34050V);
                return (interfaceC9196fM18477d3 == null || (abstractC6977b0Mo14055n3 = interfaceC9196fM18477d3.mo14055n()) == null) ? C7694l.m16251c(EnumC7693k.NOT_FOUND_UNSIGNED_TYPE, "ULong") : abstractC6977b0Mo14055n3;
            default:
                AbstractC6405j.m14278f(module, "module");
                InterfaceC9196f interfaceC9196fM18477d4 = AbstractC9231w.m18477d(module, AbstractC8046p.f34048T);
                return (interfaceC9196fM18477d4 == null || (abstractC6977b0Mo14055n4 = interfaceC9196fM18477d4.mo14055n()) == null) ? C7694l.m16251c(EnumC7693k.NOT_FOUND_UNSIGNED_TYPE, "UShort") : abstractC6977b0Mo14055n4;
        }
    }

    @Override // zw.AbstractC13195g
    public final String toString() {
        switch (this.f48425b) {
            case 0:
                return ((Number) this.f48430a).intValue() + ".toUByte()";
            case 1:
                return ((Number) this.f48430a).intValue() + ".toUInt()";
            case 2:
                return ((Number) this.f48430a).longValue() + ".toULong()";
            default:
                return ((Number) this.f48430a).intValue() + ".toUShort()";
        }
    }

    public C13189a0(short s5) {
        super(Short.valueOf(s5));
    }

    public C13189a0(int i11) {
        super(Integer.valueOf(i11));
    }

    public C13189a0(long j11) {
        super(Long.valueOf(j11));
    }
}
