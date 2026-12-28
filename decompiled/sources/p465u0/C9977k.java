package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9625c;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9977k extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9977k f40852c;

    static {
        int i11 = 1;
        f40852c = new C9977k(0, i11, i11);
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        C9625c c9625c = (C9625c) c0371k.m1062e(0);
        c9625c.getClass();
        c9674r1.m18924k(c9674r1.m18917c(c9625c));
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        return i11 == 0 ? SteNameEntity.KEY_ANCHOR : super.mo19256c(i11);
    }
}
