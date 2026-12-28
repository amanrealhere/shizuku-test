package p522w9;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: w9.qg */
/* JADX INFO: loaded from: classes.dex */
public final class C11269qg {

    /* JADX INFO: renamed from: a */
    public final String f44132a;

    /* JADX INFO: renamed from: b */
    public final int f44133b;

    public C11269qg(String str, int i11) {
        this.f44132a = str;
        this.f44133b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11269qg)) {
            return false;
        }
        C11269qg c11269qg = (C11269qg) obj;
        return this.f44132a.equals(c11269qg.f44132a) && this.f44133b == c11269qg.f44133b;
    }

    public final int hashCode() {
        return this.f44133b ^ ((((this.f44132a.hashCode() ^ 1000003) * 1000003) ^ 1231) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb2.append(this.f44132a);
        sb2.append(", enableFirelog=true, firelogEventType=");
        return AbstractC6317a.m14169m(sb2, this.f44133b, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
