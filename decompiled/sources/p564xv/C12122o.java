package p564xv;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p106dy.C4075x;
import p294lw.InterfaceC6968b;
import p294lw.InterfaceC6971e;
import p474u9.C10205n6;
import p489uw.C10470c;
import p489uw.C10473f;
import p534wx.AbstractC11564l;
import p534wx.C11558f;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12488kd;
import p578y9.AbstractC12506ld;

/* JADX INFO: renamed from: xv.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C12122o extends AbstractC12126s implements InterfaceC6968b, InterfaceC6971e {

    /* JADX INFO: renamed from: a */
    public final Class f46058a;

    public C12122o(Class klass) {
        AbstractC6405j.m14278f(klass, "klass");
        this.f46058a = klass;
    }

    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        Annotation[] declaredAnnotations;
        AbstractC6405j.m14278f(fqName, "fqName");
        Class cls = this.f46058a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC12506ld.m22021a(declaredAnnotations, fqName);
    }

    /* JADX INFO: renamed from: b */
    public final List m21549b() {
        Field[] declaredFields = this.f46058a.getDeclaredFields();
        AbstractC6405j.m14277e(declaredFields, "getDeclaredFields(...)");
        return AbstractC11564l.m20819l(AbstractC11564l.m20817j(new C11558f(AbstractC7329l.m15687d(declaredFields), false, C12119l.f46055a), C12120m.f46056a));
    }

    /* JADX INFO: renamed from: c */
    public final C10470c m21550c() {
        return AbstractC12109d.m21542a(this.f46058a).m19754a();
    }

    /* JADX INFO: renamed from: d */
    public final List m21551d() {
        Method[] declaredMethods = this.f46058a.getDeclaredMethods();
        AbstractC6405j.m14277e(declaredMethods, "getDeclaredMethods(...)");
        return AbstractC11564l.m20819l(AbstractC11564l.m20817j(AbstractC11564l.m20811d(AbstractC7329l.m15687d(declaredMethods), new C4075x(24, this)), C12121n.f46057a));
    }

    /* JADX INFO: renamed from: e */
    public final C10473f m21552e() {
        Class cls = this.f46058a;
        if (!cls.isAnonymousClass()) {
            return C10473f.m19773e(cls.getSimpleName());
        }
        String name = cls.getName();
        int iM21650E = AbstractC12165o.m21650E(0, 6, name, ".");
        if (iM21650E != -1) {
            name = name.substring(1 + iM21650E, name.length());
            AbstractC6405j.m14277e(name, "substring(...)");
        }
        return C10473f.m19773e(name);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12122o) {
            return AbstractC6405j.m14274b(this.f46058a, ((C12122o) obj).f46058a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m21553f() {
        Class clazz = this.f46058a;
        AbstractC6405j.m14278f(clazz, "clazz");
        C10205n6 c10205n6 = AbstractC12488kd.f46793a;
        if (c10205n6 == null) {
            try {
                c10205n6 = new C10205n6(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                c10205n6 = new C10205n6((Object) null, (Object) null, (Object) null, (Object) null);
            }
            AbstractC12488kd.f46793a = c10205n6;
        }
        Method method = (Method) c10205n6.f41259d;
        Object[] objArr = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new C12104a0(obj));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m21554g() throws IllegalAccessException, InvocationTargetException {
        Class clazz = this.f46058a;
        AbstractC6405j.m14278f(clazz, "clazz");
        C10205n6 c10205n6 = AbstractC12488kd.f46793a;
        Boolean bool = null;
        if (c10205n6 == null) {
            try {
                c10205n6 = new C10205n6(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                c10205n6 = new C10205n6((Object) null, (Object) null, (Object) null, (Object) null);
            }
            AbstractC12488kd.f46793a = c10205n6;
        }
        Method method = (Method) c10205n6.f41258c;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f46058a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? C7339v.f30921a : AbstractC12506ld.m22022b(declaredAnnotations);
    }

    @Override // p294lw.InterfaceC6971e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f46058a.getTypeParameters();
        AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C12108c0(typeVariable));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f46058a.hashCode();
    }

    public final String toString() {
        return C12122o.class.getName() + ": " + this.f46058a;
    }
}
