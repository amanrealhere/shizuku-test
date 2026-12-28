package p028b5;

import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1044r0 extends AbstractC1038o0 {

    /* JADX INFO: renamed from: d */
    public static final String f4666d;

    /* JADX INFO: renamed from: e */
    public static final String f4667e;

    /* JADX INFO: renamed from: b */
    public final boolean f4668b;

    /* JADX INFO: renamed from: c */
    public final boolean f4669c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4666d = Integer.toString(1, 36);
        f4667e = Integer.toString(2, 36);
    }

    public C1044r0() {
        this.f4668b = false;
        this.f4669c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1044r0)) {
            return false;
        }
        C1044r0 c1044r0 = (C1044r0) obj;
        return this.f4669c == c1044r0.f4669c && this.f4668b == c1044r0.f4668b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f4668b), Boolean.valueOf(this.f4669c));
    }

    public C1044r0(boolean z9) {
        this.f4668b = true;
        this.f4669c = z9;
    }
}
