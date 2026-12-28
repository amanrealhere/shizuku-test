package p028b5;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1006b {

    /* JADX INFO: renamed from: f */
    public static final C1006b f4190f = new C1006b(new C1003a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: g */
    public static final String f4191g;

    /* JADX INFO: renamed from: h */
    public static final String f4192h;

    /* JADX INFO: renamed from: i */
    public static final String f4193i;

    /* JADX INFO: renamed from: j */
    public static final String f4194j;

    /* JADX INFO: renamed from: a */
    public final int f4195a;

    /* JADX INFO: renamed from: b */
    public final long f4196b;

    /* JADX INFO: renamed from: c */
    public final long f4197c;

    /* JADX INFO: renamed from: d */
    public final int f4198d;

    /* JADX INFO: renamed from: e */
    public final C1003a[] f4199e;

    static {
        C1003a c1003a = new C1003a(0L, -1, -1, new int[0], new C1010c0[0], new long[0], 0L, false);
        int[] iArr = c1003a.f4172f;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c1003a.f4173g;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        new C1003a(c1003a.f4167a, 0, c1003a.f4169c, iArrCopyOf, (C1010c0[]) Arrays.copyOf(c1003a.f4171e, 0), jArrCopyOf, c1003a.f4174h, c1003a.f4175i);
        int i11 = AbstractC3933g.f20530a;
        f4191g = Integer.toString(1, 36);
        f4192h = Integer.toString(2, 36);
        f4193i = Integer.toString(3, 36);
        f4194j = Integer.toString(4, 36);
    }

    public C1006b(C1003a[] c1003aArr, long j11, long j12, int i11) {
        this.f4196b = j11;
        this.f4197c = j12;
        this.f4195a = c1003aArr.length + i11;
        this.f4199e = c1003aArr;
        this.f4198d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1006b.class != obj.getClass()) {
            return false;
        }
        C1006b c1006b = (C1006b) obj;
        int i11 = AbstractC3933g.f20530a;
        return this.f4195a == c1006b.f4195a && this.f4196b == c1006b.f4196b && this.f4197c == c1006b.f4197c && this.f4198d == c1006b.f4198d && Arrays.equals(this.f4199e, c1006b.f4199e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4199e) + (((((((this.f4195a * 961) + ((int) this.f4196b)) * 31) + ((int) this.f4197c)) * 31) + this.f4198d) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb2.append(this.f4196b);
        sb2.append(", adGroups=[");
        int i11 = 0;
        while (true) {
            C1003a[] c1003aArr = this.f4199e;
            if (i11 >= c1003aArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=");
            sb2.append(c1003aArr[i11].f4167a);
            sb2.append(", ads=[");
            for (int i12 = 0; i12 < c1003aArr[i11].f4172f.length; i12++) {
                sb2.append("ad(state=");
                int i13 = c1003aArr[i11].f4172f[i12];
                if (i13 == 0) {
                    sb2.append('_');
                } else if (i13 == 1) {
                    sb2.append('R');
                } else if (i13 == 2) {
                    sb2.append('S');
                } else if (i13 == 3) {
                    sb2.append('P');
                } else if (i13 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(c1003aArr[i11].f4173g[i12]);
                sb2.append(')');
                if (i12 < c1003aArr[i11].f4172f.length - 1) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
            }
            sb2.append("])");
            if (i11 < c1003aArr.length - 1) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            i11++;
        }
    }
}
