package p578y9;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: y9.wd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12704wd {
    /* JADX INFO: renamed from: a */
    public static boolean m22213a(Method method, KClass clazz) {
        AbstractC6405j.m14278f(clazz, "clazz");
        return method.getReturnType().equals(AbstractC12670uf.m22192b(clazz));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m22214b(String str, Function0 function0) {
        try {
            boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }
}
