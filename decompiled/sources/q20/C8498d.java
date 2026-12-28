package q20;

import java.math.BigInteger;

/* JADX INFO: renamed from: q20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8498d implements InterfaceC8495a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8495a f36014a;

    /* JADX INFO: renamed from: b */
    public final C8497c f36015b;

    public C8498d(InterfaceC8495a interfaceC8495a, C8497c c8497c) {
        this.f36014a = interfaceC8495a;
        this.f36015b = c8497c;
    }

    @Override // q20.InterfaceC8495a
    /* JADX INFO: renamed from: a */
    public final int mo17608a() {
        int iMo17608a = this.f36014a.mo17608a();
        int[] iArr = this.f36015b.f36013a;
        return iArr[iArr.length - 1] * iMo17608a;
    }

    @Override // q20.InterfaceC8495a
    /* JADX INFO: renamed from: b */
    public final BigInteger mo17609b() {
        return this.f36014a.mo17609b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8498d)) {
            return false;
        }
        C8498d c8498d = (C8498d) obj;
        return this.f36014a.equals(c8498d.f36014a) && this.f36015b.equals(c8498d.f36015b);
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f36015b.hashCode(), 16) ^ this.f36014a.hashCode();
    }
}
