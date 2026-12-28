package lv;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC6399d;
import mu.AbstractC7332o;
import p021ay.C0875c0;
import p130ex.InterfaceC4354o;
import p271kx.C6455o;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p474u9.AbstractC10097d8;
import p489uw.C10470c;
import p489uw.C10473f;
import p564xv.AbstractC12109d;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import p578y9.AbstractC12523mc;

/* JADX INFO: renamed from: lv.i0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6911i0 implements InterfaceC6399d {

    /* JADX INFO: renamed from: a */
    public static final C12163m f29922a = new C12163m("<v#(\\d+)>");

    /* JADX INFO: renamed from: g */
    public static void m15076g(ArrayList arrayList, ArrayList arrayList2, boolean z9) {
        boolean zM14274b = AbstractC6405j.m14274b(AbstractC7332o.m15730R(arrayList2), DefaultConstructorMarker.class);
        List listSubList = arrayList2;
        if (zM14274b) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i11 = 0; i11 < size; i11++) {
            Class TYPE = Integer.TYPE;
            AbstractC6405j.m14277e(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        arrayList.add(z9 ? DefaultConstructorMarker.class : Object.class);
    }

    /* JADX INFO: renamed from: v */
    public static Method m15077v(Class cls, String str, Class[] clsArr, Class cls2, boolean z9) {
        Class clsM22039a;
        Method methodM15077v;
        if (z9) {
            clsArr[0] = cls;
        }
        Method methodM15078y = m15078y(cls, str, clsArr, cls2);
        if (methodM15078y != null) {
            return methodM15078y;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodM15077v = m15077v(superclass, str, clsArr, cls2, z9)) != null) {
            return methodM15077v;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        AbstractC6405j.m14277e(interfaces, "getInterfaces(...)");
        for (Class<?> cls3 : interfaces) {
            AbstractC6405j.m14275c(cls3);
            Method methodM15077v2 = m15077v(cls3, str, clsArr, cls2, z9);
            if (methodM15077v2 != null) {
                return methodM15077v2;
            }
            if (z9 && (clsM22039a = AbstractC12523mc.m22039a(AbstractC12109d.m21545d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodM15078y2 = m15078y(clsM22039a, str, clsArr, cls2);
                if (methodM15078y2 != null) {
                    return methodM15078y2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static Method m15078y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (AbstractC6405j.m14274b(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            AbstractC6405j.m14277e(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (AbstractC6405j.m14274b(method.getName(), str) && AbstractC6405j.m14274b(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Method m15079m(String name, String desc, boolean z9) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z9) {
            arrayList.add(mo14264f());
        }
        C6455o c6455oM15083w = m15083w(desc, true);
        m15076g(arrayList, (ArrayList) c6455oM15083w.f28242b, false);
        Class clsMo15082t = mo15082t();
        String strConcat = name.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) c6455oM15083w.f28243c;
        AbstractC6405j.m14275c(cls);
        return m15077v(clsMo15082t, strConcat, clsArr, cls, z9);
    }

    /* JADX INFO: renamed from: o */
    public final Method m15080o(String name, String desc) {
        Method methodM15077v;
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        C6455o c6455oM15083w = m15083w(desc, true);
        Class[] clsArr = (Class[]) ((ArrayList) c6455oM15083w.f28242b).toArray(new Class[0]);
        Class cls = (Class) c6455oM15083w.f28243c;
        AbstractC6405j.m14275c(cls);
        Method methodM15077v2 = m15077v(mo15082t(), name, clsArr, cls, false);
        if (methodM15077v2 != null) {
            return methodM15077v2;
        }
        if (!mo15082t().isInterface() || (methodM15077v = m15077v(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodM15077v;
    }

    /* JADX INFO: renamed from: p */
    public abstract Collection mo15064p();

    /* JADX INFO: renamed from: q */
    public abstract Collection mo15065q(C10473f c10473f);

    /* JADX INFO: renamed from: r */
    public abstract InterfaceC9212m0 mo15066r(int i11);

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: s */
    public final List m15081s(InterfaceC4354o scope, EnumC6903g0 belonginess) {
        AbstractC6949u abstractC6949u;
        AbstractC6405j.m14278f(scope, "scope");
        AbstractC6405j.m14278f(belonginess, "belonginess");
        C6907h0 c6907h0 = new C6907h0(25, this);
        Collection<InterfaceC9209l> collectionM19346a = AbstractC10097d8.m19346a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC9209l interfaceC9209l : collectionM19346a) {
            if (interfaceC9209l instanceof InterfaceC9190d) {
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) interfaceC9209l;
                if (AbstractC6405j.m14274b(interfaceC9190d.getVisibility(), AbstractC9217p.f38087h)) {
                    abstractC6949u = null;
                } else {
                    EnumC9187c enumC9187cMo16238f = interfaceC9190d.mo16238f();
                    enumC9187cMo16238f.getClass();
                    if ((enumC9187cMo16238f != EnumC9187c.FAKE_OVERRIDE) == (belonginess == EnumC6903g0.DECLARED)) {
                        abstractC6949u = (AbstractC6949u) interfaceC9209l.mo16223Z(c6907h0, Unit.f28134a);
                    } else {
                        abstractC6949u = null;
                    }
                }
            } else {
                abstractC6949u = null;
            }
            if (abstractC6949u != null) {
                arrayList.add(abstractC6949u);
            }
        }
        return AbstractC7332o.m15762v0(arrayList);
    }

    /* JADX INFO: renamed from: t */
    public Class mo15082t() {
        Class clsMo14264f = mo14264f();
        List list = AbstractC12109d.f46037a;
        AbstractC6405j.m14278f(clsMo14264f, "<this>");
        Class cls = (Class) AbstractC12109d.f46039c.get(clsMo14264f);
        return cls == null ? mo14264f() : cls;
    }

    /* JADX INFO: renamed from: u */
    public abstract Collection mo15067u(C10473f c10473f);

    /* JADX INFO: renamed from: w */
    public final C6455o m15083w(String str, boolean z9) {
        int iM21679z;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (str.charAt(i11) != ')') {
            int i12 = i11;
            while (str.charAt(i12) == '[') {
                i12++;
            }
            char cCharAt = str.charAt(i12);
            if (AbstractC12165o.m21673t("VZCBSIFJD", cCharAt)) {
                iM21679z = i12 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new C0875c0("Unknown type prefix in the method signature: ".concat(str));
                }
                iM21679z = AbstractC12165o.m21679z(str, ';', i11, 4) + 1;
            }
            arrayList.add(m15084x(i11, iM21679z, str));
            i11 = iM21679z;
        }
        return new C6455o(3, arrayList, z9 ? m15084x(i11 + 1, str.length(), str) : null);
    }

    /* JADX INFO: renamed from: x */
    public final Class m15084x(int i11, int i12, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i11);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderM21545d = AbstractC12109d.m21545d(mo14264f());
            String strSubstring = str.substring(i11 + 1, i12 - 1);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM21545d.loadClass(AbstractC12172v.m21692m(strSubstring, '/', '.'));
            AbstractC6405j.m14277e(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            AbstractC6405j.m14277e(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class clsM15084x = m15084x(i11 + 1, i12, str);
            C10470c c10470c = AbstractC6917j2.f29930a;
            AbstractC6405j.m14278f(clsM15084x, "<this>");
            return Array.newInstance((Class<?>) clsM15084x, 0).getClass();
        }
        switch (cCharAt) {
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                return Byte.TYPE;
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new C0875c0("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
