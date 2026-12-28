package p434ry;

import lu.C6872u;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.z1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9355z1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9355z1 f38379a = new C9355z1();

    /* JADX INFO: renamed from: b */
    public static final C9294f0 f38380b = AbstractC9354z0.m18514a("kotlin.ULong", C9321o0.f38315a);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return new C6872u(interfaceC8733c.mo17918v(f38380b).mo17915p());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38380b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17933n(f38380b).mo17921A(((C6872u) obj).f29845a);
    }
}
