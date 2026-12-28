package lv;

import at.C0776a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11133jd;
import p522w9.AbstractC11396xf;

/* JADX INFO: renamed from: lv.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6884b1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29873a;

    /* JADX INFO: renamed from: b */
    public final C6892d1 f29874b;

    public /* synthetic */ C6884b1(C6892d1 c6892d1, int i11) {
        this.f29873a = i11;
        this.f29874b = c6892d1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws C0776a {
        switch (this.f29873a) {
            case 0:
                return new C6888c1(this.f29874b);
            default:
                C6892d1 c6892d1 = this.f29874b;
                Object objM15107u = c6892d1.m15107u();
                try {
                    Object obj = AbstractC6939q1.f29974Z;
                    Object objM20667a = c6892d1.mo15101t() ? AbstractC11396xf.m20667a(c6892d1.f29978Q, c6892d1.mo15100q()) : null;
                    if (objM20667a == obj) {
                        objM20667a = null;
                    }
                    c6892d1.mo15101t();
                    AccessibleObject accessibleObject = objM15107u != null ? (AccessibleObject) objM15107u : null;
                    if (accessibleObject != null) {
                        accessibleObject.setAccessible(AbstractC11133jd.m20430a(c6892d1));
                    }
                    if (objM15107u == null) {
                        return null;
                    }
                    if (objM15107u instanceof Field) {
                        return ((Field) objM15107u).get(objM20667a);
                    }
                    if (!(objM15107u instanceof Method)) {
                        throw new AssertionError("delegate field/method " + objM15107u + " neither field nor method");
                    }
                    int length = ((Method) objM15107u).getParameterTypes().length;
                    if (length == 0) {
                        return ((Method) objM15107u).invoke(null, null);
                    }
                    if (length == 1) {
                        Method method = (Method) objM15107u;
                        if (objM20667a == null) {
                            Class<?> cls = ((Method) objM15107u).getParameterTypes()[0];
                            AbstractC6405j.m14277e(cls, "get(...)");
                            objM20667a = AbstractC6917j2.m15089e(cls);
                        }
                        return method.invoke(null, objM20667a);
                    }
                    if (length == 2) {
                        Method method2 = (Method) objM15107u;
                        Class<?> cls2 = ((Method) objM15107u).getParameterTypes()[1];
                        AbstractC6405j.m14277e(cls2, "get(...)");
                        return method2.invoke(null, objM20667a, AbstractC6917j2.m15089e(cls2));
                    }
                    throw new AssertionError("delegate method " + objM15107u + " should take 0, 1, or 2 parameters");
                } catch (IllegalAccessException e2) {
                    throw new C0776a("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e2);
                }
        }
    }
}
