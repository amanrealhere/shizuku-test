package p028b5;

import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;
import p004a3.C0076d;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1057y {

    /* JADX INFO: renamed from: d */
    public static final C1057y f4783d = new C1057y(new C0076d(2, false));

    /* JADX INFO: renamed from: e */
    public static final String f4784e;

    /* JADX INFO: renamed from: f */
    public static final String f4785f;

    /* JADX INFO: renamed from: g */
    public static final String f4786g;

    /* JADX INFO: renamed from: a */
    public final Uri f4787a;

    /* JADX INFO: renamed from: b */
    public final String f4788b;

    /* JADX INFO: renamed from: c */
    public final Bundle f4789c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4784e = Integer.toString(0, 36);
        f4785f = Integer.toString(1, 36);
        f4786g = Integer.toString(2, 36);
    }

    public C1057y(C0076d c0076d) {
        this.f4787a = (Uri) c0076d.f178b;
        this.f4788b = (String) c0076d.f179c;
        this.f4789c = (Bundle) c0076d.f180d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1057y)) {
            return false;
        }
        C1057y c1057y = (C1057y) obj;
        Uri uri = c1057y.f4787a;
        int i11 = AbstractC3933g.f20530a;
        if (Objects.equals(this.f4787a, uri) && Objects.equals(this.f4788b, c1057y.f4788b)) {
            if ((this.f4789c == null) == (c1057y.f4789c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.f4787a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.f4788b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f4789c != null ? 1 : 0);
    }
}
