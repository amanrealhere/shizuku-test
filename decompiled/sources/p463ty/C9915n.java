package p463ty;

import kotlin.jvm.internal.AbstractC6405j;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.AbstractC9575m;

/* JADX INFO: renamed from: ty.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9915n extends AbstractC9901a {

    /* JADX INFO: renamed from: f */
    public final AbstractC9575m f40588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9915n(AbstractC9564c json, AbstractC9575m value, String str) {
        super(json, str);
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(value, "value");
        this.f40588f = value;
        this.f40569a.add("primitive");
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public final int mo17878B(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return 0;
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: E */
    public final AbstractC9575m mo19138E(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        if (tag == "primitive") {
            return this.f40588f;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: S */
    public final AbstractC9575m mo19152S() {
        return this.f40588f;
    }
}
