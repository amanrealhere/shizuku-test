package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC10999cb;
import p565xw.EnumC12139f;
import p565xw.EnumC12140g;
import p565xw.InterfaceC12141h;

/* JADX INFO: renamed from: ew.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4324k implements InterfaceC12141h {
    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: a */
    public final EnumC12139f mo11782a() {
        return EnumC12139f.BOTH;
    }

    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: b */
    public final EnumC12140g mo11783b(InterfaceC9184b superDescriptor, InterfaceC9184b subDescriptor, InterfaceC9196f interfaceC9196f) {
        AbstractC6405j.m14278f(superDescriptor, "superDescriptor");
        AbstractC6405j.m14278f(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof InterfaceC9212m0) || !(superDescriptor instanceof InterfaceC9212m0)) {
            return EnumC12140g.UNKNOWN;
        }
        InterfaceC9212m0 interfaceC9212m0 = (InterfaceC9212m0) subDescriptor;
        InterfaceC9212m0 interfaceC9212m1 = (InterfaceC9212m0) superDescriptor;
        if (!AbstractC6405j.m14274b(interfaceC9212m0.getName(), interfaceC9212m1.getName())) {
            return EnumC12140g.UNKNOWN;
        }
        if (AbstractC10999cb.m20350a(interfaceC9212m0) && AbstractC10999cb.m20350a(interfaceC9212m1)) {
            return EnumC12140g.OVERRIDABLE;
        }
        return (AbstractC10999cb.m20350a(interfaceC9212m0) || AbstractC10999cb.m20350a(interfaceC9212m1)) ? EnumC12140g.INCOMPATIBLE : EnumC12140g.UNKNOWN;
    }
}
