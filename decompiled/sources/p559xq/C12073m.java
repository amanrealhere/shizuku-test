package p559xq;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p606z6.EnumC13024a;
import p606z6.EnumC13046l;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: xq.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12073m {

    /* JADX INFO: renamed from: a */
    public final long f45952a;

    /* JADX INFO: renamed from: b */
    public final long f45953b;

    /* JADX INFO: renamed from: c */
    public final int f45954c;

    /* JADX INFO: renamed from: d */
    public final long f45955d;

    /* JADX INFO: renamed from: e */
    public final EnumC13024a f45956e;

    /* JADX INFO: renamed from: f */
    public final EnumC13046l f45957f;

    /* JADX INFO: renamed from: g */
    public final EnumC13048m f45958g;

    public C12073m(int i11, EnumC13024a backoffPolicy, EnumC13046l periodicPolicy, int i12) {
        long j11 = (i12 & 2) != 0 ? 0L : 12L;
        i11 = (i12 & 4) != 0 ? 3 : i11;
        backoffPolicy = (i12 & 16) != 0 ? EnumC13024a.EXPONENTIAL : backoffPolicy;
        periodicPolicy = (i12 & 32) != 0 ? EnumC13046l.UPDATE : periodicPolicy;
        EnumC13048m oneTimePolicy = EnumC13048m.REPLACE;
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        AbstractC6405j.m14278f(periodicPolicy, "periodicPolicy");
        AbstractC6405j.m14278f(oneTimePolicy, "oneTimePolicy");
        this.f45952a = 24L;
        this.f45953b = j11;
        this.f45954c = i11;
        this.f45955d = 1L;
        this.f45956e = backoffPolicy;
        this.f45957f = periodicPolicy;
        this.f45958g = oneTimePolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12073m)) {
            return false;
        }
        C12073m c12073m = (C12073m) obj;
        return this.f45952a == c12073m.f45952a && this.f45953b == c12073m.f45953b && this.f45954c == c12073m.f45954c && this.f45955d == c12073m.f45955d && this.f45956e == c12073m.f45956e && this.f45957f == c12073m.f45957f && this.f45958g == c12073m.f45958g;
    }

    public final int hashCode() {
        return this.f45958g.hashCode() + ((this.f45957f.hashCode() + ((this.f45956e.hashCode() + AbstractC0073a.m153e(AbstractC2834b.m8485b(this.f45954c, AbstractC0073a.m153e(Long.hashCode(this.f45952a) * 31, this.f45953b, 31), 31), this.f45955d, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM169u = AbstractC0073a.m169u(this.f45952a, "WorkerConfig(intervalHours=", ", jitterHours=");
        sbM169u.append(this.f45953b);
        sbM169u.append(", maxRetries=");
        sbM169u.append(this.f45954c);
        sbM169u.append(", backoffDelayMinutes=");
        sbM169u.append(this.f45955d);
        sbM169u.append(", backoffPolicy=");
        sbM169u.append(this.f45956e);
        sbM169u.append(", periodicPolicy=");
        sbM169u.append(this.f45957f);
        sbM169u.append(", oneTimePolicy=");
        sbM169u.append(this.f45958g);
        sbM169u.append(")");
        return sbM169u.toString();
    }
}
