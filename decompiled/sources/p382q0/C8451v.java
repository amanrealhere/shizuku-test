package p382q0;

import p004a3.AbstractC0073a;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C8451v {

    /* JADX INFO: renamed from: a */
    public final float f35853a;

    /* JADX INFO: renamed from: b */
    public final float f35854b;

    /* JADX INFO: renamed from: c */
    public final float f35855c;

    /* JADX INFO: renamed from: d */
    public final float f35856d;

    /* JADX INFO: renamed from: e */
    public final float f35857e;

    public C8451v(float f11, float f12, float f13, float f14, float f15) {
        this.f35853a = f11;
        this.f35854b = f12;
        this.f35855c = f13;
        this.f35856d = f14;
        this.f35857e = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8451v)) {
            return false;
        }
        C8451v c8451v = (C8451v) obj;
        return C10644e.m19969a(this.f35853a, c8451v.f35853a) && C10644e.m19969a(this.f35854b, c8451v.f35854b) && C10644e.m19969a(this.f35855c, c8451v.f35855c) && C10644e.m19969a(this.f35856d, c8451v.f35856d) && C10644e.m19969a(this.f35857e, c8451v.f35857e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f35857e) + AbstractC0073a.m149a(this.f35856d, AbstractC0073a.m149a(this.f35855c, AbstractC0073a.m149a(this.f35854b, Float.hashCode(this.f35853a) * 31, 31), 31), 31);
    }
}
