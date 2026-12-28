package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C9988v extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9988v f40867c;

    static {
        int i11 = 1;
        f40867c = new C9988v(0, i11, i11);
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        ((ArrayList) c0138j0.f387d).add((Function0) c0371k.m1062e(0));
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        return i11 == 0 ? "effect" : super.mo19256c(i11);
    }
}
