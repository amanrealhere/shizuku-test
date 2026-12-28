package p299m1;

import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;

/* JADX INFO: renamed from: m1.w */
/* JADX INFO: loaded from: classes.dex */
public final class C7071w {

    /* JADX INFO: renamed from: a */
    public final int f30219a;

    public final boolean equals(Object obj) {
        if (obj instanceof C7071w) {
            return this.f30219a == ((C7071w) obj).f30219a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30219a);
    }

    public final String toString() {
        int i11 = this.f30219a;
        if (i11 == 0) {
            return "Argb8888";
        }
        if (i11 == 1) {
            return "Alpha8";
        }
        if (i11 == 2) {
            return "Rgb565";
        }
        if (i11 == 3) {
            return "F16";
        }
        return i11 == 4 ? "Gpu" : C2paManifestList.UNKNOWN_VALUE;
    }
}
