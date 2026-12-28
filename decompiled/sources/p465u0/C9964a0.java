package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9964a0 extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9964a0 f40819c = new C9964a0(1, 0, 2);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        int iM1060d = c0371k.m1060d(0);
        for (int i11 = 0; i11 < iM1060d; i11++) {
            c0076d.m206M();
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: b */
    public final String mo19250b(int i11) {
        return i11 == 0 ? SuggestionConst.KEY_PARAM_COUNT : super.mo19250b(i11);
    }
}
