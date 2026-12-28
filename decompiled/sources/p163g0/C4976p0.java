package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: g0.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4976p0 {

    /* JADX INFO: renamed from: a */
    public float f23532a = 0.0f;

    /* JADX INFO: renamed from: b */
    public boolean f23533b = true;

    /* JADX INFO: renamed from: c */
    public C4987v f23534c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4976p0)) {
            return false;
        }
        C4976p0 c4976p0 = (C4976p0) obj;
        return Float.compare(this.f23532a, c4976p0.f23532a) == 0 && this.f23533b == c4976p0.f23533b && AbstractC6405j.m14274b(this.f23534c, c4976p0.f23534c);
    }

    public final int hashCode() {
        int iM151c = AbstractC0073a.m151c(Float.hashCode(this.f23532a) * 31, 31, this.f23533b);
        C4987v c4987v = this.f23534c;
        return (iM151c + (c4987v == null ? 0 : c4987v.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f23532a + ", fill=" + this.f23533b + ", crossAxisAlignment=" + this.f23534c + ", flowLayoutData=null)";
    }
}
