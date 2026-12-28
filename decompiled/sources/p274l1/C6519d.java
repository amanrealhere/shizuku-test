package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11228od;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: l1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6519d {

    /* JADX INFO: renamed from: e */
    public static final C6519d f28597e = new C6519d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f28598a;

    /* JADX INFO: renamed from: b */
    public final float f28599b;

    /* JADX INFO: renamed from: c */
    public final float f28600c;

    /* JADX INFO: renamed from: d */
    public final float f28601d;

    public C6519d(float f11, float f12, float f13, float f14) {
        this.f28598a = f11;
        this.f28599b = f12;
        this.f28600c = f13;
        this.f28601d = f14;
    }

    /* JADX INFO: renamed from: a */
    public final long m14529a() {
        return AbstractC11247pd.m20526a((m14531c() / 2.0f) + this.f28598a, (m14530b() / 2.0f) + this.f28599b);
    }

    /* JADX INFO: renamed from: b */
    public final float m14530b() {
        return this.f28601d - this.f28599b;
    }

    /* JADX INFO: renamed from: c */
    public final float m14531c() {
        return this.f28600c - this.f28598a;
    }

    /* JADX INFO: renamed from: d */
    public final C6519d m14532d(float f11, float f12) {
        return new C6519d(this.f28598a + f11, this.f28599b + f12, this.f28600c + f11, this.f28601d + f12);
    }

    /* JADX INFO: renamed from: e */
    public final C6519d m14533e(long j11) {
        return new C6519d(C6518c.m14522d(j11) + this.f28598a, C6518c.m14523e(j11) + this.f28599b, C6518c.m14522d(j11) + this.f28600c, C6518c.m14523e(j11) + this.f28601d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6519d)) {
            return false;
        }
        C6519d c6519d = (C6519d) obj;
        return Float.compare(this.f28598a, c6519d.f28598a) == 0 && Float.compare(this.f28599b, c6519d.f28599b) == 0 && Float.compare(this.f28600c, c6519d.f28600c) == 0 && Float.compare(this.f28601d, c6519d.f28601d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28601d) + AbstractC0073a.m149a(this.f28600c, AbstractC0073a.m149a(this.f28599b, Float.hashCode(this.f28598a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC11228od.m20517a(this.f28598a) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28599b) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28600c) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28601d) + ')';
    }
}
