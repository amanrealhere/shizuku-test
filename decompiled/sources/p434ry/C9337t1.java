package p434ry;

import lu.C6868q;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9337t1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9337t1 f38344a = new C9337t1();

    /* JADX INFO: renamed from: b */
    public static final C9294f0 f38345b = AbstractC9354z0.m18514a("kotlin.UByte", C9305j.f38295a);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return new C6868q(interfaceC8733c.mo17918v(f38345b).mo17919w());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38345b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17933n(f38345b).mo17931k(((C6868q) obj).f29841a);
    }
}
