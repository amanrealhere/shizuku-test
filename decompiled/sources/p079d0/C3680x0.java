package p079d0;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p163g0.C4970m0;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;

/* JADX INFO: renamed from: d0.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3680x0 {

    /* JADX INFO: renamed from: a */
    public final long f19766a;

    /* JADX INFO: renamed from: b */
    public final C4970m0 f19767b;

    public C3680x0() {
        long jM15264c = AbstractC7044d0.m15264c(4284900966L);
        float f11 = 0;
        C4970m0 c4970m0 = new C4970m0(f11, f11, f11, f11);
        this.f19766a = jM15264c;
        this.f19767b = c4970m0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C3680x0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C3680x0 c3680x0 = (C3680x0) obj;
        return C7064p.m15307c(this.f19766a, c3680x0.f19766a) && AbstractC6405j.m14274b(this.f19767b, c3680x0.f19767b);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return this.f19767b.hashCode() + (Long.hashCode(this.f19766a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC2834b.m8507x(this.f19766a, ", drawPadding=", sb2);
        sb2.append(this.f19767b);
        sb2.append(')');
        return sb2.toString();
    }
}
