package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: rt.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C9169m implements Comparable {

    /* JADX INFO: renamed from: a */
    public static final C9169m f38037a = new C9169m();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((C9169m) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof C9169m);
    }

    public final int hashCode() {
        int i11 = (int) 0;
        return ((31 + i11) * 31) + i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TraceId{traceId=");
        char[] cArr = new char[32];
        AbstractC9159c.m18452b(cArr, 0);
        AbstractC9159c.m18452b(cArr, 16);
        return AbstractC0073a.m167s(sb2, new String(cArr), ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
