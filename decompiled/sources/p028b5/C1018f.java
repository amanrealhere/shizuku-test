package p028b5;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import p004a3.AbstractC0073a;
import p084d5.AbstractC3933g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: b5.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1018f {

    /* JADX INFO: renamed from: h */
    public static final String f4375h;

    /* JADX INFO: renamed from: i */
    public static final String f4376i;

    /* JADX INFO: renamed from: j */
    public static final String f4377j;

    /* JADX INFO: renamed from: k */
    public static final String f4378k;

    /* JADX INFO: renamed from: l */
    public static final String f4379l;

    /* JADX INFO: renamed from: m */
    public static final String f4380m;

    /* JADX INFO: renamed from: a */
    public final int f4381a;

    /* JADX INFO: renamed from: b */
    public final int f4382b;

    /* JADX INFO: renamed from: c */
    public final int f4383c;

    /* JADX INFO: renamed from: d */
    public final byte[] f4384d;

    /* JADX INFO: renamed from: e */
    public final int f4385e;

    /* JADX INFO: renamed from: f */
    public final int f4386f;

    /* JADX INFO: renamed from: g */
    public int f4387g;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4375h = Integer.toString(0, 36);
        f4376i = Integer.toString(1, 36);
        f4377j = Integer.toString(2, 36);
        f4378k = Integer.toString(3, 36);
        f4379l = Integer.toString(4, 36);
        f4380m = Integer.toString(5, 36);
    }

    public C1018f(int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        this.f4381a = i11;
        this.f4382b = i12;
        this.f4383c = i13;
        this.f4384d = bArr;
        this.f4385e = i14;
        this.f4386f = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1018f.class == obj.getClass()) {
            C1018f c1018f = (C1018f) obj;
            if (this.f4381a == c1018f.f4381a && this.f4382b == c1018f.f4382b && this.f4383c == c1018f.f4383c && Arrays.equals(this.f4384d, c1018f.f4384d) && this.f4385e == c1018f.f4385e && this.f4386f == c1018f.f4386f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4387g == 0) {
            this.f4387g = ((AbstractC0073a.m152d((((((527 + this.f4381a) * 31) + this.f4382b) * 31) + this.f4383c) * 31, 31, this.f4384d) + this.f4385e) * 31) + this.f4386f;
        }
        return this.f4387g;
    }

    public final String toString() {
        String strM17545f;
        String strM17545f2;
        String strM17545f3;
        String str;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        int i11 = this.f4381a;
        if (i11 == -1) {
            strM17545f = "Unset color space";
        } else if (i11 == 6) {
            strM17545f = "BT2020";
        } else if (i11 != 1) {
            strM17545f = i11 != 2 ? AbstractC8471a.m17545f(i11, "Undefined color space ") : "BT601";
        } else {
            strM17545f = "BT709";
        }
        sb2.append(strM17545f);
        sb2.append(ArcCommonLog.TAG_COMMA);
        int i12 = this.f4382b;
        if (i12 == -1) {
            strM17545f2 = "Unset color range";
        } else if (i12 != 1) {
            strM17545f2 = i12 != 2 ? AbstractC8471a.m17545f(i12, "Undefined color range ") : "Limited range";
        } else {
            strM17545f2 = "Full range";
        }
        sb2.append(strM17545f2);
        sb2.append(ArcCommonLog.TAG_COMMA);
        int i13 = this.f4383c;
        if (i13 == -1) {
            strM17545f3 = "Unset color transfer";
        } else if (i13 == 10) {
            strM17545f3 = "Gamma 2.2";
        } else if (i13 == 1) {
            strM17545f3 = "Linear";
        } else if (i13 == 2) {
            strM17545f3 = "sRGB";
        } else if (i13 == 3) {
            strM17545f3 = "SDR SMPTE 170M";
        } else if (i13 != 6) {
            strM17545f3 = i13 != 7 ? AbstractC8471a.m17545f(i13, "Undefined color transfer ") : "HLG";
        } else {
            strM17545f3 = "ST2084 PQ";
        }
        sb2.append(strM17545f3);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4384d != null);
        sb2.append(ArcCommonLog.TAG_COMMA);
        String str2 = "NA";
        int i14 = this.f4385e;
        if (i14 != -1) {
            str = i14 + "bit Luma";
        } else {
            str = "NA";
        }
        sb2.append(str);
        sb2.append(ArcCommonLog.TAG_COMMA);
        int i15 = this.f4386f;
        if (i15 != -1) {
            str2 = i15 + "bit Chroma";
        }
        return AbstractC0073a.m167s(sb2, str2, ")");
    }
}
