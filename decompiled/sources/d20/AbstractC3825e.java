package d20;

import java.security.AccessController;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: renamed from: d20.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3825e {

    /* JADX INFO: renamed from: a */
    public static final Class[] f20315a = new Class[0];

    /* JADX INFO: renamed from: b */
    public static final Object[] f20316b = new Object[0];

    /* JADX INFO: renamed from: a */
    public static String m11180a(AlgorithmParameterSpec algorithmParameterSpec) {
        return (String) AccessController.doPrivileged(new C3824d(0, algorithmParameterSpec));
    }
}
