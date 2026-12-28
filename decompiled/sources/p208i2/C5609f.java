package p208i2;

import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;

/* JADX INFO: renamed from: i2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5609f {

    /* JADX INFO: renamed from: a */
    public final int f25586a;

    public final boolean equals(Object obj) {
        if (obj instanceof C5609f) {
            return this.f25586a == ((C5609f) obj).f25586a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25586a);
    }

    public final String toString() {
        int i11 = this.f25586a;
        if (i11 == 0) {
            return "Button";
        }
        if (i11 == 1) {
            return "Checkbox";
        }
        if (i11 == 2) {
            return "Switch";
        }
        if (i11 == 3) {
            return "RadioButton";
        }
        if (i11 == 4) {
            return "Tab";
        }
        if (i11 == 5) {
            return "Image";
        }
        return i11 == 6 ? "DropdownList" : C2paManifestList.UNKNOWN_VALUE;
    }
}
