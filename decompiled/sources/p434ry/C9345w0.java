package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9345w0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a f38361a;

    /* JADX INFO: renamed from: b */
    public final C9307j1 f38362b;

    public C9345w0(InterfaceC7696a serializer) {
        AbstractC6405j.m14278f(serializer, "serializer");
        this.f38361a = serializer;
        this.f38362b = new C9307j1(serializer.getDescriptor());
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        if (interfaceC8733c.mo17916q()) {
            return interfaceC8733c.mo17917r(this.f38361a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C9345w0.class == obj.getClass() && AbstractC6405j.m14274b(this.f38361a, ((C9345w0) obj).f38361a);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return this.f38362b;
    }

    public final int hashCode() {
        return this.f38361a.hashCode();
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        if (obj != null) {
            interfaceC8734d.mo17926f(this.f38361a, obj);
        } else {
            interfaceC8734d.mo17925e();
        }
    }
}
