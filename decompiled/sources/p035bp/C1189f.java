package p035bp;

import java.util.concurrent.TimeUnit;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: bp.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1189f {

    /* JADX INFO: renamed from: d */
    public static final long f5061d = TimeUnit.DAYS.toSeconds(30);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f5062e = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f5063a;

    /* JADX INFO: renamed from: b */
    public final long f5064b;

    /* JADX INFO: renamed from: c */
    public final int f5065c;

    public C1189f(int i11, long j11, boolean z9) {
        this.f5063a = z9;
        this.f5064b = j11;
        this.f5065c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189f)) {
            return false;
        }
        C1189f c1189f = (C1189f) obj;
        return this.f5063a == c1189f.f5063a && this.f5064b == c1189f.f5064b && this.f5065c == c1189f.f5065c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5065c) + AbstractC0073a.m153e(Boolean.hashCode(this.f5063a) * 31, this.f5064b, 31);
    }

    public final String toString() {
        return "TransparencyReportConfig(enabled=" + this.f5063a + ", retentionSeconds=" + this.f5064b + ", maxCount=" + this.f5065c + ")";
    }
}
