package p040c0;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import tm.C9809a;

/* JADX INFO: renamed from: c0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1286k0 implements InterfaceC1266a0 {

    /* JADX INFO: renamed from: a */
    public final float f5313a;

    /* JADX INFO: renamed from: b */
    public final Object f5314b;

    public C1286k0(Object obj, float f11) {
        this.f5313a = f11;
        this.f5314b = obj;
    }

    @Override // p040c0.InterfaceC1289m
    /* JADX INFO: renamed from: a */
    public final InterfaceC1312x0 mo2993a(C1304t0 c1304t0) {
        Object obj = this.f5314b;
        return new C9809a(this.f5313a, obj == null ? null : (AbstractC1301s) c1304t0.f5393a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1286k0)) {
            return false;
        }
        C1286k0 c1286k0 = (C1286k0) obj;
        return c1286k0.f5313a == this.f5313a && AbstractC6405j.m14274b(c1286k0.f5314b, this.f5314b);
    }

    public final int hashCode() {
        Object obj = this.f5314b;
        return Float.hashCode(this.f5313a) + AbstractC0073a.m149a(1.0f, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
