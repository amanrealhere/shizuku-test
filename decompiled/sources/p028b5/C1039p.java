package p028b5;

import a10.C0009b;
import android.net.Uri;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1039p {

    /* JADX INFO: renamed from: b */
    public static final String f4634b;

    /* JADX INFO: renamed from: a */
    public final Uri f4635a;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4634b = Integer.toString(0, 36);
    }

    public C1039p(C0009b c0009b) {
        this.f4635a = (Uri) c0009b.f33b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1039p) || !this.f4635a.equals(((C1039p) obj).f4635a)) {
            return false;
        }
        int i11 = AbstractC3933g.f20530a;
        return true;
    }

    public final int hashCode() {
        return this.f4635a.hashCode() * 31;
    }
}
