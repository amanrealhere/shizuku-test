package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p467u2.C10004e;
import p467u2.C10006g;
import p467u2.C10008i;
import p467u2.C10012m;
import p467u2.C10013n;
import p494v2.C10651l;
import p494v2.C10652m;
import p578y9.AbstractC12511m0;

/* JADX INFO: renamed from: k2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6299m {

    /* JADX INFO: renamed from: a */
    public final int f27804a;

    /* JADX INFO: renamed from: b */
    public final int f27805b;

    /* JADX INFO: renamed from: c */
    public final long f27806c;

    /* JADX INFO: renamed from: d */
    public final C10012m f27807d;

    /* JADX INFO: renamed from: e */
    public final C6301o f27808e;

    /* JADX INFO: renamed from: f */
    public final C10004e f27809f;

    /* JADX INFO: renamed from: g */
    public final int f27810g;

    /* JADX INFO: renamed from: h */
    public final int f27811h;

    /* JADX INFO: renamed from: i */
    public final C10013n f27812i;

    public C6299m(int i11, int i12, long j11, C10012m c10012m, C6301o c6301o, C10004e c10004e, int i13, int i14, C10013n c10013n) {
        this.f27804a = i11;
        this.f27805b = i12;
        this.f27806c = j11;
        this.f27807d = c10012m;
        this.f27808e = c6301o;
        this.f27809f = c10004e;
        this.f27810g = i13;
        this.f27811h = i14;
        this.f27812i = c10013n;
        if (C10651l.m19979a(j11, C10651l.f42531c) || C10651l.m19981c(j11) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C10651l.m19981c(j11) + ')').toString());
    }

    /* JADX INFO: renamed from: a */
    public final C6299m m14133a(C6299m c6299m) {
        return c6299m == null ? this : AbstractC6300n.m14134a(this, c6299m.f27804a, c6299m.f27805b, c6299m.f27806c, c6299m.f27807d, c6299m.f27808e, c6299m.f27809f, c6299m.f27810g, c6299m.f27811h, c6299m.f27812i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6299m)) {
            return false;
        }
        C6299m c6299m = (C6299m) obj;
        return this.f27804a == c6299m.f27804a && this.f27805b == c6299m.f27805b && C10651l.m19979a(this.f27806c, c6299m.f27806c) && AbstractC6405j.m14274b(this.f27807d, c6299m.f27807d) && AbstractC6405j.m14274b(this.f27808e, c6299m.f27808e) && AbstractC6405j.m14274b(this.f27809f, c6299m.f27809f) && this.f27810g == c6299m.f27810g && this.f27811h == c6299m.f27811h && AbstractC6405j.m14274b(this.f27812i, c6299m.f27812i);
    }

    public final int hashCode() {
        int iM8485b = AbstractC2834b.m8485b(this.f27805b, Integer.hashCode(this.f27804a) * 31, 31);
        C10652m[] c10652mArr = C10651l.f42530b;
        int iM153e = AbstractC0073a.m153e(iM8485b, this.f27806c, 31);
        C10012m c10012m = this.f27807d;
        int iHashCode = (iM153e + (c10012m != null ? c10012m.hashCode() : 0)) * 31;
        C6301o c6301o = this.f27808e;
        int iHashCode2 = (iHashCode + (c6301o != null ? c6301o.hashCode() : 0)) * 31;
        C10004e c10004e = this.f27809f;
        int iM8485b2 = AbstractC2834b.m8485b(this.f27811h, AbstractC2834b.m8485b(this.f27810g, (iHashCode2 + (c10004e != null ? c10004e.hashCode() : 0)) * 31, 31), 31);
        C10013n c10013n = this.f27812i;
        return iM8485b2 + (c10013n != null ? c10013n.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ParagraphStyle(textAlign=");
        sb2.append((Object) C10006g.m19283a(this.f27804a));
        sb2.append(", textDirection=");
        sb2.append((Object) C10008i.m19284a(this.f27805b));
        sb2.append(", lineHeight=");
        sb2.append((Object) C10651l.m19982d(this.f27806c));
        sb2.append(", textIndent=");
        sb2.append(this.f27807d);
        sb2.append(", platformStyle=");
        sb2.append(this.f27808e);
        sb2.append(", lineHeightStyle=");
        sb2.append(this.f27809f);
        sb2.append(", lineBreak=");
        sb2.append((Object) AbstractC12511m0.m22027a(this.f27810g));
        sb2.append(", hyphens=");
        int i11 = this.f27811h;
        if (i11 == 1) {
            str = "Hyphens.None";
        } else if (i11 == 2) {
            str = "Hyphens.Auto";
        } else {
            str = i11 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", textMotion=");
        sb2.append(this.f27812i);
        sb2.append(')');
        return sb2.toString();
    }
}
