package p155ft;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ft.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4882b implements Comparable {

    /* JADX INFO: renamed from: H */
    public final int f23308H;

    /* JADX INFO: renamed from: L */
    public final long f23309L;

    /* JADX INFO: renamed from: a */
    public final int f23310a;

    /* JADX INFO: renamed from: b */
    public final int f23311b;

    /* JADX INFO: renamed from: c */
    public final int f23312c;

    /* JADX INFO: renamed from: d */
    public final EnumC4886f f23313d;

    /* JADX INFO: renamed from: e */
    public final int f23314e;

    /* JADX INFO: renamed from: f */
    public final int f23315f;

    /* JADX INFO: renamed from: s */
    public final EnumC4884d f23316s;

    static {
        AbstractC4881a.m12342a(0L);
    }

    public C4882b(int i11, int i12, int i13, EnumC4886f dayOfWeek, int i14, int i15, EnumC4884d month, int i16, long j11) {
        AbstractC6405j.m14278f(dayOfWeek, "dayOfWeek");
        AbstractC6405j.m14278f(month, "month");
        this.f23310a = i11;
        this.f23311b = i12;
        this.f23312c = i13;
        this.f23313d = dayOfWeek;
        this.f23314e = i14;
        this.f23315f = i15;
        this.f23316s = month;
        this.f23308H = i16;
        this.f23309L = j11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4882b other = (C4882b) obj;
        AbstractC6405j.m14278f(other, "other");
        long j11 = this.f23309L;
        long j12 = other.f23309L;
        if (j11 < j12) {
            return -1;
        }
        return j11 == j12 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4882b)) {
            return false;
        }
        C4882b c4882b = (C4882b) obj;
        return this.f23310a == c4882b.f23310a && this.f23311b == c4882b.f23311b && this.f23312c == c4882b.f23312c && this.f23313d == c4882b.f23313d && this.f23314e == c4882b.f23314e && this.f23315f == c4882b.f23315f && this.f23316s == c4882b.f23316s && this.f23308H == c4882b.f23308H && this.f23309L == c4882b.f23309L;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23309L) + AbstractC2834b.m8485b(this.f23308H, (this.f23316s.hashCode() + AbstractC2834b.m8485b(this.f23315f, AbstractC2834b.m8485b(this.f23314e, (this.f23313d.hashCode() + AbstractC2834b.m8485b(this.f23312c, AbstractC2834b.m8485b(this.f23311b, Integer.hashCode(this.f23310a) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.f23310a + ", minutes=" + this.f23311b + ", hours=" + this.f23312c + ", dayOfWeek=" + this.f23313d + ", dayOfMonth=" + this.f23314e + ", dayOfYear=" + this.f23315f + ", month=" + this.f23316s + ", year=" + this.f23308H + ", timestamp=" + this.f23309L + ')';
    }
}
