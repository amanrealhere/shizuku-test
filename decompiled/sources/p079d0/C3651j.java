package p079d0;

import kotlin.jvm.internal.AbstractC6405j;
import p299m1.C7039b;
import p299m1.C7047f;
import p299m1.C7051h;
import p333o1.C7763b;

/* JADX INFO: renamed from: d0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3651j {

    /* JADX INFO: renamed from: a */
    public C7047f f19666a = null;

    /* JADX INFO: renamed from: b */
    public C7039b f19667b = null;

    /* JADX INFO: renamed from: c */
    public C7763b f19668c = null;

    /* JADX INFO: renamed from: d */
    public C7051h f19669d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3651j)) {
            return false;
        }
        C3651j c3651j = (C3651j) obj;
        return AbstractC6405j.m14274b(this.f19666a, c3651j.f19666a) && AbstractC6405j.m14274b(this.f19667b, c3651j.f19667b) && AbstractC6405j.m14274b(this.f19668c, c3651j.f19668c) && AbstractC6405j.m14274b(this.f19669d, c3651j.f19669d);
    }

    public final int hashCode() {
        C7047f c7047f = this.f19666a;
        int iHashCode = (c7047f == null ? 0 : c7047f.hashCode()) * 31;
        C7039b c7039b = this.f19667b;
        int iHashCode2 = (iHashCode + (c7039b == null ? 0 : c7039b.hashCode())) * 31;
        C7763b c7763b = this.f19668c;
        int iHashCode3 = (iHashCode2 + (c7763b == null ? 0 : c7763b.hashCode())) * 31;
        C7051h c7051h = this.f19669d;
        return iHashCode3 + (c7051h != null ? c7051h.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f19666a + ", canvas=" + this.f19667b + ", canvasDrawScope=" + this.f19668c + ", borderPath=" + this.f19669d + ')';
    }
}
