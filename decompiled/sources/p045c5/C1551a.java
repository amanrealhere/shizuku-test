package p045c5;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: c5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1551a {

    /* JADX INFO: renamed from: A */
    public static final String f6315A;

    /* JADX INFO: renamed from: B */
    public static final String f6316B;

    /* JADX INFO: renamed from: C */
    public static final String f6317C;

    /* JADX INFO: renamed from: D */
    public static final String f6318D;

    /* JADX INFO: renamed from: E */
    public static final String f6319E;

    /* JADX INFO: renamed from: F */
    public static final String f6320F;

    /* JADX INFO: renamed from: G */
    public static final String f6321G;

    /* JADX INFO: renamed from: H */
    public static final String f6322H;

    /* JADX INFO: renamed from: I */
    public static final String f6323I;

    /* JADX INFO: renamed from: J */
    public static final String f6324J;

    /* JADX INFO: renamed from: r */
    public static final String f6325r;

    /* JADX INFO: renamed from: s */
    public static final String f6326s;

    /* JADX INFO: renamed from: t */
    public static final String f6327t;

    /* JADX INFO: renamed from: u */
    public static final String f6328u;

    /* JADX INFO: renamed from: v */
    public static final String f6329v;

    /* JADX INFO: renamed from: w */
    public static final String f6330w;

    /* JADX INFO: renamed from: x */
    public static final String f6331x;

    /* JADX INFO: renamed from: y */
    public static final String f6332y;

    /* JADX INFO: renamed from: z */
    public static final String f6333z;

    /* JADX INFO: renamed from: a */
    public final CharSequence f6334a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f6335b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f6336c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f6337d;

    /* JADX INFO: renamed from: e */
    public final float f6338e;

    /* JADX INFO: renamed from: f */
    public final int f6339f;

    /* JADX INFO: renamed from: g */
    public final int f6340g;

    /* JADX INFO: renamed from: h */
    public final float f6341h;

    /* JADX INFO: renamed from: i */
    public final int f6342i;

    /* JADX INFO: renamed from: j */
    public final float f6343j;

    /* JADX INFO: renamed from: k */
    public final float f6344k;

    /* JADX INFO: renamed from: l */
    public final boolean f6345l;

    /* JADX INFO: renamed from: m */
    public final int f6346m;

    /* JADX INFO: renamed from: n */
    public final int f6347n;

    /* JADX INFO: renamed from: o */
    public final float f6348o;

    /* JADX INFO: renamed from: p */
    public final int f6349p;

    /* JADX INFO: renamed from: q */
    public final float f6350q;

    static {
        new C1551a("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        int i11 = AbstractC3933g.f20530a;
        f6325r = Integer.toString(0, 36);
        f6326s = Integer.toString(17, 36);
        f6327t = Integer.toString(1, 36);
        f6328u = Integer.toString(2, 36);
        f6329v = Integer.toString(3, 36);
        f6330w = Integer.toString(18, 36);
        f6331x = Integer.toString(4, 36);
        f6332y = Integer.toString(5, 36);
        f6333z = Integer.toString(6, 36);
        f6315A = Integer.toString(7, 36);
        f6316B = Integer.toString(8, 36);
        f6317C = Integer.toString(9, 36);
        f6318D = Integer.toString(10, 36);
        f6319E = Integer.toString(11, 36);
        f6320F = Integer.toString(12, 36);
        f6321G = Integer.toString(13, 36);
        f6322H = Integer.toString(14, 36);
        f6323I = Integer.toString(15, 36);
        f6324J = Integer.toString(16, 36);
    }

    public C1551a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f11, int i11, int i12, float f12, int i13, int i14, float f13, float f14, float f15, boolean z9, int i15, int i16, float f16) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            AbstractC3927a.m11352c(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f6334a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f6334a = charSequence.toString();
        } else {
            this.f6334a = null;
        }
        this.f6335b = alignment;
        this.f6336c = alignment2;
        this.f6337d = bitmap;
        this.f6338e = f11;
        this.f6339f = i11;
        this.f6340g = i12;
        this.f6341h = f12;
        this.f6342i = i13;
        this.f6343j = f14;
        this.f6344k = f15;
        this.f6345l = z9;
        this.f6346m = i15;
        this.f6347n = i14;
        this.f6348o = f13;
        this.f6349p = i16;
        this.f6350q = f16;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        if (this == obj) {
            return true;
        }
        if (obj != null && C1551a.class == obj.getClass()) {
            C1551a c1551a = (C1551a) obj;
            Bitmap bitmap2 = c1551a.f6337d;
            if (TextUtils.equals(this.f6334a, c1551a.f6334a) && this.f6335b == c1551a.f6335b && this.f6336c == c1551a.f6336c && ((bitmap = this.f6337d) != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) && this.f6338e == c1551a.f6338e && this.f6339f == c1551a.f6339f && this.f6340g == c1551a.f6340g && this.f6341h == c1551a.f6341h && this.f6342i == c1551a.f6342i && this.f6343j == c1551a.f6343j && this.f6344k == c1551a.f6344k && this.f6345l == c1551a.f6345l && this.f6346m == c1551a.f6346m && this.f6347n == c1551a.f6347n && this.f6348o == c1551a.f6348o && this.f6349p == c1551a.f6349p && this.f6350q == c1551a.f6350q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f6334a, this.f6335b, this.f6336c, this.f6337d, Float.valueOf(this.f6338e), Integer.valueOf(this.f6339f), Integer.valueOf(this.f6340g), Float.valueOf(this.f6341h), Integer.valueOf(this.f6342i), Float.valueOf(this.f6343j), Float.valueOf(this.f6344k), Boolean.valueOf(this.f6345l), Integer.valueOf(this.f6346m), Integer.valueOf(this.f6347n), Float.valueOf(this.f6348o), Integer.valueOf(this.f6349p), Float.valueOf(this.f6350q));
    }
}
