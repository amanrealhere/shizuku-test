package p545x9;

import p450t0.C9629d;
import p457t9.C9778s;
import p465u0.C9970d0;

/* JADX INFO: renamed from: x9.na */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11820na {

    /* JADX INFO: renamed from: a */
    public static C9778s f45410a;

    /* JADX INFO: renamed from: a */
    public static final void m21125a(C9970d0 c9970d0, int i11, int i12) {
        int i13 = 1 << i11;
        int i14 = c9970d0.f40844g;
        if ((i14 & i13) == 0) {
            c9970d0.f40844g = i13 | i14;
            c9970d0.f40840c[(c9970d0.f40841d - c9970d0.m19262f().f40835a) + i11] = i12;
        } else {
            C9629d.m18757O("Already pushed argument " + c9970d0.m19262f().mo19250b(i11));
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m21126b(C9970d0 c9970d0, int i11, Object obj) {
        int i12 = 1 << i11;
        int i13 = c9970d0.f40845h;
        if ((i13 & i12) == 0) {
            c9970d0.f40845h = i12 | i13;
            c9970d0.f40842e[(c9970d0.f40843f - c9970d0.m19262f().f40836b) + i11] = obj;
        } else {
            C9629d.m18757O("Already pushed argument " + c9970d0.m19262f().mo19256c(i11));
            throw null;
        }
    }
}
