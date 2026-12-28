package c10;

import b50.AbstractC1064d;
import java.util.Arrays;

/* JADX INFO: renamed from: c10.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C1381r {

    /* JADX INFO: renamed from: a */
    public final byte[] f5631a;

    /* JADX INFO: renamed from: b */
    public final int f5632b;

    public C1381r(int i11, int i12, byte[] bArr) {
        this.f5631a = AbstractC1064d.m2647h(bArr);
        this.f5632b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1381r)) {
            return false;
        }
        C1381r c1381r = (C1381r) obj;
        if (c1381r.f5632b != this.f5632b) {
            return false;
        }
        return Arrays.equals(this.f5631a, c1381r.f5631a);
    }

    public final int hashCode() {
        return this.f5632b ^ AbstractC1064d.m2664y(this.f5631a);
    }
}
