package com.samsung.android.app.smartcapture.solution.solutionadapter.document;

import android.graphics.PointF;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/document/DewarpPolicy;", "", "<init>", "()V", "Decision", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DewarpPolicy {

    /* JADX INFO: renamed from: a */
    public static final DewarpPolicy f16988a = new DewarpPolicy();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f16989b;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/document/DewarpPolicy$Decision;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Decision {

        /* JADX INFO: renamed from: a */
        public final List f16990a;

        /* JADX INFO: renamed from: b */
        public final String f16991b;

        public Decision(List list, String reason) {
            AbstractC6405j.m14278f(reason, "reason");
            this.f16990a = list;
            this.f16991b = reason;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) obj;
            return AbstractC6405j.m14274b(this.f16990a, decision.f16990a) && AbstractC6405j.m14274b(this.f16991b, decision.f16991b);
        }

        public final int hashCode() {
            List list = this.f16990a;
            return this.f16991b.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
        }

        public final String toString() {
            return "Decision(dewarpCorners=" + this.f16990a + ", reason=" + this.f16991b + ")";
        }
    }

    static {
        Logger.f13199a.getClass();
        f16989b = Logger.Companion.m6513b("DewarpPolicy");
    }

    private DewarpPolicy() {
    }

    /* JADX INFO: renamed from: a */
    public static float m8069a(PointF pointF, PointF pointF2, PointF pointF3) {
        double degrees = Math.toDegrees(Math.abs(Math.atan2(pointF2.y - pointF.y, pointF2.x - pointF.x) - Math.atan2(pointF3.y - pointF.y, pointF3.x - pointF.x)));
        if (degrees > 180.0d) {
            degrees = 360.0d - degrees;
        }
        return (float) degrees;
    }

    /* JADX INFO: renamed from: b */
    public static float m8070b(PointF pointF, PointF pointF2) {
        return (float) Math.hypot(pointF.x - pointF2.x, pointF.y - pointF2.y);
    }
}
