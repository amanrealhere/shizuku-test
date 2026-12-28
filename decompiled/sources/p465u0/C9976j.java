package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9629d;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C9976j extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9976j f40851c;

    static {
        int i11 = 0;
        f40851c = new C9976j(i11, i11, 3);
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        while (true) {
            int i11 = c9674r1.f39975v;
            if ((i11 < 0 && c9674r1.f39974u > 0) || i11 == 0) {
                break;
            }
            c9674r1.m18906D();
            int i12 = c9674r1.f39975v;
            if (C9629d.m18770k(c9674r1.m18929p(i12), c9674r1.f39955b)) {
                c0076d.m206M();
            }
            c9674r1.m18922i();
        }
        c9674r1.m18922i();
    }
}
