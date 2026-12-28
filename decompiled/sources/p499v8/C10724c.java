package p499v8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Set;

/* JADX INFO: renamed from: v8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10724c {

    /* JADX INFO: renamed from: a */
    public final long f42835a;

    /* JADX INFO: renamed from: b */
    public final long f42836b;

    /* JADX INFO: renamed from: c */
    public final Set f42837c;

    public C10724c(long j11, long j12, Set set) {
        this.f42835a = j11;
        this.f42836b = j12;
        this.f42837c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10724c) {
            C10724c c10724c = (C10724c) obj;
            if (this.f42835a == c10724c.f42835a && this.f42836b == c10724c.f42836b && this.f42837c.equals(c10724c.f42837c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f42835a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f42836b;
        return this.f42837c.hashCode() ^ ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f42835a + ", maxAllowedDelay=" + this.f42836b + ", flags=" + this.f42837c + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
