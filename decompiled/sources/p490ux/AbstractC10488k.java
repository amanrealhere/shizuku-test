package p490ux;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p038bx.C1225d;
import p359ow.C8056e;

/* JADX INFO: renamed from: ux.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10488k {

    /* JADX INFO: renamed from: a */
    public static final C10486i f41944a = new C10486i();

    /* JADX INFO: renamed from: a */
    public static final void m19782a(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final List m19783d(ArrayList arrayList) {
        AbstractC6405j.m14278f(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return C7339v.f30921a;
        }
        if (size == 1) {
            return AbstractC7333p.m15779i(AbstractC7332o.m15720H(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static C10485h m19784e() {
        return new C10485h(0);
    }

    /* JADX INFO: renamed from: f */
    public static Object m19785f(List list, InterfaceC10478a interfaceC10478a, AbstractC10488k abstractC10488k) {
        C8056e c8056e = new C8056e((byte) 0, 19);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m19786g(it.next(), interfaceC10478a, c8056e, abstractC10488k);
        }
        return abstractC10488k.mo2939j();
    }

    /* JADX INFO: renamed from: g */
    public static void m19786g(Object obj, InterfaceC10478a interfaceC10478a, C8056e c8056e, AbstractC10488k abstractC10488k) {
        if (obj != null) {
            if (((HashSet) c8056e.f34116b).add(obj) && abstractC10488k.mo2938c(obj)) {
                Iterator it = interfaceC10478a.mo2936f(obj).iterator();
                while (it.hasNext()) {
                    m19786g(it.next(), interfaceC10478a, c8056e, abstractC10488k);
                }
                abstractC10488k.mo2937b(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    /* JADX INFO: renamed from: h */
    public static Boolean m19787h(List list, InterfaceC10478a interfaceC10478a, Function1 function1) {
        return (Boolean) m19785f(list, interfaceC10478a, new C1225d(function1, new boolean[1], 2));
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m19788i(Throwable th2) {
        Class<?> superclass = th2.getClass();
        while (!AbstractC6405j.m14274b(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static void m19789k(Object obj) throws Throwable {
        if (obj instanceof C10487j) {
            throw ((C10487j) obj).f41943a;
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo2937b(Object obj) {
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo2938c(Object obj);

    /* JADX INFO: renamed from: j */
    public abstract Object mo2939j();
}
