package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: b5.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1056x0 {

    /* JADX INFO: renamed from: e */
    public static final String f4777e;

    /* JADX INFO: renamed from: f */
    public static final String f4778f;

    /* JADX INFO: renamed from: a */
    public final int f4779a;

    /* JADX INFO: renamed from: b */
    public final String f4780b;

    /* JADX INFO: renamed from: c */
    public final C1033m[] f4781c;

    /* JADX INFO: renamed from: d */
    public int f4782d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4777e = Integer.toString(0, 36);
        f4778f = Integer.toString(1, 36);
    }

    public C1056x0(String str, C1033m... c1033mArr) {
        AbstractC3927a.m11352c(c1033mArr.length > 0);
        this.f4780b = str;
        this.f4781c = c1033mArr;
        this.f4779a = c1033mArr.length;
        if (AbstractC1026i0.m2581b(c1033mArr[0].f4595n) == -1) {
            AbstractC1026i0.m2581b(c1033mArr[0].f4594m);
        }
        String str2 = c1033mArr[0].f4585d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i11 = c1033mArr[0].f4587f | 16384;
        for (int i12 = 1; i12 < c1033mArr.length; i12++) {
            String str3 = c1033mArr[i12].f4585d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                m2602b(i12, "languages", c1033mArr[0].f4585d, c1033mArr[i12].f4585d);
                return;
            } else {
                if (i11 != (c1033mArr[i12].f4587f | 16384)) {
                    m2602b(i12, "role flags", Integer.toBinaryString(c1033mArr[0].f4587f), Integer.toBinaryString(c1033mArr[i12].f4587f));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1056x0 m2601a(Bundle bundle) {
        C0231q c0231qM11356g;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f4777e);
        if (parcelableArrayList == null) {
            C0216b c0216b = AbstractC0220f.f671b;
            c0231qM11356g = C0231q.f701e;
        } else {
            c0231qM11356g = AbstractC3927a.m11356g(new C1029k(5), parcelableArrayList);
        }
        return new C1056x0(bundle.getString(f4778f, ""), (C1033m[]) c0231qM11356g.toArray(new C1033m[0]));
    }

    /* JADX INFO: renamed from: b */
    public static void m2602b(int i11, String str, String str2, String str3) {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbM17555p.append(str3);
        sbM17555p.append("' (track ");
        sbM17555p.append(i11);
        sbM17555p.append(")");
        IllegalStateException illegalStateException = new IllegalStateException(sbM17555p.toString());
        synchronized (AbstractC3927a.f20516a) {
            Log.e("TrackGroup", AbstractC3927a.m11350a("", illegalStateException));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1056x0.class == obj.getClass()) {
            C1056x0 c1056x0 = (C1056x0) obj;
            if (this.f4780b.equals(c1056x0.f4780b) && Arrays.equals(this.f4781c, c1056x0.f4781c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4782d == 0) {
            this.f4782d = Arrays.hashCode(this.f4781c) + AbstractC6317a.m14159c(527, 31, this.f4780b);
        }
        return this.f4782d;
    }
}
