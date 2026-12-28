package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.ArrayList;

/* JADX INFO: renamed from: p8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8194i extends AbstractC8200o {

    /* JADX INFO: renamed from: a */
    public final ArrayList f34615a;

    public C8194i(ArrayList arrayList) {
        this.f34615a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8200o)) {
            return false;
        }
        return this.f34615a.equals(((C8194i) ((AbstractC8200o) obj)).f34615a);
    }

    public final int hashCode() {
        return this.f34615a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f34615a + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
