package p606z6;

import android.net.NetworkRequest;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7341x;
import p213i7.C5652f;

/* JADX INFO: renamed from: z6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13032e {

    /* JADX INFO: renamed from: j */
    public static final C13032e f48162j = new C13032e();

    /* JADX INFO: renamed from: a */
    public final EnumC13067z f48163a;

    /* JADX INFO: renamed from: b */
    public final C5652f f48164b;

    /* JADX INFO: renamed from: c */
    public final boolean f48165c;

    /* JADX INFO: renamed from: d */
    public final boolean f48166d;

    /* JADX INFO: renamed from: e */
    public final boolean f48167e;

    /* JADX INFO: renamed from: f */
    public final boolean f48168f;

    /* JADX INFO: renamed from: g */
    public final long f48169g;

    /* JADX INFO: renamed from: h */
    public final long f48170h;

    /* JADX INFO: renamed from: i */
    public final Set f48171i;

    public C13032e() {
        EnumC13067z requiredNetworkType = EnumC13067z.NOT_REQUIRED;
        AbstractC6405j.m14278f(requiredNetworkType, "requiredNetworkType");
        this.f48164b = new C5652f(null);
        this.f48163a = requiredNetworkType;
        this.f48165c = false;
        this.f48166d = false;
        this.f48167e = false;
        this.f48168f = false;
        this.f48169g = -1L;
        this.f48170h = -1L;
        this.f48171i = C7341x.f30923a;
    }

    /* JADX INFO: renamed from: a */
    public final NetworkRequest m22532a() {
        return (NetworkRequest) this.f48164b.f25755a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22533b() {
        return !this.f48171i.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C13032e.class.equals(obj.getClass())) {
            return false;
        }
        C13032e c13032e = (C13032e) obj;
        if (this.f48165c == c13032e.f48165c && this.f48166d == c13032e.f48166d && this.f48167e == c13032e.f48167e && this.f48168f == c13032e.f48168f && this.f48169g == c13032e.f48169g && this.f48170h == c13032e.f48170h && AbstractC6405j.m14274b(m22532a(), c13032e.m22532a()) && this.f48163a == c13032e.f48163a) {
            return AbstractC6405j.m14274b(this.f48171i, c13032e.f48171i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.f48163a.hashCode() * 31) + (this.f48165c ? 1 : 0)) * 31) + (this.f48166d ? 1 : 0)) * 31) + (this.f48167e ? 1 : 0)) * 31) + (this.f48168f ? 1 : 0)) * 31;
        long j11 = this.f48169g;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f48170h;
        int iHashCode2 = (this.f48171i.hashCode() + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestM22532a = m22532a();
        return iHashCode2 + (networkRequestM22532a != null ? networkRequestM22532a.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f48163a + ", requiresCharging=" + this.f48165c + ", requiresDeviceIdle=" + this.f48166d + ", requiresBatteryNotLow=" + this.f48167e + ", requiresStorageNotLow=" + this.f48168f + ", contentTriggerUpdateDelayMillis=" + this.f48169g + ", contentTriggerMaxDelayMillis=" + this.f48170h + ", contentUriTriggers=" + this.f48171i + ", }";
    }

    public C13032e(C5652f c5652f, EnumC13067z requiredNetworkType, boolean z9, boolean z11, boolean z12, boolean z13, long j11, long j12, Set set) {
        AbstractC6405j.m14278f(requiredNetworkType, "requiredNetworkType");
        this.f48164b = c5652f;
        this.f48163a = requiredNetworkType;
        this.f48165c = z9;
        this.f48166d = z11;
        this.f48167e = z12;
        this.f48168f = z13;
        this.f48169g = j11;
        this.f48170h = j12;
        this.f48171i = set;
    }

    public C13032e(C13032e other) {
        AbstractC6405j.m14278f(other, "other");
        this.f48165c = other.f48165c;
        this.f48166d = other.f48166d;
        this.f48164b = other.f48164b;
        this.f48163a = other.f48163a;
        this.f48167e = other.f48167e;
        this.f48168f = other.f48168f;
        this.f48171i = other.f48171i;
        this.f48169g = other.f48169g;
        this.f48170h = other.f48170h;
    }
}
