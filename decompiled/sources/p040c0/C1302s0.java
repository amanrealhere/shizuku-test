package p040c0;

import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;

/* JADX INFO: renamed from: c0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1302s0 implements InterfaceC1266a0 {

    /* JADX INFO: renamed from: a */
    public final int f5391a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1313y f5392b;

    public C1302s0(int i11, InterfaceC1313y interfaceC1313y, int i12) {
        this(i11, (i12 & 4) != 0 ? AbstractC1315z.f5424a : interfaceC1313y);
    }

    @Override // p040c0.InterfaceC1289m
    /* JADX INFO: renamed from: a */
    public final InterfaceC1312x0 mo2993a(C1304t0 c1304t0) {
        return new C0099k(this.f5391a, this.f5392b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1302s0)) {
            return false;
        }
        C1302s0 c1302s0 = (C1302s0) obj;
        return c1302s0.f5391a == this.f5391a && AbstractC6405j.m14274b(c1302s0.f5392b, this.f5392b);
    }

    public final int hashCode() {
        return (this.f5392b.hashCode() + (this.f5391a * 31)) * 31;
    }

    public C1302s0(int i11, InterfaceC1313y interfaceC1313y) {
        this.f5391a = i11;
        this.f5392b = interfaceC1313y;
    }
}
