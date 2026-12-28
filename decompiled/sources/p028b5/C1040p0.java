package p028b5;

import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1040p0 extends AbstractC1038o0 {

    /* JADX INFO: renamed from: d */
    public static final String f4636d;

    /* JADX INFO: renamed from: e */
    public static final String f4637e;

    /* JADX INFO: renamed from: b */
    public final int f4638b;

    /* JADX INFO: renamed from: c */
    public final float f4639c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4636d = Integer.toString(1, 36);
        f4637e = Integer.toString(2, 36);
    }

    public C1040p0(int i11) {
        AbstractC3927a.m11351b("maxStars must be a positive integer", i11 > 0);
        this.f4638b = i11;
        this.f4639c = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1040p0)) {
            return false;
        }
        C1040p0 c1040p0 = (C1040p0) obj;
        return this.f4638b == c1040p0.f4638b && this.f4639c == c1040p0.f4639c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f4638b), Float.valueOf(this.f4639c));
    }

    public C1040p0(int i11, float f11) {
        boolean z9 = false;
        AbstractC3927a.m11351b("maxStars must be a positive integer", i11 > 0);
        if (f11 >= 0.0f && f11 <= i11) {
            z9 = true;
        }
        AbstractC3927a.m11351b("starRating is out of range [0, maxStars]", z9);
        this.f4638b = i11;
        this.f4639c = f11;
    }
}
