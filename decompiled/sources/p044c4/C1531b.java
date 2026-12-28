package p044c4;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;

/* JADX INFO: renamed from: c4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1531b {

    /* JADX INFO: renamed from: a */
    public final Object f6231a;

    /* JADX INFO: renamed from: b */
    public final Object f6232b;

    public C1531b(Object obj, Object obj2) {
        this.f6231a = obj;
        this.f6232b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1531b)) {
            return false;
        }
        C1531b c1531b = (C1531b) obj;
        return Objects.equals(c1531b.f6231a, this.f6231a) && Objects.equals(c1531b.f6232b, this.f6232b);
    }

    public final int hashCode() {
        Object obj = this.f6231a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f6232b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f6231a + " " + this.f6232b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
