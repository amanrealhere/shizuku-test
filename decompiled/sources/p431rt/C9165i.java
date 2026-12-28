package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: rt.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9165i implements Comparable {

    /* JADX INFO: renamed from: a */
    public static final C9165i f38024a = new C9165i();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((C9165i) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof C9165i);
    }

    public final int hashCode() {
        return (int) 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanId{spanId=");
        char[] cArr = new char[16];
        AbstractC9159c.m18452b(cArr, 0);
        sb2.append(new String(cArr));
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }
}
