package q20;

import java.math.BigInteger;

/* JADX INFO: renamed from: q20.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8499e implements InterfaceC8495a {

    /* JADX INFO: renamed from: a */
    public final BigInteger f36016a;

    public C8499e(BigInteger bigInteger) {
        this.f36016a = bigInteger;
    }

    @Override // q20.InterfaceC8495a
    /* JADX INFO: renamed from: a */
    public final int mo17608a() {
        return 1;
    }

    @Override // q20.InterfaceC8495a
    /* JADX INFO: renamed from: b */
    public final BigInteger mo17609b() {
        return this.f36016a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8499e) {
            return this.f36016a.equals(((C8499e) obj).f36016a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36016a.hashCode();
    }
}
