package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11228od;

/* JADX INFO: renamed from: l1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6520e {

    /* JADX INFO: renamed from: a */
    public final float f28602a;

    /* JADX INFO: renamed from: b */
    public final float f28603b;

    /* JADX INFO: renamed from: c */
    public final float f28604c;

    /* JADX INFO: renamed from: d */
    public final float f28605d;

    /* JADX INFO: renamed from: e */
    public final long f28606e;

    /* JADX INFO: renamed from: f */
    public final long f28607f;

    /* JADX INFO: renamed from: g */
    public final long f28608g;

    /* JADX INFO: renamed from: h */
    public final long f28609h;

    static {
        long j11 = AbstractC6516a.f28590a;
        AbstractC11209nd.m20504a(AbstractC6516a.m14514b(j11), AbstractC6516a.m14515c(j11));
    }

    public C6520e(float f11, float f12, float f13, float f14, long j11, long j12, long j13, long j14) {
        this.f28602a = f11;
        this.f28603b = f12;
        this.f28604c = f13;
        this.f28605d = f14;
        this.f28606e = j11;
        this.f28607f = j12;
        this.f28608g = j13;
        this.f28609h = j14;
    }

    /* JADX INFO: renamed from: a */
    public final float m14534a() {
        return this.f28605d - this.f28603b;
    }

    /* JADX INFO: renamed from: b */
    public final float m14535b() {
        return this.f28604c - this.f28602a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6520e)) {
            return false;
        }
        C6520e c6520e = (C6520e) obj;
        return Float.compare(this.f28602a, c6520e.f28602a) == 0 && Float.compare(this.f28603b, c6520e.f28603b) == 0 && Float.compare(this.f28604c, c6520e.f28604c) == 0 && Float.compare(this.f28605d, c6520e.f28605d) == 0 && AbstractC6516a.m14513a(this.f28606e, c6520e.f28606e) && AbstractC6516a.m14513a(this.f28607f, c6520e.f28607f) && AbstractC6516a.m14513a(this.f28608g, c6520e.f28608g) && AbstractC6516a.m14513a(this.f28609h, c6520e.f28609h);
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.f28605d, AbstractC0073a.m149a(this.f28604c, AbstractC0073a.m149a(this.f28603b, Float.hashCode(this.f28602a) * 31, 31), 31), 31);
        int i11 = AbstractC6516a.f28591b;
        return Long.hashCode(this.f28609h) + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(iM149a, this.f28606e, 31), this.f28607f, 31), this.f28608g, 31);
    }

    public final String toString() {
        String str = AbstractC11228od.m20517a(this.f28602a) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28603b) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28604c) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28605d);
        long j11 = this.f28606e;
        long j12 = this.f28607f;
        boolean zM14513a = AbstractC6516a.m14513a(j11, j12);
        long j13 = this.f28608g;
        long j14 = this.f28609h;
        if (!zM14513a || !AbstractC6516a.m14513a(j12, j13) || !AbstractC6516a.m14513a(j13, j14)) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("RoundRect(rect=", str, ", topLeft=");
            sbM8501r.append((Object) AbstractC6516a.m14516d(j11));
            sbM8501r.append(", topRight=");
            sbM8501r.append((Object) AbstractC6516a.m14516d(j12));
            sbM8501r.append(", bottomRight=");
            sbM8501r.append((Object) AbstractC6516a.m14516d(j13));
            sbM8501r.append(", bottomLeft=");
            sbM8501r.append((Object) AbstractC6516a.m14516d(j14));
            sbM8501r.append(')');
            return sbM8501r.toString();
        }
        if (AbstractC6516a.m14514b(j11) == AbstractC6516a.m14515c(j11)) {
            StringBuilder sbM8501r2 = AbstractC2834b.m8501r("RoundRect(rect=", str, ", radius=");
            sbM8501r2.append(AbstractC11228od.m20517a(AbstractC6516a.m14514b(j11)));
            sbM8501r2.append(')');
            return sbM8501r2.toString();
        }
        StringBuilder sbM8501r3 = AbstractC2834b.m8501r("RoundRect(rect=", str, ", x=");
        sbM8501r3.append(AbstractC11228od.m20517a(AbstractC6516a.m14514b(j11)));
        sbM8501r3.append(", y=");
        sbM8501r3.append(AbstractC11228od.m20517a(AbstractC6516a.m14515c(j11)));
        sbM8501r3.append(')');
        return sbM8501r3.toString();
    }
}
