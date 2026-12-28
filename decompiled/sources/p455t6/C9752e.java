package p455t6;

import android.app.Activity;
import androidx.fragment.app.AbstractActivityC0464l0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p520w6.C10934b;
import r50.C8881p0;

/* JADX INFO: renamed from: t6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9752e {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f40115a;

    public /* synthetic */ C9752e(ClassLoader classLoader) {
        this.f40115a = classLoader;
    }

    /* JADX INFO: renamed from: a */
    public C9751d m19000a(Object obj, KClass clazz, AbstractActivityC0464l0 abstractActivityC0464l0, C10934b c10934b) throws IllegalAccessException, InvocationTargetException {
        AbstractC6405j.m14278f(clazz, "clazz");
        C8881p0 c8881p0 = new C8881p0(clazz, c10934b);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f40115a, new Class[]{m19001b()}, c8881p0);
        AbstractC6405j.m14277e(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, m19001b()).invoke(obj, abstractActivityC0464l0, objNewProxyInstance);
        return new C9751d(obj.getClass().getMethod("removeWindowLayoutInfoListener", m19001b()), obj, objNewProxyInstance);
    }

    /* JADX INFO: renamed from: b */
    public Class m19001b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f40115a.loadClass("java.util.function.Consumer");
        AbstractC6405j.m14277e(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
