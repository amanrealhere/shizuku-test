package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9297g0 implements InterfaceC9282c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7696a f38283a;

    public C9297g0(InterfaceC7696a interfaceC7696a) {
        this.f38283a = interfaceC7696a;
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        return new InterfaceC7696a[]{this.f38283a};
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        throw new IllegalStateException("unsupported");
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        throw new IllegalStateException("unsupported");
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
