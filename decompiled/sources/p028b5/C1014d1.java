package p028b5;

import java.util.Arrays;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1014d1 {

    /* JADX INFO: renamed from: e */
    public static final String f4328e;

    /* JADX INFO: renamed from: f */
    public static final String f4329f;

    /* JADX INFO: renamed from: g */
    public static final String f4330g;

    /* JADX INFO: renamed from: h */
    public static final String f4331h;

    /* JADX INFO: renamed from: a */
    public final C1056x0 f4332a;

    /* JADX INFO: renamed from: b */
    public final boolean f4333b;

    /* JADX INFO: renamed from: c */
    public final int[] f4334c;

    /* JADX INFO: renamed from: d */
    public final boolean[] f4335d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4328e = Integer.toString(0, 36);
        f4329f = Integer.toString(1, 36);
        f4330g = Integer.toString(3, 36);
        f4331h = Integer.toString(4, 36);
    }

    public C1014d1(C1056x0 c1056x0, boolean z9, int[] iArr, boolean[] zArr) {
        int i11 = c1056x0.f4779a;
        boolean z11 = false;
        AbstractC3927a.m11352c(i11 == iArr.length && i11 == zArr.length);
        this.f4332a = c1056x0;
        if (z9 && i11 > 1) {
            z11 = true;
        }
        this.f4333b = z11;
        this.f4334c = (int[]) iArr.clone();
        this.f4335d = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1014d1.class == obj.getClass()) {
            C1014d1 c1014d1 = (C1014d1) obj;
            if (this.f4333b == c1014d1.f4333b && this.f4332a.equals(c1014d1.f4332a) && Arrays.equals(this.f4334c, c1014d1.f4334c) && Arrays.equals(this.f4335d, c1014d1.f4335d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4335d) + ((Arrays.hashCode(this.f4334c) + (((this.f4332a.hashCode() * 31) + (this.f4333b ? 1 : 0)) * 31)) * 31);
    }
}
