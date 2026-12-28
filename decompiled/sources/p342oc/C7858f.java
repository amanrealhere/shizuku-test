package p342oc;

import p373pc.C8218c;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: oc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7858f extends AbstractC7864l {

    /* JADX INFO: renamed from: b */
    public static final C7858f f32728b = new C7858f(0);

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return Integer.toString(this.f32734a);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "char";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34692L;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("char{0x");
        int i11 = this.f32734a;
        sb2.append(AbstractC11828o6.m21129b(i11));
        sb2.append(" / ");
        sb2.append(i11);
        sb2.append('}');
        return sb2.toString();
    }
}
