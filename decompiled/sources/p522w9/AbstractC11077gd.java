package p522w9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p267ks.C6431d;
import p355os.AbstractC7994r;

/* JADX INFO: renamed from: w9.gd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11077gd {
    /* JADX INFO: renamed from: a */
    public static final void m20389a(C6431d c6431d, String token) {
        AbstractC6405j.m14278f(token, "token");
        List list = AbstractC7994r.f33901a;
        String strConcat = "Bearer ".concat(token);
        if (strConcat != null) {
            c6431d.f28188c.m2697G0("Authorization", strConcat.toString());
        }
    }
}
