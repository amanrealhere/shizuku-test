package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;

/* JADX INFO: renamed from: rt.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9170n {

    /* JADX INFO: renamed from: b */
    public static final C9170n f38038b = new C9170n((byte) 0);

    /* JADX INFO: renamed from: a */
    public final byte f38039a;

    public C9170n(byte b9) {
        this.f38039a = b9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C9170n) && this.f38039a == ((C9170n) obj).f38039a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new byte[]{this.f38039a});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TraceOptions{sampled=");
        sb2.append((this.f38039a & 1) != 0);
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }
}
