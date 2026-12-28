package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9278b0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9278b0 f38243a = new C9278b0();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38244b = new C9298g1("kotlin.Float", C8352e.f35388f);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Float.valueOf(interfaceC8733c.mo17907A());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38244b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17934o(((Number) obj).floatValue());
    }
}
