package p434ry;

import lu.C6875x;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.c2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9284c2 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9284c2 f38260a = new C9284c2();

    /* JADX INFO: renamed from: b */
    public static final C9294f0 f38261b = AbstractC9354z0.m18514a("kotlin.UShort", C9322o1.f38317a);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return new C6875x(interfaceC8733c.mo17918v(f38261b).mo17920z());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38261b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17933n(f38261b).mo17928h(((C6875x) obj).f29848a);
    }
}
