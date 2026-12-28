package p564xv;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10473f;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: xv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12111e extends AbstractC12126s {

    /* JADX INFO: renamed from: a */
    public final Annotation f46045a;

    public C12111e(Annotation annotation) {
        AbstractC6405j.m14278f(annotation, "annotation");
        this.f46045a = annotation;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m21546b() throws IllegalAccessException, InvocationTargetException {
        Object c12123p;
        Annotation annotation = this.f46045a;
        Method[] declaredMethods = AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation)).getDeclaredMethods();
        AbstractC6405j.m14277e(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            AbstractC6405j.m14277e(objInvoke, "invoke(...)");
            C10473f c10473fM19773e = C10473f.m19773e(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = AbstractC12109d.f46037a;
            if (Enum.class.isAssignableFrom(cls)) {
                c12123p = new C12127t(c10473fM19773e, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                c12123p = new C12114g(c10473fM19773e, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                c12123p = new C12115h(c10473fM19773e, (Object[]) objInvoke);
            } else {
                c12123p = objInvoke instanceof Class ? new C12123p(c10473fM19773e, (Class) objInvoke) : new C12129v(c10473fM19773e, objInvoke);
            }
            arrayList.add(c12123p);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12111e) {
            return this.f46045a == ((C12111e) obj).f46045a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f46045a);
    }

    public final String toString() {
        return C12111e.class.getName() + ": " + this.f46045a;
    }
}
