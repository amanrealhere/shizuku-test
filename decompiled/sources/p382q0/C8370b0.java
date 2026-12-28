package p382q0;

import p004a3.AbstractC0073a;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8370b0 {

    /* JADX INFO: renamed from: a */
    public final float f35452a;

    /* JADX INFO: renamed from: b */
    public final float f35453b;

    /* JADX INFO: renamed from: c */
    public final float f35454c;

    /* JADX INFO: renamed from: d */
    public final float f35455d;

    /* JADX INFO: renamed from: e */
    public final float f35456e;

    public C8370b0(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f35452a = f11;
        this.f35453b = f12;
        this.f35454c = f13;
        this.f35455d = f14;
        this.f35456e = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8370b0)) {
            return false;
        }
        C8370b0 c8370b0 = (C8370b0) obj;
        return C10644e.m19969a(this.f35452a, c8370b0.f35452a) && C10644e.m19969a(this.f35453b, c8370b0.f35453b) && C10644e.m19969a(this.f35454c, c8370b0.f35454c) && C10644e.m19969a(this.f35455d, c8370b0.f35455d) && C10644e.m19969a(this.f35456e, c8370b0.f35456e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f35456e) + AbstractC0073a.m149a(this.f35455d, AbstractC0073a.m149a(this.f35454c, AbstractC0073a.m149a(this.f35453b, Float.hashCode(this.f35452a) * 31, 31), 31), 31);
    }
}
