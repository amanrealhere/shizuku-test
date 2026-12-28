package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import java.util.ArrayList;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9625c;
import p450t0.C9629d;
import p450t0.C9659m1;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9971e extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9971e f40846c = new C9971e(0, 2, 1);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        C9625c c9625c = (C9625c) c0371k.m1062e(0);
        Object objM1062e = c0371k.m1062e(1);
        if (objM1062e instanceof C9659m1) {
            ((ArrayList) c0138j0.f390g).add(((C9659m1) objM1062e).f39867a);
        }
        if (c9674r1.f39967n != 0) {
            C9629d.m18778s("Can only append a slot if not current inserting");
            throw null;
        }
        int i11 = c9674r1.f39962i;
        int i12 = c9674r1.f39963j;
        int iM18917c = c9674r1.m18917c(c9625c);
        int iM18920f = c9674r1.m18920f(c9674r1.m18929p(iM18917c + 1), c9674r1.f39955b);
        c9674r1.f39962i = iM18920f;
        c9674r1.f39963j = iM18920f;
        c9674r1.m18932s(1, iM18917c);
        if (i11 >= iM18920f) {
            i11++;
            i12++;
        }
        c9674r1.f39956c[iM18920f] = objM1062e;
        c9674r1.f39962i = i11;
        c9674r1.f39963j = i12;
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        if (i11 == 0) {
            return SteNameEntity.KEY_ANCHOR;
        }
        return i11 == 1 ? "value" : super.mo19256c(i11);
    }
}
