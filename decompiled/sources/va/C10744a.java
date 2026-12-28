package va;

import kotlin.jvm.internal.AbstractC6405j;
import p331o.C7708a;

/* JADX INFO: renamed from: va.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10744a {

    /* JADX INFO: renamed from: a */
    public final int f42878a;

    /* JADX INFO: renamed from: b */
    public final C7708a f42879b;

    public C10744a(int i11, C7708a c7708a) {
        this.f42878a = i11;
        this.f42879b = c7708a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10744a)) {
            return false;
        }
        C10744a c10744a = (C10744a) obj;
        return this.f42878a == c10744a.f42878a && AbstractC6405j.m14274b(this.f42879b, c10744a.f42879b);
    }

    public final int hashCode() {
        return this.f42879b.hashCode() + (Integer.hashCode(this.f42878a) * 31);
    }

    public final String toString() {
        return "ElevationBlur(elevationResId=" + this.f42878a + ", blur=" + this.f42879b + ')';
    }
}
