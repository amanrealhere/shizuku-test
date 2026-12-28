package p299m1;

import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;

/* JADX INFO: renamed from: m1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7057k {

    /* JADX INFO: renamed from: a */
    public final ColorFilter f30197a;

    /* JADX INFO: renamed from: b */
    public final long f30198b;

    /* JADX INFO: renamed from: c */
    public final int f30199c;

    public C7057k(long j11, int i11, BlendModeColorFilter blendModeColorFilter) {
        this.f30197a = blendModeColorFilter;
        this.f30198b = j11;
        this.f30199c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7057k)) {
            return false;
        }
        C7057k c7057k = (C7057k) obj;
        return C7064p.m15307c(this.f30198b, c7057k.f30198b) && this.f30199c == c7057k.f30199c;
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Integer.hashCode(this.f30199c) + (Long.hashCode(this.f30198b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC2834b.m8507x(this.f30198b, ", blendMode=", sb2);
        int i11 = this.f30199c;
        if (i11 == 0) {
            str = "Clear";
        } else if (i11 == 1) {
            str = "Src";
        } else if (i11 == 2) {
            str = "Dst";
        } else if (i11 == 3) {
            str = "SrcOver";
        } else if (i11 == 4) {
            str = "DstOver";
        } else if (i11 == 5) {
            str = "SrcIn";
        } else if (i11 == 6) {
            str = "DstIn";
        } else if (i11 == 7) {
            str = "SrcOut";
        } else if (i11 == 8) {
            str = "DstOut";
        } else if (i11 == 9) {
            str = "SrcAtop";
        } else if (i11 == 10) {
            str = "DstAtop";
        } else if (i11 == 11) {
            str = "Xor";
        } else if (i11 == 12) {
            str = "Plus";
        } else if (i11 == 13) {
            str = "Modulate";
        } else if (i11 == 14) {
            str = "Screen";
        } else if (i11 == 15) {
            str = "Overlay";
        } else if (i11 == 16) {
            str = "Darken";
        } else if (i11 == 17) {
            str = "Lighten";
        } else if (i11 == 18) {
            str = "ColorDodge";
        } else if (i11 == 19) {
            str = "ColorBurn";
        } else if (i11 == 20) {
            str = "HardLight";
        } else if (i11 == 21) {
            str = "Softlight";
        } else if (i11 == 22) {
            str = "Difference";
        } else if (i11 == 23) {
            str = "Exclusion";
        } else if (i11 == 24) {
            str = "Multiply";
        } else if (i11 == 25) {
            str = "Hue";
        } else if (i11 == 26) {
            str = "Saturation";
        } else if (i11 == 27) {
            str = "Color";
        } else {
            str = i11 == 28 ? "Luminosity" : C2paManifestList.UNKNOWN_VALUE;
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
