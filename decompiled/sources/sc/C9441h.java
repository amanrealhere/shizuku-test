package sc;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: sc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9441h {

    /* JADX INFO: renamed from: a */
    public final Class f38853a;

    /* JADX INFO: renamed from: b */
    public final int f38854b;

    /* JADX INFO: renamed from: c */
    public final int f38855c;

    public C9441h(int i11, int i12, Class cls) {
        this.f38853a = cls;
        this.f38854b = i11;
        this.f38855c = i12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9441h)) {
            return false;
        }
        C9441h c9441h = (C9441h) obj;
        return this.f38853a == c9441h.f38853a && this.f38854b == c9441h.f38854b && this.f38855c == c9441h.f38855c;
    }

    public final int hashCode() {
        return this.f38855c ^ ((((this.f38853a.hashCode() ^ 1000003) * 1000003) ^ this.f38854b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f38853a);
        sb2.append(", type=");
        int i11 = this.f38854b;
        if (i11 == 1) {
            str = "required";
        } else {
            str = i11 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i12 = this.f38855c;
        if (i12 == 0) {
            str2 = "direct";
        } else if (i12 == 1) {
            str2 = "provider";
        } else {
            if (i12 != 2) {
                throw new AssertionError(AbstractC8471a.m17545f(i12, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return AbstractC0073a.m167s(sb2, str2, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
