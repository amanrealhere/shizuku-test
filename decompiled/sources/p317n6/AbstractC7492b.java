package p317n6;

import android.os.Parcel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p600z.C12935e;

/* JADX INFO: renamed from: n6.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7492b {

    /* JADX INFO: renamed from: a */
    public final C12935e f31337a;

    /* JADX INFO: renamed from: b */
    public final C12935e f31338b;

    /* JADX INFO: renamed from: c */
    public final C12935e f31339c;

    public AbstractC7492b(C12935e c12935e, C12935e c12935e2, C12935e c12935e3) {
        this.f31337a = c12935e;
        this.f31338b = c12935e2;
        this.f31339c = c12935e3;
    }

    /* JADX INFO: renamed from: a */
    public abstract C7493c mo16035a();

    /* JADX INFO: renamed from: b */
    public final Class m16036b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C12935e c12935e = this.f31339c;
        Class cls2 = (Class) c12935e.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c12935e.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m16037c(String str) throws NoSuchMethodException {
        C12935e c12935e = this.f31337a;
        Method method = (Method) c12935e.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC7492b.class.getClassLoader()).getDeclaredMethod("read", AbstractC7492b.class);
        c12935e.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m16038d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C12935e c12935e = this.f31338b;
        Method method = (Method) c12935e.get(name);
        if (method != null) {
            return method;
        }
        Class clsM16036b = m16036b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM16036b.getDeclaredMethod("write", cls, AbstractC7492b.class);
        c12935e.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo16039e(int i11);

    /* JADX INFO: renamed from: f */
    public final int m16040f(int i11, int i12) {
        return !mo16039e(i12) ? i11 : ((C7493c) this).f31341e.readInt();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC7494d m16041g() {
        String string = ((C7493c) this).f31341e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (InterfaceC7494d) m16037c(string).invoke(null, mo16035a());
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo16042h(int i11);

    /* JADX INFO: renamed from: i */
    public final void m16043i(int i11, int i12) {
        mo16042h(i12);
        ((C7493c) this).f31341e.writeInt(i11);
    }

    /* JADX INFO: renamed from: j */
    public final void m16044j(InterfaceC7494d interfaceC7494d) {
        if (interfaceC7494d == null) {
            ((C7493c) this).f31341e.writeString(null);
            return;
        }
        try {
            ((C7493c) this).f31341e.writeString(m16036b(interfaceC7494d.getClass()).getName());
            C7493c c7493cMo16035a = mo16035a();
            try {
                m16038d(interfaceC7494d.getClass()).invoke(null, interfaceC7494d, c7493cMo16035a);
                Parcel parcel = c7493cMo16035a.f31341e;
                int i11 = c7493cMo16035a.f31345i;
                if (i11 >= 0) {
                    int i12 = c7493cMo16035a.f31340d.get(i11);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i12);
                    parcel.writeInt(iDataPosition - i12);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
            } catch (InvocationTargetException e13) {
                if (!(e13.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
                }
                throw ((RuntimeException) e13.getCause());
            }
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException(interfaceC7494d.getClass().getSimpleName().concat(" does not have a Parcelizer"), e14);
        }
    }
}
