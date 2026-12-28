package p035bp;

import java.time.Duration;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: bp.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1188e {

    /* JADX INFO: renamed from: a */
    public final Duration f5057a;

    /* JADX INFO: renamed from: b */
    public final Duration f5058b;

    /* JADX INFO: renamed from: c */
    public final Duration f5059c;

    /* JADX INFO: renamed from: d */
    public final Duration f5060d;

    public C1188e(Duration duration, Duration duration2, Duration duration3, Duration duration4) {
        this.f5057a = duration;
        this.f5058b = duration2;
        this.f5059c = duration3;
        this.f5060d = duration4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1188e.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.api.config.TimeoutConfig");
        C1188e c1188e = (C1188e) obj;
        return AbstractC6405j.m14274b(this.f5057a, c1188e.f5057a) && AbstractC6405j.m14274b(this.f5058b, c1188e.f5058b) && AbstractC6405j.m14274b(this.f5059c, c1188e.f5059c) && AbstractC6405j.m14274b(this.f5060d, c1188e.f5060d);
    }

    public final int hashCode() {
        Duration duration = this.f5057a;
        int iHashCode = (duration != null ? duration.hashCode() : 0) * 31;
        Duration duration2 = this.f5058b;
        int iHashCode2 = (iHashCode + (duration2 != null ? duration2.hashCode() : 0)) * 31;
        Duration duration3 = this.f5059c;
        int iHashCode3 = (iHashCode2 + (duration3 != null ? duration3.hashCode() : 0)) * 31;
        Duration duration4 = this.f5060d;
        return iHashCode3 + (duration4 != null ? duration4.hashCode() : 0);
    }

    public final String toString() {
        return "TimeoutConfig(connect=" + this.f5057a + ", read=" + this.f5058b + ", write=" + this.f5059c + ", request=" + this.f5060d + ")";
    }
}
