package p303m5;

import android.text.TextUtils;
import androidx.preference.Preference;

/* JADX INFO: renamed from: m5.y */
/* JADX INFO: loaded from: classes.dex */
public final class C7194y {

    /* JADX INFO: renamed from: a */
    public final int f30546a;

    /* JADX INFO: renamed from: b */
    public final int f30547b;

    /* JADX INFO: renamed from: c */
    public final boolean f30548c;

    /* JADX INFO: renamed from: d */
    public final String f30549d;

    public C7194y(Preference preference) {
        this.f30549d = preference.getClass().getName();
        this.f30546a = preference.f2589y2;
        this.f30547b = preference.f2590z2;
        this.f30548c = preference.f2541A2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7194y)) {
            return false;
        }
        C7194y c7194y = (C7194y) obj;
        return this.f30546a == c7194y.f30546a && this.f30547b == c7194y.f30547b && TextUtils.equals(this.f30549d, c7194y.f30549d) && this.f30548c == c7194y.f30548c && TextUtils.equals(null, null);
    }

    public final int hashCode() {
        return this.f30549d.hashCode() + ((((527 + this.f30546a) * 31) + this.f30547b) * 31);
    }
}
