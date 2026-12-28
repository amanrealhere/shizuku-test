package p519w4;

import androidx.lifecycle.LifecycleOwner;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.InterfaceC6854c;
import p450t0.AbstractC9635e1;
import p450t0.C9620a2;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: w4.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10929b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC9635e1 f43552a;

    static {
        Object objM20541a;
        try {
            ClassLoader classLoader = LifecycleOwner.class.getClassLoader();
            AbstractC6405j.m14275c(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC9635e1) {
                        objM20541a = (AbstractC9635e1) objInvoke;
                        break;
                    }
                } else if (!(annotations[i11] instanceof InterfaceC6854c)) {
                    i11++;
                }
                objM20541a = null;
                break;
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        AbstractC9635e1 c9620a2 = (AbstractC9635e1) (objM20541a instanceof C6864m ? null : objM20541a);
        if (c9620a2 == null) {
            c9620a2 = new C9620a2(C10928a.f43551b);
        }
        f43552a = c9620a2;
    }
}
