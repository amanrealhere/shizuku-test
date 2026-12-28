package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.List;

/* JADX INFO: renamed from: rt.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9158b {

    /* JADX INFO: renamed from: a */
    public final List f38018a;

    public C9158b(List list) {
        if (list == null) {
            throw new NullPointerException("Null entries");
        }
        this.f38018a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9158b) {
            return this.f38018a.equals(((C9158b) obj).f38018a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38018a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Tracestate{entries=" + this.f38018a + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
