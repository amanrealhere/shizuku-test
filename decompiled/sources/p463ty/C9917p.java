package p463ty;

import kotlin.jvm.internal.AbstractC6405j;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.C9567e;

/* JADX INFO: renamed from: ty.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9917p extends AbstractC9901a {

    /* JADX INFO: renamed from: f */
    public final C9567e f40593f;

    /* JADX INFO: renamed from: g */
    public final int f40594g;

    /* JADX INFO: renamed from: h */
    public int f40595h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9917p(AbstractC9564c json, C9567e c9567e) {
        super(json, null);
        AbstractC6405j.m14278f(json, "json");
        this.f40593f = c9567e;
        this.f40594g = c9567e.f39269a.size();
        this.f40595h = -1;
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public final int mo17878B(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        int i11 = this.f40595h;
        if (i11 >= this.f40594g - 1) {
            return -1;
        }
        int i12 = i11 + 1;
        this.f40595h = i12;
        return i12;
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: E */
    public final AbstractC9575m mo19138E(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        return (AbstractC9575m) this.f40593f.f39269a.get(Integer.parseInt(tag));
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: Q */
    public final String mo19150Q(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return String.valueOf(i11);
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: S */
    public final AbstractC9575m mo19152S() {
        return this.f40593f;
    }
}
