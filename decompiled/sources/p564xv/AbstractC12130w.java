package p564xv;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import o00.AbstractC7729g0;
import p294lw.InterfaceC6968b;
import p294lw.InterfaceC6969c;
import p432rv.C9183a1;
import p432rv.C9192d1;
import p489uw.AbstractC10475h;
import p489uw.C10470c;
import p489uw.C10473f;
import p510vv.C10808a;
import p510vv.C10809b;
import p510vv.C10810c;
import p578y9.AbstractC12506ld;

/* JADX INFO: renamed from: xv.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12130w extends AbstractC12126s implements InterfaceC6968b, InterfaceC6969c {
    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        Member memberMo21539b = mo21539b();
        AbstractC6405j.m14276d(memberMo21539b, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberMo21539b).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return AbstractC12506ld.m22021a(declaredAnnotations, fqName);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract Member mo21539b();

    /* JADX INFO: renamed from: c */
    public final C10473f m21557c() {
        String name = mo21539b().getName();
        return name != null ? C10473f.m19773e(name) : AbstractC10475h.f41896a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    /* JADX INFO: renamed from: d */
    public final ArrayList m21558d(Type[] typeArr, Annotation[][] annotationArr, boolean z9) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        AbstractC12106b0 c12116i;
        AbstractC12106b0 c12133z;
        String str;
        boolean z11;
        C12103a c12103a;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        C12105b c12105b = C12105b.f46029a;
        Member member = mo21539b();
        AbstractC6405j.m14278f(member, "member");
        C12103a c12103a2 = C12105b.f46030b;
        if (c12103a2 == null) {
            synchronized (c12105b) {
                c12103a2 = C12105b.f46030b;
                if (c12103a2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        c12103a = new C12103a(cls.getMethod("getParameters", null), AbstractC12109d.m21545d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        c12103a = new C12103a(null, null);
                    }
                    C12105b.f46030b = c12103a;
                    c12103a2 = c12103a;
                }
            }
        }
        Method method2 = c12103a2.f46026a;
        if (method2 == null || (method = c12103a2.f46027b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, null);
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, null);
                AbstractC6405j.m14276d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            Type type = typeArr[i11];
            AbstractC6405j.m14278f(type, "type");
            boolean z12 = type instanceof Class;
            if (z12) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    c12133z = new C12133z(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z12 && ((Class) type).isArray())) {
                        c12116i = new C12116i(type);
                    } else {
                        c12116i = type instanceof WildcardType ? new C12112e0((WildcardType) type) : new C12124q(type);
                    }
                    c12133z = c12116i;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    c12116i = new C12116i(type);
                } else {
                    c12116i = new C12116i(type);
                }
                c12133z = c12116i;
            }
            if (arrayList != null) {
                str = (String) AbstractC7332o.m15723K(i11 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i11 + '+' + size + " (name=" + m21557c() + " type=" + c12133z + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z9) {
                z11 = true;
                if (i11 != typeArr.length - 1) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            arrayList2.add(new C12110d0(c12133z, annotationArr[i11], str, z11));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC7729g0 m21559e() {
        int modifiers = mo21539b().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return C9192d1.f38062d;
        }
        if (Modifier.isPrivate(modifiers)) {
            return C9183a1.f38053d;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? C10810c.f43115d : C10809b.f43114d;
        }
        return C10808a.f43113d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC12130w) && AbstractC6405j.m14274b(mo21539b(), ((AbstractC12130w) obj).mo21539b());
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        Member memberMo21539b = mo21539b();
        AbstractC6405j.m14276d(memberMo21539b, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberMo21539b).getDeclaredAnnotations();
        return declaredAnnotations != null ? AbstractC12506ld.m22022b(declaredAnnotations) : C7339v.f30921a;
    }

    public final int hashCode() {
        return mo21539b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + mo21539b();
    }
}
