package p521w8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p389q8.C8540a;
import p389q8.C8541b;

/* JADX INFO: renamed from: w8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10940b {

    /* JADX INFO: renamed from: a */
    public final long f43582a;

    /* JADX INFO: renamed from: b */
    public final C8541b f43583b;

    /* JADX INFO: renamed from: c */
    public final C8540a f43584c;

    public C10940b(long j11, C8541b c8541b, C8540a c8540a) {
        this.f43582a = j11;
        this.f43583b = c8541b;
        this.f43584c = c8540a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10940b) {
            C10940b c10940b = (C10940b) obj;
            if (this.f43582a == c10940b.f43582a && this.f43583b.equals(c10940b.f43583b) && this.f43584c.equals(c10940b.f43584c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f43582a;
        return this.f43584c.hashCode() ^ ((((((int) ((j11 >>> 32) ^ j11)) ^ 1000003) * 1000003) ^ this.f43583b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f43582a + ", transportContext=" + this.f43583b + ", event=" + this.f43584c + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
