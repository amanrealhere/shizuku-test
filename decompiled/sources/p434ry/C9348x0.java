package p434ry;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p233j4.C6078q0;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p522w9.AbstractC11248pe;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ry.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9348x0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public final Object f38367a = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6078q0(13, this));

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(descriptor);
        int iMo17878B = interfaceC8731aMo17909b.mo17878B(getDescriptor());
        if (iMo17878B != -1) {
            throw new C7703h(AbstractC8471a.m17545f(iMo17878B, "Unexpected index "));
        }
        interfaceC8731aMo17909b.mo17881c(descriptor);
        return Unit.f28134a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return (InterfaceC8354g) this.f38367a.getValue();
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object value) {
        AbstractC6405j.m14278f(value, "value");
        interfaceC8734d.mo17924b(getDescriptor()).mo17895c(getDescriptor());
    }
}
