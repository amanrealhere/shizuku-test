package p119ed;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p474u9.AbstractC10195m7;

/* JADX INFO: renamed from: ed.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4226b extends AbstractC10195m7 {

    /* JADX INFO: renamed from: a */
    public final Method f21353a = Class.class.getMethod("isRecord", null);

    /* JADX INFO: renamed from: b */
    public final Method f21354b = Class.class.getMethod("getRecordComponents", null);

    /* JADX INFO: renamed from: c */
    public final Method f21355c;

    /* JADX INFO: renamed from: d */
    public final Method f21356d;

    public C4226b() throws ClassNotFoundException {
        Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
        this.f21355c = cls.getMethod("getName", null);
        this.f21356d = cls.getMethod("getType", null);
    }

    @Override // p474u9.AbstractC10195m7
    /* JADX INFO: renamed from: a */
    public final Method mo11696a(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e2) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e2);
        }
    }

    @Override // p474u9.AbstractC10195m7
    /* JADX INFO: renamed from: b */
    public final Constructor mo11697b(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f21354b.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i11 = 0; i11 < objArr.length; i11++) {
                clsArr[i11] = (Class) this.f21356d.invoke(objArr[i11], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e2) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e2);
        }
    }

    @Override // p474u9.AbstractC10195m7
    /* JADX INFO: renamed from: c */
    public final String[] mo11698c(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f21354b.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i11 = 0; i11 < objArr.length; i11++) {
                strArr[i11] = (String) this.f21355c.invoke(objArr[i11], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e2) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e2);
        }
    }

    @Override // p474u9.AbstractC10195m7
    /* JADX INFO: renamed from: d */
    public final boolean mo11699d(Class cls) {
        try {
            return ((Boolean) this.f21353a.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e2) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e2);
        }
    }
}
