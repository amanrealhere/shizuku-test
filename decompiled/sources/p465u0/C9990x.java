package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9659m1;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C9990x extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9990x f40869c = new C9990x(1, 0, 2);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        int iM1060d = c0371k.m1060d(0);
        int iM18928o = c9674r1.m18928o();
        int i11 = c9674r1.f39975v;
        int iM18907E = c9674r1.m18907E(c9674r1.m18929p(i11), c9674r1.f39955b);
        int iM18920f = c9674r1.m18920f(c9674r1.m18929p(i11 + 1), c9674r1.f39955b);
        for (int iMax = Math.max(iM18907E, iM18920f - iM1060d); iMax < iM18920f; iMax++) {
            Object obj = c9674r1.f39956c[c9674r1.m18921g(iMax)];
            if (obj instanceof C9659m1) {
                c0138j0.m367i(((C9659m1) obj).f39867a, iM18928o - iMax, -1, -1);
            } else if (obj instanceof C9641g1) {
                ((C9641g1) obj).m18792d();
            }
        }
        C9629d.m18753K(iM1060d > 0);
        int i12 = c9674r1.f39975v;
        int iM18907E2 = c9674r1.m18907E(c9674r1.m18929p(i12), c9674r1.f39955b);
        int iM18920f2 = c9674r1.m18920f(c9674r1.m18929p(i12 + 1), c9674r1.f39955b) - iM1060d;
        C9629d.m18753K(iM18920f2 >= iM18907E2);
        c9674r1.m18905C(iM18920f2, iM1060d, i12);
        int i13 = c9674r1.f39962i;
        if (i13 >= iM18907E2) {
            c9674r1.f39962i = i13 - iM1060d;
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: b */
    public final String mo19250b(int i11) {
        return i11 == 0 ? SuggestionConst.KEY_PARAM_COUNT : super.mo19250b(i11);
    }
}
