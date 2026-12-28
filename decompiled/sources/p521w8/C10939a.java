package p521w8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: w8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10939a {

    /* JADX INFO: renamed from: f */
    public static final C10939a f43576f = new C10939a(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f43577a;

    /* JADX INFO: renamed from: b */
    public final int f43578b;

    /* JADX INFO: renamed from: c */
    public final int f43579c;

    /* JADX INFO: renamed from: d */
    public final long f43580d;

    /* JADX INFO: renamed from: e */
    public final int f43581e;

    public C10939a(long j11, int i11, int i12, long j12, int i13) {
        this.f43577a = j11;
        this.f43578b = i11;
        this.f43579c = i12;
        this.f43580d = j12;
        this.f43581e = i13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10939a) {
            C10939a c10939a = (C10939a) obj;
            if (this.f43577a == c10939a.f43577a && this.f43578b == c10939a.f43578b && this.f43579c == c10939a.f43579c && this.f43580d == c10939a.f43580d && this.f43581e == c10939a.f43581e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f43577a;
        int i11 = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f43578b) * 1000003) ^ this.f43579c) * 1000003;
        long j12 = this.f43580d;
        return this.f43581e ^ ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f43577a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f43578b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f43579c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f43580d);
        sb2.append(", maxBlobByteSizePerRow=");
        return AbstractC6317a.m14169m(sb2, this.f43581e, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
