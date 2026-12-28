package p418r8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: r8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8916a {

    /* JADX INFO: renamed from: a */
    public final EnumC8918c f37110a;

    /* JADX INFO: renamed from: b */
    public final long f37111b;

    public C8916a(EnumC8918c enumC8918c, long j11) {
        if (enumC8918c == null) {
            throw new NullPointerException("Null status");
        }
        this.f37110a = enumC8918c;
        this.f37111b = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8916a) {
            C8916a c8916a = (C8916a) obj;
            if (this.f37110a.equals(c8916a.f37110a) && this.f37111b == c8916a.f37111b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f37110a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f37111b;
        return ((int) ((j11 >>> 32) ^ j11)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f37110a);
        sb2.append(", nextRequestWaitMillis=");
        return AbstractC0073a.m157i(this.f37111b, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, sb2);
    }
}
