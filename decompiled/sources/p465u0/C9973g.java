package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9973g extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9973g f40848c = new C9973g(0, 1, 1);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        for (Object obj : (Object[]) c0371k.m1062e(0)) {
            c0076d.m220n(obj);
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        return i11 == 0 ? "nodes" : super.mo19256c(i11);
    }
}
