package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: androidx.lifecycle.z0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0576z0 {

    /* JADX INFO: renamed from: a */
    public static final List f2231a = AbstractC7333p.m15780j(Application.class, SavedStateHandle.class);

    /* JADX INFO: renamed from: b */
    public static final List f2232b = AbstractC7333p.m15779i(SavedStateHandle.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m1536a(Class cls, List signature) {
        AbstractC6405j.m14278f(signature, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC6405j.m14277e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC6405j.m14277e(parameterTypes, "constructor.parameterTypes");
            List listM15681O = AbstractC7329l.m15681O(parameterTypes);
            if (signature.equals(listM15681O)) {
                return constructor;
            }
            if (signature.size() == listM15681O.size() && listM15681O.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0522b1 m1537b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC0522b1) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Failed to access " + cls, e2);
        } catch (InstantiationException e11) {
            throw new RuntimeException(AbstractC0073a.m161m("A ", cls, " cannot be instantiated."), e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e12.getCause());
        }
    }
}
