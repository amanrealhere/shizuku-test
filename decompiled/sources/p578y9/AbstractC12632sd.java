package p578y9;

import androidx.lifecycle.AbstractC0522b1;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.sd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12632sd {
    /* JADX INFO: renamed from: a */
    public static AbstractC0522b1 m22160a(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            AbstractC6405j.m14277e(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (AbstractC0522b1) objNewInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }
}
