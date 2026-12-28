package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9342v0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9342v0 f38353a = new C9342v0();

    /* JADX INFO: renamed from: b */
    public static final C9339u0 f38354b = C9339u0.f38348a;

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        throw new C7703h("'kotlin.Nothing' does not have instances");
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38354b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Void value = (Void) obj;
        AbstractC6405j.m14278f(value, "value");
        throw new C7703h("'kotlin.Nothing' cannot be serialized");
    }
}
