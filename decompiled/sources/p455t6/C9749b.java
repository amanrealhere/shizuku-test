package p455t6;

import android.graphics.Rect;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: t6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9749b {

    /* JADX INFO: renamed from: a */
    public final int f40107a;

    /* JADX INFO: renamed from: b */
    public final int f40108b;

    /* JADX INFO: renamed from: c */
    public final int f40109c;

    /* JADX INFO: renamed from: d */
    public final int f40110d;

    public C9749b(Rect rect) {
        int i11 = rect.left;
        int i12 = rect.top;
        int i13 = rect.right;
        int i14 = rect.bottom;
        this.f40107a = i11;
        this.f40108b = i12;
        this.f40109c = i13;
        this.f40110d = i14;
        if (i11 > i13) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i13, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i12 > i14) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i12, i14, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C9749b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C9749b c9749b = (C9749b) obj;
        return this.f40107a == c9749b.f40107a && this.f40108b == c9749b.f40108b && this.f40109c == c9749b.f40109c && this.f40110d == c9749b.f40110d;
    }

    public final int hashCode() {
        return (((((this.f40107a * 31) + this.f40108b) * 31) + this.f40109c) * 31) + this.f40110d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C9749b.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f40107a);
        sb2.append(',');
        sb2.append(this.f40108b);
        sb2.append(',');
        sb2.append(this.f40109c);
        sb2.append(',');
        return AbstractC6317a.m14169m(sb2, this.f40110d, "] }");
    }
}
