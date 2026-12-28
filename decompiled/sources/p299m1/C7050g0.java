package p299m1;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p004a3.AbstractC0073a;
import p274l1.C6518c;

/* JADX INFO: renamed from: m1.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7050g0 {

    /* JADX INFO: renamed from: d */
    public static final C7050g0 f30176d = new C7050g0(AbstractC7044d0.m15264c(SeslTokenColorPrimitives.basic_token_gray_black), 0, 0.0f);

    /* JADX INFO: renamed from: a */
    public final long f30177a;

    /* JADX INFO: renamed from: b */
    public final long f30178b;

    /* JADX INFO: renamed from: c */
    public final float f30179c;

    public C7050g0(long j11, long j12, float f11) {
        this.f30177a = j11;
        this.f30178b = j12;
        this.f30179c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7050g0)) {
            return false;
        }
        C7050g0 c7050g0 = (C7050g0) obj;
        return C7064p.m15307c(this.f30177a, c7050g0.f30177a) && C6518c.m14520b(this.f30178b, c7050g0.f30178b) && this.f30179c == c7050g0.f30179c;
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Float.hashCode(this.f30179c) + AbstractC0073a.m153e(Long.hashCode(this.f30177a) * 31, this.f30178b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        AbstractC2834b.m8507x(this.f30177a, ", offset=", sb2);
        sb2.append((Object) C6518c.m14528j(this.f30178b));
        sb2.append(", blurRadius=");
        return AbstractC0073a.m165q(sb2, this.f30179c, ')');
    }
}
