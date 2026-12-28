package p251jx;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: jx.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C6231x {

    /* JADX INFO: renamed from: a */
    public final boolean f27645a;

    /* JADX INFO: renamed from: b */
    public final List f27646b = C7339v.f30921a;

    public C6231x(boolean z9) {
        this.f27645a = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6231x)) {
            return false;
        }
        C6231x c6231x = (C6231x) obj;
        return this.f27645a == c6231x.f27645a && AbstractC6405j.m14274b(this.f27646b, c6231x.f27646b);
    }

    public final int hashCode() {
        return this.f27646b.hashCode() + (Boolean.hashCode(this.f27645a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreReleaseInfo(isInvisible=");
        sb2.append(this.f27645a);
        sb2.append(", poisoningFeatures=");
        return AbstractC8471a.m17551l(sb2, this.f27646b, ')');
    }
}
