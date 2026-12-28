package p028b5;

import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1028j0 extends AbstractC1038o0 {

    /* JADX INFO: renamed from: c */
    public static final String f4487c;

    /* JADX INFO: renamed from: b */
    public final float f4488b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4487c = Integer.toString(1, 36);
    }

    public C1028j0() {
        this.f4488b = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1028j0) {
            return this.f4488b == ((C1028j0) obj).f4488b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.f4488b));
    }

    public C1028j0(float f11) {
        AbstractC3927a.m11351b("percent must be in the range of [0, 100]", f11 >= 0.0f && f11 <= 100.0f);
        this.f4488b = f11;
    }
}
