package p032bc;

import java.io.Serializable;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10209o;
import p474u9.AbstractC10219p;

/* JADX INFO: renamed from: bc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1104i extends AbstractC10209o implements Serializable {

    /* JADX INFO: renamed from: a */
    public final int f4930a;

    static {
        int i11 = AbstractC1100e.f4916a;
    }

    public C1104i(int i11) {
        this.f4930a = i11;
    }

    @Override // p474u9.AbstractC10209o
    /* JADX INFO: renamed from: a */
    public final AbstractC10219p mo2764a() {
        return new C1103h(this.f4930a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1104i) && this.f4930a == ((C1104i) obj).f4930a;
    }

    public final int hashCode() {
        return this.f4930a ^ C1104i.class.hashCode();
    }

    public final String toString() {
        return AbstractC6317a.m14169m(new StringBuilder("Hashing.murmur3_128("), this.f4930a, ")");
    }
}
