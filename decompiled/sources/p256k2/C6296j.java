package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import f10.C4522a;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: k2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6296j {

    /* JADX INFO: renamed from: a */
    public final C4522a f27794a;

    /* JADX INFO: renamed from: b */
    public final int f27795b;

    /* JADX INFO: renamed from: c */
    public final int f27796c;

    /* JADX INFO: renamed from: d */
    public final int f27797d;

    /* JADX INFO: renamed from: e */
    public final int f27798e;

    /* JADX INFO: renamed from: f */
    public final float f27799f;

    /* JADX INFO: renamed from: g */
    public final float f27800g;

    public C6296j(C4522a c4522a, int i11, int i12, int i13, int i14, float f11, float f12) {
        this.f27794a = c4522a;
        this.f27795b = i11;
        this.f27796c = i12;
        this.f27797d = i13;
        this.f27798e = i14;
        this.f27799f = f11;
        this.f27800g = f12;
    }

    /* JADX INFO: renamed from: a */
    public final int m14132a(int i11) {
        int i12 = this.f27796c;
        int i13 = this.f27795b;
        return AbstractC11346v1.m20596c(i11, i13, i12) - i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6296j)) {
            return false;
        }
        C6296j c6296j = (C6296j) obj;
        return this.f27794a.equals(c6296j.f27794a) && this.f27795b == c6296j.f27795b && this.f27796c == c6296j.f27796c && this.f27797d == c6296j.f27797d && this.f27798e == c6296j.f27798e && Float.compare(this.f27799f, c6296j.f27799f) == 0 && Float.compare(this.f27800g, c6296j.f27800g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f27800g) + AbstractC0073a.m149a(this.f27799f, AbstractC2834b.m8485b(this.f27798e, AbstractC2834b.m8485b(this.f27797d, AbstractC2834b.m8485b(this.f27796c, AbstractC2834b.m8485b(this.f27795b, this.f27794a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f27794a);
        sb2.append(", startIndex=");
        sb2.append(this.f27795b);
        sb2.append(", endIndex=");
        sb2.append(this.f27796c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f27797d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f27798e);
        sb2.append(", top=");
        sb2.append(this.f27799f);
        sb2.append(", bottom=");
        return AbstractC0073a.m165q(sb2, this.f27800g, ')');
    }
}
