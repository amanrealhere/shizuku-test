package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9625c;
import p450t0.C9668p1;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C9980n extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9980n f40859c = new C9980n(0, 2, 1);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        C9668p1 c9668p1 = (C9668p1) c0371k.m1062e(1);
        C9625c c9625c = (C9625c) c0371k.m1062e(0);
        c9674r1.m18918d();
        c9625c.getClass();
        c9674r1.m18933t(c9668p1, c9668p1.m18898e(c9625c));
        c9674r1.m18923j();
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        if (i11 == 0) {
            return SteNameEntity.KEY_ANCHOR;
        }
        return i11 == 1 ? "from" : super.mo19256c(i11);
    }
}
