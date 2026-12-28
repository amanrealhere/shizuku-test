package p192hc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import p373pc.C8217b;

/* JADX INFO: renamed from: hc.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5411r {

    /* JADX INFO: renamed from: a */
    public final C5410q[] f25075a;

    /* JADX INFO: renamed from: b */
    public final C8217b f25076b;

    public C5411r(C5410q[] c5410qArr) {
        this.f25075a = (C5410q[]) c5410qArr.clone();
        this.f25076b = new C8217b(c5410qArr.length);
        for (int i11 = 0; i11 < c5410qArr.length; i11++) {
            this.f25076b.m17673e(i11, c5410qArr[i11].f25073b);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5411r) && Arrays.equals(((C5411r) obj).f25075a, this.f25075a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f25075a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            C5410q[] c5410qArr = this.f25075a;
            if (i11 >= c5410qArr.length) {
                return sb2.toString();
            }
            if (i11 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(c5410qArr[i11]);
            i11++;
        }
    }
}
