package p578y9;

import androidx.fragment.app.C0468m0;

/* JADX INFO: renamed from: y9.nf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12544nf {
    /* JADX INFO: renamed from: a */
    public static Object m22072a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* JADX INFO: renamed from: b */
    public static C0468m0 m22073b(Object obj) {
        return new C0468m0(obj.getClass().getSimpleName());
    }
}
