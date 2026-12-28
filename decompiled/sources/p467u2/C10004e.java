package p467u2;

/* JADX INFO: renamed from: u2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10004e {

    /* JADX INFO: renamed from: c */
    public static final C10004e f40937c = new C10004e(AbstractC10003d.f40935b, 17);

    /* JADX INFO: renamed from: a */
    public final float f40938a;

    /* JADX INFO: renamed from: b */
    public final int f40939b;

    public C10004e(float f11, int i11) {
        this.f40938a = f11;
        this.f40939b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10004e)) {
            return false;
        }
        C10004e c10004e = (C10004e) obj;
        float f11 = c10004e.f40938a;
        float f12 = AbstractC10003d.f40934a;
        return Float.compare(this.f40938a, f11) == 0 && this.f40939b == c10004e.f40939b;
    }

    public final int hashCode() {
        float f11 = AbstractC10003d.f40934a;
        return Integer.hashCode(this.f40939b) + (Float.hashCode(this.f40938a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        float f11 = this.f40938a;
        if (f11 == 0.0f) {
            float f12 = AbstractC10003d.f40934a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f11 == AbstractC10003d.f40934a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f11 == AbstractC10003d.f40935b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f11 == AbstractC10003d.f40936c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f11 + ')';
        }
        sb2.append((Object) str);
        sb2.append(", trim=");
        int i11 = this.f40939b;
        if (i11 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i11 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i11 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i11 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb2.append((Object) str2);
        sb2.append(')');
        return sb2.toString();
    }
}
