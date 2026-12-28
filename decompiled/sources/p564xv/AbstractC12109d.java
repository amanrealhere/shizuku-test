package p564xv;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import lv.InterfaceC6902g;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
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
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p534wx.AbstractC11564l;
import p534wx.C11559g;
import p534wx.C11566n;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;
import p578y9.AbstractC12674v1;

/* JADX INFO: renamed from: xv.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12109d {

    /* JADX INFO: renamed from: a */
    public static final List f46037a;

    /* JADX INFO: renamed from: b */
    public static final Map f46038b;

    /* JADX INFO: renamed from: c */
    public static final Map f46039c;

    /* JADX INFO: renamed from: d */
    public static final Map f46040d;

    static {
        C6417v c6417v = AbstractC6416u.f28156a;
        List<KClass> listM15780j = AbstractC7333p.m15780j(c6417v.mo14287b(Boolean.TYPE), c6417v.mo14287b(Byte.TYPE), c6417v.mo14287b(Character.TYPE), c6417v.mo14287b(Double.TYPE), c6417v.mo14287b(Float.TYPE), c6417v.mo14287b(Integer.TYPE), c6417v.mo14287b(Long.TYPE), c6417v.mo14287b(Short.TYPE));
        f46037a = listM15780j;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        for (KClass kClass : listM15780j) {
            arrayList.add(new Pair(AbstractC12670uf.m22193c(kClass), AbstractC12670uf.m22194d(kClass)));
        }
        f46038b = AbstractC7313b0.m15645l(arrayList);
        List<KClass> list = f46037a;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (KClass kClass2 : list) {
            arrayList2.add(new Pair(AbstractC12670uf.m22194d(kClass2), AbstractC12670uf.m22193c(kClass2)));
        }
        f46039c = AbstractC7313b0.m15645l(arrayList2);
        List listM15780j2 = AbstractC7333p.m15780j(Function0.class, Function1.class, Function2.class, Function3.class, InterfaceC0796l.class, InterfaceC0797m.class, InterfaceC0798n.class, InterfaceC0799o.class, InterfaceC0800p.class, InterfaceC0801q.class, InterfaceC0785a.class, InterfaceC0786b.class, InterfaceC6902g.class, InterfaceC0787c.class, InterfaceC0788d.class, InterfaceC0789e.class, InterfaceC0790f.class, InterfaceC0791g.class, InterfaceC0792h.class, InterfaceC0793i.class, InterfaceC0794j.class, InterfaceC0795k.class, InterfaceC6902g.class);
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15780j2, 10));
        int i11 = 0;
        for (Object obj : listM15780j2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        f46040d = AbstractC7313b0.m15645l(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public static final C10469b m21542a(Class cls) {
        AbstractC6405j.m14278f(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            C10470c c10470c = new C10470c(cls.getName());
            return new C10469b(c10470c.m19761b(), AbstractC12674v1.m22197a(c10470c.f41884a.m19768g()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m21542a(declaringClass).m19756d(C10473f.m19773e(cls.getSimpleName()));
        }
        C10470c c10470c2 = new C10470c(cls.getName());
        return new C10469b(c10470c2.m19761b(), c10470c2.f41884a.m19768g());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final String m21543b(Class cls) {
        AbstractC6405j.m14278f(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return AbstractC12172v.m21692m(cls.getName(), '.', '/');
            }
            return "L" + AbstractC12172v.m21692m(cls.getName(), '.', '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    /* JADX INFO: renamed from: c */
    public static final List m21544c(Type type) {
        AbstractC6405j.m14278f(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C7339v.f30921a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return AbstractC11564l.m20819l(new C11559g(AbstractC11564l.m20814g(type, C12107c.f46031b), C12107c.f46032c, C11566n.f44681a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        AbstractC6405j.m14277e(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC7329l.m15681O(actualTypeArguments);
    }

    /* JADX INFO: renamed from: d */
    public static final ClassLoader m21545d(Class cls) {
        AbstractC6405j.m14278f(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        AbstractC6405j.m14277e(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
