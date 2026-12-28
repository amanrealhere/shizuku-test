package p342oc;

import p373pc.C8218c;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: oc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7859g extends AbstractC7865m {

    /* JADX INFO: renamed from: b */
    public static final C7859g f32729b = new C7859g(Double.doubleToLongBits(0.0d));

    static {
        Double.doubleToLongBits(1.0d);
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return Double.toString(Double.longBitsToDouble(this.f32735a));
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "double";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34693M;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("double{0x");
        long j11 = this.f32735a;
        sb2.append(AbstractC11828o6.m21131d(j11));
        sb2.append(" / ");
        sb2.append(Double.longBitsToDouble(j11));
        sb2.append('}');
        return sb2.toString();
    }
}
