package p163g0;

import p004a3.AbstractC0073a;
import p494v2.C10644e;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: g0.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4970m0 {

    /* JADX INFO: renamed from: a */
    public final float f23512a;

    /* JADX INFO: renamed from: b */
    public final float f23513b;

    /* JADX INFO: renamed from: c */
    public final float f23514c;

    /* JADX INFO: renamed from: d */
    public final float f23515d;

    public C4970m0(float f11, float f12, float f13, float f14) {
        this.f23512a = f11;
        this.f23513b = f12;
        this.f23514c = f13;
        this.f23515d = f14;
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f12 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f13 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f14 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    /* JADX INFO: renamed from: a */
    public final float m12399a() {
        return this.f23515d;
    }

    /* JADX INFO: renamed from: b */
    public final float m12400b(EnumC10649j enumC10649j) {
        return enumC10649j == EnumC10649j.Ltr ? this.f23512a : this.f23514c;
    }

    /* JADX INFO: renamed from: c */
    public final float m12401c(EnumC10649j enumC10649j) {
        return enumC10649j == EnumC10649j.Ltr ? this.f23514c : this.f23512a;
    }

    /* JADX INFO: renamed from: d */
    public final float m12402d() {
        return this.f23513b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4970m0)) {
            return false;
        }
        C4970m0 c4970m0 = (C4970m0) obj;
        return C10644e.m19969a(this.f23512a, c4970m0.f23512a) && C10644e.m19969a(this.f23513b, c4970m0.f23513b) && C10644e.m19969a(this.f23514c, c4970m0.f23514c) && C10644e.m19969a(this.f23515d, c4970m0.f23515d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f23515d) + AbstractC0073a.m149a(this.f23514c, AbstractC0073a.m149a(this.f23513b, Float.hashCode(this.f23512a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) C10644e.m19970b(this.f23512a)) + ", top=" + ((Object) C10644e.m19970b(this.f23513b)) + ", end=" + ((Object) C10644e.m19970b(this.f23514c)) + ", bottom=" + ((Object) C10644e.m19970b(this.f23515d)) + ')';
    }
}
