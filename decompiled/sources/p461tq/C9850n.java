package p461tq;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: tq.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9850n {

    /* JADX INFO: renamed from: a */
    public final String f40393a;

    /* JADX INFO: renamed from: b */
    public final long f40394b;

    /* JADX INFO: renamed from: c */
    public final byte[] f40395c;

    /* JADX INFO: renamed from: d */
    public final byte[] f40396d;

    public C9850n(String str, long j11, byte[] bArr, byte[] bArr2) {
        this.f40393a = str;
        this.f40394b = j11;
        this.f40395c = bArr;
        this.f40396d = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9850n)) {
            return false;
        }
        C9850n c9850n = (C9850n) obj;
        return AbstractC6405j.m14274b(this.f40393a, c9850n.f40393a) && this.f40394b == c9850n.f40394b && Arrays.equals(this.f40395c, c9850n.f40395c) && Arrays.equals(this.f40396d, c9850n.f40396d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f40396d) + AbstractC0073a.m152d(AbstractC0073a.m153e(this.f40393a.hashCode() * 31, this.f40394b, 31), 31, this.f40395c);
    }

    public final String toString() {
        String string = Arrays.toString(this.f40395c);
        String string2 = Arrays.toString(this.f40396d);
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("TlogCheckpoint(origin=", this.f40393a, ", treeSize=", this.f40394b);
        AbstractC0073a.m146B(sbM19445k, ", rootHash=", string, ", noteText=", string2);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
