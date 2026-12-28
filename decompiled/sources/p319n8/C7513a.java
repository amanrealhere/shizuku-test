package p319n8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: n8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7513a {

    /* JADX INFO: renamed from: a */
    public final Object f31380a;

    /* JADX INFO: renamed from: b */
    public final EnumC7515c f31381b;

    public C7513a(Object obj, EnumC7515c enumC7515c) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f31380a = obj;
        if (enumC7515c == null) {
            throw new NullPointerException("Null priority");
        }
        this.f31381b = enumC7515c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7513a) {
            C7513a c7513a = (C7513a) obj;
            if (this.f31380a.equals(c7513a.f31380a) && this.f31381b.equals(c7513a.f31381b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f31381b.hashCode() ^ (((1000003 * 1000003) ^ this.f31380a.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f31380a + ", priority=" + this.f31381b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
