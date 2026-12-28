package p603z3;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: z3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12986d {

    /* JADX INFO: renamed from: b */
    public static final C12986d f47996b = new C12986d(new C12987e(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a */
    public final C12987e f47997a;

    public C12986d(C12987e c12987e) {
        this.f47997a = c12987e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12986d) {
            return this.f47997a.equals(((C12986d) obj).f47997a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47997a.f47998a.hashCode();
    }

    public final String toString() {
        return this.f47997a.f47998a.toString();
    }
}
