package p564xv;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6970d;
import p578y9.AbstractC12470jd;

/* JADX INFO: renamed from: xv.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12104a0 extends AbstractC12130w {

    /* JADX INFO: renamed from: a */
    public final Object f46028a;

    public C12104a0(Object recordComponent) {
        AbstractC6405j.m14278f(recordComponent, "recordComponent");
        this.f46028a = recordComponent;
    }

    @Override // p564xv.AbstractC12130w
    /* JADX INFO: renamed from: b */
    public final Member mo21539b() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f46028a;
        AbstractC6405j.m14278f(recordComponent, "recordComponent");
        C12103a c12103a = AbstractC12470jd.f46771a;
        Method method = null;
        if (c12103a == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                c12103a = new C12103a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c12103a = new C12103a(null, null);
            }
            AbstractC12470jd.f46771a = c12103a;
        }
        Method method2 = c12103a.f46027b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, null);
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC6970d m21540f() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f46028a;
        AbstractC6405j.m14278f(recordComponent, "recordComponent");
        C12103a c12103a = AbstractC12470jd.f46771a;
        Class cls = null;
        if (c12103a == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                c12103a = new C12103a(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c12103a = new C12103a(null, null);
            }
            AbstractC12470jd.f46771a = c12103a;
        }
        Method method = c12103a.f46026a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, null);
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new C12124q(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
