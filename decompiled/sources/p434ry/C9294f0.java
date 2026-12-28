package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9294f0 extends C9283c1 {

    /* JADX INFO: renamed from: l */
    public final boolean f38279l;

    public C9294f0(String str, C9297g0 c9297g0) {
        super(str, c9297g0, 1);
        this.f38279l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p434ry.C9283c1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9294f0) {
            InterfaceC8354g interfaceC8354g = (InterfaceC8354g) obj;
            if (this.f38249a.equals(interfaceC8354g.mo17473g())) {
                C9294f0 c9294f0 = (C9294f0) obj;
                if (c9294f0.f38279l && Arrays.equals((InterfaceC8354g[]) this.f38258j.getValue(), (InterfaceC8354g[]) c9294f0.f38258j.getValue())) {
                    int iMo17476j = interfaceC8354g.mo17476j();
                    int i11 = this.f38251c;
                    if (i11 == iMo17476j) {
                        for (int i12 = 0; i12 < i11; i12++) {
                            if (AbstractC6405j.m14274b(mo17479m(i12).mo17473g(), interfaceC8354g.mo17479m(i12).mo17473g()) && AbstractC6405j.m14274b(mo17479m(i12).mo17472f(), interfaceC8354g.mo17479m(i12).mo17472f())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p434ry.C9283c1
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // p434ry.C9283c1, py.InterfaceC8354g
    public final boolean isInline() {
        return this.f38279l;
    }
}
