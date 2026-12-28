package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import lv.InterfaceC6902g;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p020av.InterfaceC0785a;
import p020av.InterfaceC0786b;
import p020av.InterfaceC0787c;
import p020av.InterfaceC0788d;
import p020av.InterfaceC0789e;
import p020av.InterfaceC0790f;
import p020av.InterfaceC0791g;
import p020av.InterfaceC0792h;
import p020av.InterfaceC0793i;
import p020av.InterfaceC0794j;
import p020av.InterfaceC0795k;
import p020av.InterfaceC0796l;
import p020av.InterfaceC0797m;
import p020av.InterfaceC0798n;
import p020av.InterfaceC0799o;
import p020av.InterfaceC0800p;
import p020av.InterfaceC0801q;
import p021ay.C0875c0;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: kotlin.jvm.internal.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6400e implements KClass, InterfaceC6399d {

    /* JADX INFO: renamed from: b */
    public static final Map f28146b;

    /* JADX INFO: renamed from: a */
    public final Class f28147a;

    static {
        List listM15780j = AbstractC7333p.m15780j(Function0.class, Function1.class, Function2.class, Function3.class, InterfaceC0796l.class, InterfaceC0797m.class, InterfaceC0798n.class, InterfaceC0799o.class, InterfaceC0800p.class, InterfaceC0801q.class, InterfaceC0785a.class, InterfaceC0786b.class, InterfaceC6902g.class, InterfaceC0787c.class, InterfaceC0788d.class, InterfaceC0789e.class, InterfaceC0790f.class, InterfaceC0791g.class, InterfaceC0792h.class, InterfaceC0793i.class, InterfaceC0794j.class, InterfaceC0795k.class, InterfaceC6902g.class);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        int i11 = 0;
        for (Object obj : listM15780j) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        f28146b = AbstractC7313b0.m15645l(arrayList);
    }

    public C6400e(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f28147a = jClass;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6400e) && AbstractC12670uf.m22193c(this).equals(AbstractC12670uf.m22193c((KClass) obj));
    }

    @Override // kotlin.jvm.internal.InterfaceC6399d
    /* JADX INFO: renamed from: f */
    public final Class mo14264f() {
        return this.f28147a;
    }

    @Override // kotlin.reflect.KClass
    public final List getTypeParameters() {
        throw new C0875c0();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: h */
    public final boolean mo14265h() {
        throw new C0875c0();
    }

    @Override // kotlin.reflect.KClass
    public final int hashCode() {
        return AbstractC12670uf.m22193c(this).hashCode();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: i */
    public final String mo14266i() {
        String strM14301f;
        Class jClass = this.f28147a;
        AbstractC6405j.m14278f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        if (!jClass.isArray()) {
            String strM14301f2 = AbstractC6419x.m14301f(jClass.getName());
            return strM14301f2 == null ? jClass.getCanonicalName() : strM14301f2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (strM14301f = AbstractC6419x.m14301f(componentType.getName())) != null) {
            strConcat = strM14301f.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: j */
    public final List mo14267j() {
        throw new C0875c0();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: k */
    public final String mo14268k() {
        String strM14304i;
        Class jClass = this.f28147a;
        AbstractC6405j.m14278f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            if (!jClass.isArray()) {
                String strM14304i2 = AbstractC6419x.m14304i(jClass.getName());
                return strM14304i2 == null ? jClass.getSimpleName() : strM14304i2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (strM14304i = AbstractC6419x.m14304i(componentType.getName())) != null) {
                strConcat = strM14304i.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC12165o.m21664S(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return AbstractC12165o.m21663R('$', simpleName, simpleName);
        }
        return AbstractC12165o.m21664S(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: l */
    public final Object mo14269l() {
        throw new C0875c0();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: n */
    public final boolean mo14270n(Object obj) {
        Class jClass = this.f28147a;
        AbstractC6405j.m14278f(jClass, "jClass");
        Map map = f28146b;
        AbstractC6405j.m14276d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            return AbstractC6419x.m14302g(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = AbstractC12670uf.m22193c(AbstractC12670uf.m22195e(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final String toString() {
        return this.f28147a.toString() + " (Kotlin reflection is not available)";
    }
}
