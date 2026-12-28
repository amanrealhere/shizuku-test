package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9629d;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C9987u extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9987u f40866c;

    static {
        int i11 = 0;
        f40866c = new C9987u(i11, i11, 3);
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        if (c9674r1.f39967n != 0) {
            C9629d.m18778s("Cannot reset when inserting");
            throw null;
        }
        c9674r1.m18939z();
        c9674r1.f39973t = 0;
        c9674r1.f39974u = c9674r1.m18926m() - c9674r1.f39961h;
        c9674r1.f39962i = 0;
        c9674r1.f39963j = 0;
        c9674r1.f39968o = 0;
    }
}
