package p028b5;

import ac.AbstractC0220f;
import java.util.Collections;
import java.util.List;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1058y0 {

    /* JADX INFO: renamed from: c */
    public static final String f4790c;

    /* JADX INFO: renamed from: d */
    public static final String f4791d;

    /* JADX INFO: renamed from: a */
    public final C1056x0 f4792a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0220f f4793b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4790c = Integer.toString(0, 36);
        f4791d = Integer.toString(1, 36);
    }

    public C1058y0(C1056x0 c1056x0, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c1056x0.f4779a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f4792a = c1056x0;
        this.f4793b = AbstractC0220f.m522s(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1058y0.class == obj.getClass()) {
            C1058y0 c1058y0 = (C1058y0) obj;
            if (this.f4792a.equals(c1058y0.f4792a) && this.f4793b.equals(c1058y0.f4793b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f4793b.hashCode() * 31) + this.f4792a.hashCode();
    }
}
