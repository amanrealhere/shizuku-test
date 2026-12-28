package p463ty;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.AbstractC9576n;
import sy.C9586x;

/* JADX INFO: renamed from: ty.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C9918q extends C9916o {

    /* JADX INFO: renamed from: j */
    public final C9586x f40596j;

    /* JADX INFO: renamed from: k */
    public final List f40597k;

    /* JADX INFO: renamed from: l */
    public final int f40598l;

    /* JADX INFO: renamed from: m */
    public int f40599m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9918q(AbstractC9564c json, C9586x c9586x) {
        super(json, c9586x, (String) null, 12);
        AbstractC6405j.m14278f(json, "json");
        this.f40596j = c9586x;
        List listM15762v0 = AbstractC7332o.m15762v0(c9586x.f39309a.keySet());
        this.f40597k = listM15762v0;
        this.f40598l = listM15762v0.size() * 2;
        this.f40599m = -1;
    }

    @Override // p463ty.C9916o, p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public final int mo17878B(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        int i11 = this.f40599m;
        if (i11 >= this.f40598l - 1) {
            return -1;
        }
        int i12 = i11 + 1;
        this.f40599m = i12;
        return i12;
    }

    @Override // p463ty.C9916o, p463ty.AbstractC9901a
    /* JADX INFO: renamed from: E */
    public final AbstractC9575m mo19138E(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        return this.f40599m % 2 == 0 ? AbstractC9576n.m18716b(tag) : (AbstractC9575m) AbstractC7313b0.m15637d(tag, this.f40596j);
    }

    @Override // p463ty.C9916o, p463ty.AbstractC9901a
    /* JADX INFO: renamed from: Q */
    public final String mo19150Q(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return (String) this.f40597k.get(i11 / 2);
    }

    @Override // p463ty.C9916o, p463ty.AbstractC9901a
    /* JADX INFO: renamed from: S */
    public final AbstractC9575m mo19152S() {
        return this.f40596j;
    }

    @Override // p463ty.C9916o
    /* JADX INFO: renamed from: X */
    public final C9586x mo19152S() {
        return this.f40596j;
    }

    @Override // p463ty.C9916o, p463ty.AbstractC9901a, p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: c */
    public final void mo17881c(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
    }
}
