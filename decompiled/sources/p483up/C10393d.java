package p483up;

import java.util.ArrayList;

/* JADX INFO: renamed from: up.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10393d {

    /* JADX INFO: renamed from: a */
    public final int f41619a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f41620b;

    public C10393d(int i11, ArrayList arrayList) {
        this.f41619a = i11;
        this.f41620b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10393d)) {
            return false;
        }
        C10393d c10393d = (C10393d) obj;
        return this.f41619a == c10393d.f41619a && this.f41620b.equals(c10393d.f41620b);
    }

    public final int hashCode() {
        return this.f41620b.hashCode() + (Integer.hashCode(this.f41619a) * 31);
    }

    public final String toString() {
        return "TpmPcrSelection(hashAlg=" + this.f41619a + ", pcrIndices=" + this.f41620b + ")";
    }
}
