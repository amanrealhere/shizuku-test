package p578y9;

import cx.EnumC3577c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p328nw.InterfaceC7677p;
import p358ov.AbstractC8046p;
import p358ov.EnumC8042l;
import p406qv.C8708d;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p532wv.AbstractC11525c;
import p532wv.C11523a;
import p564xv.AbstractC12109d;
import zw.C13194f;

/* JADX INFO: renamed from: y9.lc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12505lc {
    /* JADX INFO: renamed from: a */
    public static C13194f m22018a(Class cls) {
        int i11 = 0;
        while (cls.isArray()) {
            i11++;
            cls = cls.getComponentType();
            AbstractC6405j.m14277e(cls, "getComponentType(...)");
        }
        if (!cls.isPrimitive()) {
            C10469b c10469bM21542a = AbstractC12109d.m21542a(cls);
            String str = C8708d.f36538a;
            C10470c fqName = c10469bM21542a.m19754a();
            AbstractC6405j.m14278f(fqName, "fqName");
            C10469b c10469b = (C10469b) C8708d.f36545h.get(fqName.f41884a);
            if (c10469b != null) {
                c10469bM21542a = c10469b;
            }
            return new C13194f(c10469bM21542a, i11);
        }
        if (cls.equals(Void.TYPE)) {
            C10470c c10470cM19770i = AbstractC8046p.f34061d.m19770i();
            return new C13194f(new C10469b(c10470cM19770i.m19761b(), c10470cM19770i.f41884a.m19768g()), i11);
        }
        EnumC8042l enumC8042lM10798f = EnumC3577c.m10794b(cls.getName()).m10798f();
        AbstractC6405j.m14277e(enumC8042lM10798f, "getPrimitiveType(...)");
        if (i11 > 0) {
            C10470c topLevelFqName = enumC8042lM10798f.m17103c();
            AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
            return new C13194f(new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()), i11 - 1);
        }
        C10470c topLevelFqName2 = enumC8042lM10798f.m17105e();
        AbstractC6405j.m14278f(topLevelFqName2, "topLevelFqName");
        return new C13194f(new C10469b(topLevelFqName2.m19761b(), topLevelFqName2.f41884a.m19768g()), i11);
    }

    /* JADX INFO: renamed from: b */
    public static void m22019b(InterfaceC7677p interfaceC7677p, Annotation annotation) {
        Class clsM22192b = AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation));
        InterfaceC7675n interfaceC7675nMo2256i = interfaceC7677p.mo2256i(AbstractC12109d.m21542a(clsM22192b), new C11523a(annotation));
        if (interfaceC7675nMo2256i != null) {
            m22020c(interfaceC7675nMo2256i, annotation, clsM22192b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22020c(InterfaceC7675n interfaceC7675n, Annotation annotation, Class cls) {
        Method[] declaredMethods = cls.getDeclaredMethods();
        AbstractC6405j.m14277e(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                AbstractC6405j.m14275c(objInvoke);
                C10473f c10473fM19773e = C10473f.m19773e(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    interfaceC7675n.mo450w(c10473fM19773e, m22018a((Class) objInvoke));
                } else if (AbstractC11525c.f44558a.contains(enclosingClass)) {
                    interfaceC7675n.mo452y(c10473fM19773e, objInvoke);
                } else {
                    List list = AbstractC12109d.f46037a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        AbstractC6405j.m14275c(enclosingClass);
                        interfaceC7675n.mo446s(c10473fM19773e, AbstractC12109d.m21542a(enclosingClass), C10473f.m19773e(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        AbstractC6405j.m14277e(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) AbstractC7329l.m15674H(interfaces);
                        AbstractC6405j.m14275c(cls2);
                        InterfaceC7675n interfaceC7675nMo451x = interfaceC7675n.mo451x(AbstractC12109d.m21542a(cls2), c10473fM19773e);
                        if (interfaceC7675nMo451x != null) {
                            m22020c(interfaceC7675nMo451x, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        InterfaceC7676o interfaceC7676oMo422M = interfaceC7675n.mo422M(c10473fM19773e);
                        if (interfaceC7676oMo422M != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                C10469b c10469bM21542a = AbstractC12109d.m21542a(componentType);
                                for (Object obj : (Object[]) objInvoke) {
                                    AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    interfaceC7676oMo422M.mo2257i0(c10469bM21542a, C10473f.m19773e(((Enum) obj).name()));
                                }
                            } else if (componentType.equals(Class.class)) {
                                for (Object obj2 : (Object[]) objInvoke) {
                                    AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    interfaceC7676oMo422M.mo2232R(m22018a((Class) obj2));
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                for (Object obj3 : (Object[]) objInvoke) {
                                    InterfaceC7675n interfaceC7675nMo2261k0 = interfaceC7676oMo422M.mo2261k0(AbstractC12109d.m21542a(componentType));
                                    if (interfaceC7675nMo2261k0 != null) {
                                        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        m22020c(interfaceC7675nMo2261k0, (Annotation) obj3, componentType);
                                    }
                                }
                            } else {
                                for (Object obj4 : (Object[]) objInvoke) {
                                    interfaceC7676oMo422M.mo2230P(obj4);
                                }
                            }
                            interfaceC7676oMo422M.mo2714m();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        interfaceC7675n.mo440m();
    }
}
