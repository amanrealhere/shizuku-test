package c10;

import b50.AbstractC1064d;
import java.util.Arrays;

/* JADX INFO: renamed from: c10.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C1366m {

    /* JADX INFO: renamed from: a */
    public final byte[] f5567a;

    /* JADX INFO: renamed from: b */
    public final int f5568b;

    public C1366m(byte[] bArr, int i11) {
        this.f5567a = AbstractC1064d.m2647h(bArr);
        this.f5568b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1366m)) {
            return false;
        }
        C1366m c1366m = (C1366m) obj;
        if (c1366m.f5568b != this.f5568b) {
            return false;
        }
        return Arrays.equals(this.f5567a, c1366m.f5567a);
    }

    public final int hashCode() {
        return this.f5568b ^ AbstractC1064d.m2664y(this.f5567a);
    }
}
