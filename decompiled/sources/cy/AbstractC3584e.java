package cy;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: cy.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3584e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f19416a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objM20541a;
        try {
            objM20541a = new C3583d(m10802a(Looper.getMainLooper()));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m10802a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
