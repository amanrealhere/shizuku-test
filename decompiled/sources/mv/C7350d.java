package mv;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7329l;
import p021ay.C0875c0;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: mv.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7350d implements InvocationHandler {

    /* JADX INFO: renamed from: g */
    public final Class f30945g;

    /* JADX INFO: renamed from: h */
    public final Map f30946h;

    /* JADX INFO: renamed from: i */
    public final C6866o f30947i;

    /* JADX INFO: renamed from: j */
    public final C6866o f30948j;

    /* JADX INFO: renamed from: k */
    public final List f30949k;

    public C7350d(Class cls, Map map, C6866o c6866o, C6866o c6866o2, List list) {
        this.f30945g = cls;
        this.f30946h = map;
        this.f30947i = c6866o;
        this.f30948j = c6866o2;
        this.f30949k = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zM14274b;
        boolean z9;
        String name = method.getName();
        Class cls = this.f30945g;
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.f30948j.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.f30947i.getValue();
            }
        }
        boolean zM14274b2 = AbstractC6405j.m14274b(name, "equals");
        Map map = this.f30946h;
        boolean z11 = false;
        if (!zM14274b2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb2 = new StringBuilder("Method is not supported: ");
            sb2.append(method);
            sb2.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb2.append(AbstractC7329l.m15681O(objArr));
            sb2.append(')');
            throw new C0875c0(sb2.toString());
        }
        Object objM15674H = AbstractC7329l.m15674H(objArr);
        Annotation annotation = objM15674H instanceof Annotation ? (Annotation) objM15674H : null;
        if (AbstractC6405j.m14274b(annotation != null ? AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation)) : null, cls)) {
            List list = this.f30949k;
            if (list != null && list.isEmpty()) {
                z9 = true;
                break;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                Method method2 = (Method) it.next();
                Object obj2 = map.get(method2.getName());
                Object objInvoke = method2.invoke(objM15674H, null);
                if (obj2 instanceof boolean[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                    zM14274b = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                } else if (obj2 instanceof char[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                    zM14274b = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                } else if (obj2 instanceof byte[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                    zM14274b = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                } else if (obj2 instanceof short[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                    zM14274b = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                } else if (obj2 instanceof int[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                    zM14274b = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                } else if (obj2 instanceof float[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                    zM14274b = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                } else if (obj2 instanceof long[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                    zM14274b = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                } else if (obj2 instanceof double[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                    zM14274b = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                } else if (obj2 instanceof Object[]) {
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                    zM14274b = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                } else {
                    zM14274b = AbstractC6405j.m14274b(obj2, objInvoke);
                }
                if (!zM14274b) {
                    z9 = false;
                    break;
                }
            }
            if (z9) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
