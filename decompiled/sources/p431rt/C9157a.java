package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: rt.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9157a {

    /* JADX INFO: renamed from: a */
    public final boolean f38016a;

    /* JADX INFO: renamed from: b */
    public final C9167k f38017b;

    public C9157a(boolean z9, C9167k c9167k) {
        this.f38016a = z9;
        this.f38017b = c9167k;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9157a)) {
            return false;
        }
        C9157a c9157a = (C9157a) obj;
        C9167k c9167k = c9157a.f38017b;
        if (this.f38016a != c9157a.f38016a) {
            return false;
        }
        C9167k c9167k2 = this.f38017b;
        if (c9167k2 == null) {
            return c9167k == null;
        }
        return c9167k2.equals(c9167k);
    }

    public final int hashCode() {
        int i11 = ((this.f38016a ? 1231 : 1237) ^ 1000003) * 1000003;
        C9167k c9167k = this.f38017b;
        return (c9167k == null ? 0 : c9167k.hashCode()) ^ i11;
    }

    public final String toString() {
        return "EndSpanOptions{sampleToLocalSpanStore=" + this.f38016a + ", status=" + this.f38017b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
