package p342oc;

import p373pc.C8218c;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: oc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7861i extends AbstractC7864l {

    /* JADX INFO: renamed from: b */
    public static final C7861i f32730b = new C7861i(Float.floatToIntBits(0.0f));

    static {
        Float.floatToIntBits(1.0f);
        Float.floatToIntBits(2.0f);
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return Float.toString(Float.intBitsToFloat(this.f32734a));
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "float";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34694Q;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("float{0x");
        int i11 = this.f32734a;
        sb2.append(AbstractC11828o6.m21130c(i11));
        sb2.append(" / ");
        sb2.append(Float.intBitsToFloat(i11));
        sb2.append('}');
        return sb2.toString();
    }
}
