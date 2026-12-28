package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import p004a3.C0076d;
import p008a7.C0138j0;
import p042c2.C1433h0;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C9983q extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9983q f40862c = new C9983q(3, 0, 2);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) throws NoSuchMethodException, ClassNotFoundException {
        ((C1433h0) c0076d.f180d).m3154I(c0371k.m1060d(0), c0371k.m1060d(1), c0371k.m1060d(2));
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: b */
    public final String mo19250b(int i11) {
        if (i11 == 0) {
            return "from";
        }
        if (i11 == 1) {
            return "to";
        }
        return i11 == 2 ? SuggestionConst.KEY_PARAM_COUNT : super.mo19250b(i11);
    }
}
