package p028b5;

import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1035n extends AbstractC1038o0 {

    /* JADX INFO: renamed from: d */
    public static final String f4611d;

    /* JADX INFO: renamed from: e */
    public static final String f4612e;

    /* JADX INFO: renamed from: b */
    public final boolean f4613b;

    /* JADX INFO: renamed from: c */
    public final boolean f4614c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4611d = Integer.toString(1, 36);
        f4612e = Integer.toString(2, 36);
    }

    public C1035n() {
        this.f4613b = false;
        this.f4614c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1035n)) {
            return false;
        }
        C1035n c1035n = (C1035n) obj;
        return this.f4614c == c1035n.f4614c && this.f4613b == c1035n.f4613b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f4613b), Boolean.valueOf(this.f4614c));
    }

    public C1035n(boolean z9) {
        this.f4613b = true;
        this.f4614c = z9;
    }
}
