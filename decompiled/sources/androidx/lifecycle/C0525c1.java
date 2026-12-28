package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.AbstractC6405j;
import p509vt.C10806c;
import p541x4.C11613c;
import p578y9.AbstractC12632sd;

/* JADX INFO: renamed from: androidx.lifecycle.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0525c1 extends C0531e1 {

    /* JADX INFO: renamed from: c */
    public static C0525c1 f2124c;

    /* JADX INFO: renamed from: d */
    public static final C10806c f2125d = new C10806c((byte) 0, 1);

    /* JADX INFO: renamed from: b */
    public final Application f2126b;

    public C0525c1(Application application) {
        this.f2126b = application;
    }

    @Override // androidx.lifecycle.C0531e1, androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: a */
    public final AbstractC0522b1 mo1337a(Class cls) {
        Application application = this.f2126b;
        if (application != null) {
            return m1492d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.C0531e1, androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: c */
    public final AbstractC0522b1 mo1491c(Class cls, C11613c c11613c) {
        if (this.f2126b != null) {
            return mo1337a(cls);
        }
        Application application = (Application) c11613c.f44981a.get(f2125d);
        if (application != null) {
            return m1492d(cls, application);
        }
        if (AbstractC0517a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return AbstractC12632sd.m22160a(cls);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0522b1 m1492d(Class cls, Application application) {
        if (!AbstractC0517a.class.isAssignableFrom(cls)) {
            return AbstractC12632sd.m22160a(cls);
        }
        try {
            AbstractC0522b1 abstractC0522b1 = (AbstractC0522b1) cls.getConstructor(Application.class).newInstance(application);
            AbstractC6405j.m14277e(abstractC0522b1, "{\n                try {\n…          }\n            }");
            return abstractC0522b1;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException("Cannot create an instance of " + cls, e13);
        }
    }
}
