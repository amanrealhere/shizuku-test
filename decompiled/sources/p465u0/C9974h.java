package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import kotlin.jvm.functions.Function1;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9674r1;
import p450t0.InterfaceC9666p;

/* JADX INFO: renamed from: u0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9974h extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9974h f40849c = new C9974h(0, 2, 1);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        ((Function1) c0371k.m1062e(0)).invoke((InterfaceC9666p) c0371k.m1062e(1));
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        if (i11 == 0) {
            return SteNameEntity.KEY_ANCHOR;
        }
        return i11 == 1 ? "composition" : super.mo19256c(i11);
    }
}
