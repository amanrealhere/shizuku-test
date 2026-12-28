package p139f5;

import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4595n0 {

    /* JADX INFO: renamed from: c */
    public static final C4595n0 f22586c = new C4595n0(false, false);

    /* JADX INFO: renamed from: d */
    public static final String f22587d;

    /* JADX INFO: renamed from: e */
    public static final String f22588e;

    /* JADX INFO: renamed from: a */
    public final boolean f22589a;

    /* JADX INFO: renamed from: b */
    public final boolean f22590b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22587d = Integer.toString(0, 36);
        f22588e = Integer.toString(1, 36);
    }

    public C4595n0(boolean z9, boolean z11) {
        this.f22589a = z9;
        this.f22590b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4595n0)) {
            return false;
        }
        C4595n0 c4595n0 = (C4595n0) obj;
        return this.f22589a == c4595n0.f22589a && this.f22590b == c4595n0.f22590b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f22589a), Boolean.valueOf(this.f22590b));
    }
}
