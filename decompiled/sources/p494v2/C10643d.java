package p494v2;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p518w2.InterfaceC10921a;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: v2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10643d implements InterfaceC10641b {

    /* JADX INFO: renamed from: a */
    public final float f42517a;

    /* JADX INFO: renamed from: b */
    public final float f42518b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10921a f42519c;

    public C10643d(float f11, float f12, InterfaceC10921a interfaceC10921a) {
        this.f42517a = f11;
        this.f42518b = f12;
        this.f42519c = interfaceC10921a;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f42518b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f42517a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10643d)) {
            return false;
        }
        C10643d c10643d = (C10643d) obj;
        return Float.compare(this.f42517a, c10643d.f42517a) == 0 && Float.compare(this.f42518b, c10643d.f42518b) == 0 && AbstractC6405j.m14274b(this.f42519c, c10643d.f42519c);
    }

    public final int hashCode() {
        return this.f42519c.hashCode() + AbstractC0073a.m149a(this.f42518b, Float.hashCode(this.f42517a) * 31, 31);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return AbstractC12432ha.m21946d(4294967296L, this.f42519c.mo19977a(f11));
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        if (C10652m.m19983a(C10651l.m19980b(j11), 4294967296L)) {
            return this.f42519c.mo19978b(C10651l.m19981c(j11));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f42517a + ", fontScale=" + this.f42518b + ", converter=" + this.f42519c + ')';
    }
}
