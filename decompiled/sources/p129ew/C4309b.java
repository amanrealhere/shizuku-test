package p129ew;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mw.C7381i;
import mw.EnumC7380h;
import p016an.C0275a;
import p038bx.AbstractC1226e;
import p106dy.C4075x;
import p432rv.InterfaceC9196f;
import p489uw.C10470c;
import p489uw.C10473f;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;
import zw.AbstractC13195g;
import zw.C13190b;
import zw.C13197i;

/* JADX INFO: renamed from: ew.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4309b {

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f21575c;

    /* JADX INFO: renamed from: a */
    public final C0275a f21576a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f21577b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC4307a enumC4307a : EnumC4307a.values()) {
            String strM11768a = enumC4307a.m11768a();
            if (linkedHashMap.get(strM11768a) == null) {
                linkedHashMap.put(strM11768a, enumC4307a);
            }
        }
        f21575c = linkedHashMap;
    }

    public C4309b(C0275a c0275a) {
        this.f21576a = c0275a;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m11769a(Object obj, boolean z9) {
        InterfaceC9536b interfaceC9536b = (InterfaceC9536b) obj;
        AbstractC6405j.m14278f(interfaceC9536b, "<this>");
        Map mapMo12357b = interfaceC9536b.mo12357b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapMo12357b.entrySet()) {
            AbstractC7337t.m15788r(arrayList, (!z9 || AbstractC6405j.m14274b((C10473f) entry.getKey(), AbstractC4336w.f21643b)) ? m11774j((AbstractC13195g) entry.getValue()) : C7339v.f30921a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static Object m11770c(Object obj, C10470c c10470c) {
        for (Object obj2 : m11772e(obj)) {
            if (AbstractC6405j.m14274b(m11771d(obj2), c10470c)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static C10470c m11771d(Object obj) {
        InterfaceC9536b interfaceC9536b = (InterfaceC9536b) obj;
        AbstractC6405j.m14278f(interfaceC9536b, "<this>");
        return interfaceC9536b.mo12356a();
    }

    /* JADX INFO: renamed from: e */
    public static Iterable m11772e(Object obj) {
        InterfaceC9542h annotations;
        InterfaceC9536b interfaceC9536b = (InterfaceC9536b) obj;
        AbstractC6405j.m14278f(interfaceC9536b, "<this>");
        InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d(interfaceC9536b);
        return (interfaceC9196fM2943d == null || (annotations = interfaceC9196fM2943d.getAnnotations()) == null) ? C7339v.f30921a : annotations;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m11773f(Object obj, C10470c c10470c) {
        Iterable iterableM11772e = m11772e(obj);
        if ((iterableM11772e instanceof Collection) && ((Collection) iterableM11772e).isEmpty()) {
            return false;
        }
        Iterator it = iterableM11772e.iterator();
        while (it.hasNext()) {
            if (AbstractC6405j.m14274b(m11771d(it.next()), c10470c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static List m11774j(AbstractC13195g abstractC13195g) {
        if (!(abstractC13195g instanceof C13190b)) {
            return abstractC13195g instanceof C13197i ? AbstractC7333p.m15779i(((C13197i) abstractC13195g).f48432c.m19777c()) : C7339v.f30921a;
        }
        Iterable iterable = (Iterable) ((C13190b) abstractC13195g).f48430a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, m11774j((AbstractC13195g) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0131  */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: b */
    public final C4333t m11775b(C4333t c4333t, InterfaceC9542h annotations) {
        boolean z9;
        C4326m c4326m;
        EnumC4310b0 enumC4310b0M11777h;
        C4326m c4326m2;
        Object objM11770c;
        Object next;
        Pair pair;
        C7381i c7381iM11776g;
        AbstractC6405j.m14278f(annotations, "annotations");
        C0275a c0275a = this.f21576a;
        boolean z11 = c0275a.f811b;
        if (!z11) {
            ArrayList<C4326m> arrayList = new ArrayList();
            Iterator it = annotations.iterator();
            while (true) {
                z9 = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                C4326m c4326m3 = null;
                if (z11 || (c4326m = (C4326m) AbstractC4327n.f21620e.get(m11771d(next2))) == null) {
                    c4326m2 = null;
                } else {
                    C10470c c10470cM11771d = m11771d(next2);
                    if (c10470cM11771d == null || !AbstractC4327n.f21618c.containsKey(c10470cM11771d)) {
                        enumC4310b0M11777h = m11777h(next2);
                        if (enumC4310b0M11777h == null) {
                            enumC4310b0M11777h = ((C4334u) c0275a.f812c).f21636a;
                        }
                    } else {
                        enumC4310b0M11777h = (EnumC4310b0) ((C4075x) c0275a.f813d).invoke(c10470cM11771d);
                    }
                    if (enumC4310b0M11777h == EnumC4310b0.IGNORE) {
                        enumC4310b0M11777h = null;
                    }
                    if (enumC4310b0M11777h == null) {
                        c4326m2 = null;
                    } else {
                        C7381i c7381iM15804a = C7381i.m15804a(c4326m.f21612a, null, enumC4310b0M11777h == EnumC4310b0.WARN, 1);
                        Collection qualifierApplicabilityTypes = c4326m.f21613b;
                        boolean z12 = c4326m.f21614c;
                        boolean z13 = c4326m.f21615d;
                        AbstractC6405j.m14278f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                        c4326m2 = new C4326m(c7381iM15804a, qualifierApplicabilityTypes, z12, z13);
                    }
                }
                if (c4326m2 != null) {
                    c4326m3 = c4326m2;
                } else {
                    if (((C4334u) c0275a.f812c).f21639d || (objM11770c = m11770c(next2, AbstractC4337x.f21664f)) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = m11772e(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (m11778i(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            ArrayList arrayListM11769a = m11769a(objM11770c, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListM11769a.iterator();
                            while (it3.hasNext()) {
                                EnumC4307a enumC4307a = (EnumC4307a) f21575c.get((String) it3.next());
                                if (enumC4307a != null) {
                                    linkedHashSet.add(enumC4307a);
                                }
                            }
                            if (linkedHashSet.contains(EnumC4307a.TYPE_USE)) {
                                linkedHashSet = AbstractC7325h0.m15657e(AbstractC7325h0.m15654b(AbstractC7329l.m15683Q(EnumC4307a.values()), EnumC4307a.TYPE_PARAMETER_BOUNDS), linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object extractNullability = pair.f28131a;
                        Set set = (Set) pair.f28132b;
                        EnumC4310b0 enumC4310b0M11777h2 = m11777h(next2);
                        if (enumC4310b0M11777h2 == null && (enumC4310b0M11777h2 = m11777h(extractNullability)) == null) {
                            enumC4310b0M11777h2 = ((C4334u) c0275a.f812c).f21636a;
                        }
                        EnumC4310b0 enumC4310b0 = EnumC4310b0.IGNORE;
                        if (enumC4310b0M11777h2 != enumC4310b0) {
                            AbstractC6405j.m14278f(extractNullability, "$this$extractNullability");
                            C7381i c7381iM11776g2 = m11776g(extractNullability, false);
                            if (c7381iM11776g2 == null) {
                                Object objM11778i = m11778i(extractNullability);
                                if (objM11778i != null) {
                                    EnumC4310b0 enumC4310b0M11777h3 = m11777h(extractNullability);
                                    if (enumC4310b0M11777h3 == null) {
                                        enumC4310b0M11777h3 = ((C4334u) c0275a.f812c).f21636a;
                                    }
                                    if (enumC4310b0M11777h3 == enumC4310b0 || (c7381iM11776g = m11776g(objM11778i, false)) == null) {
                                        c7381iM11776g2 = null;
                                    } else {
                                        c7381iM11776g2 = C7381i.m15804a(c7381iM11776g, null, enumC4310b0M11777h3 == EnumC4310b0.WARN, 1);
                                    }
                                } else {
                                    c7381iM11776g2 = null;
                                }
                            }
                            if (c7381iM11776g2 != null) {
                                c4326m3 = new C4326m(C7381i.m15804a(c7381iM11776g2, null, enumC4310b0M11777h2 == EnumC4310b0.WARN, 1), set, 12);
                            }
                        }
                    }
                }
                if (c4326m3 != null) {
                    arrayList.add(c4326m3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(EnumC4307a.class);
                for (C4326m c4326m4 : arrayList) {
                    for (EnumC4307a enumC4307a2 : c4326m4.f21613b) {
                        enumMap.containsKey(enumC4307a2);
                        enumMap.put(enumC4307a2, c4326m4);
                    }
                }
                EnumMap enumMap2 = c4333t != null ? new EnumMap(c4333t.f21635a) : new EnumMap(EnumC4307a.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    EnumC4307a enumC4307a3 = (EnumC4307a) entry.getKey();
                    C4326m c4326m5 = (C4326m) entry.getValue();
                    if (c4326m5 != null) {
                        enumMap2.put(enumC4307a3, c4326m5);
                        z9 = true;
                    }
                }
                if (z9) {
                    return new C4333t(enumMap2);
                }
            }
        }
        return c4333t;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r5.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r5.equals("NEVER") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (r5.equals("MAYBE") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        r5 = mw.EnumC7380h.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7381i m11776g(Object obj, boolean z9) {
        EnumC7380h enumC7380h;
        C10470c c10470cM11771d = m11771d(obj);
        if (c10470cM11771d != null) {
            EnumC4310b0 enumC4310b0 = (EnumC4310b0) ((C4075x) this.f21576a.f813d).invoke(c10470cM11771d);
            enumC4310b0.getClass();
            if (enumC4310b0 == EnumC4310b0.IGNORE) {
                return null;
            }
            if (AbstractC4337x.f21669k.contains(c10470cM11771d)) {
                enumC7380h = EnumC7380h.NOT_NULL;
            } else if (AbstractC4337x.f21670l.contains(c10470cM11771d)) {
                enumC7380h = EnumC7380h.NULLABLE;
            } else if (AbstractC4337x.f21671m.contains(c10470cM11771d)) {
                enumC7380h = EnumC7380h.FORCE_FLEXIBILITY;
            } else if (c10470cM11771d.equals(AbstractC4337x.f21665g)) {
                String str = (String) AbstractC7332o.m15721I(m11769a(obj, false));
                if (str != null) {
                    switch (str.hashCode()) {
                        case 73135176:
                            break;
                        case 74175084:
                            break;
                        case 433141802:
                            if (str.equals("UNKNOWN")) {
                                enumC7380h = EnumC7380h.FORCE_FLEXIBILITY;
                            }
                            break;
                        case 1933739535:
                            break;
                    }
                } else {
                    enumC7380h = EnumC7380h.NOT_NULL;
                }
            }
            return new C7381i(enumC7380h, enumC4310b0 == EnumC4310b0.WARN || z9);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final EnumC4310b0 m11777h(Object obj) {
        String str;
        C4334u c4334u = (C4334u) this.f21576a.f812c;
        EnumC4310b0 enumC4310b0 = (EnumC4310b0) c4334u.f21638c.get(m11771d(obj));
        if (enumC4310b0 != null) {
            return enumC4310b0;
        }
        Object objM11770c = m11770c(obj, AbstractC4337x.f21674p);
        if (objM11770c == null || (str = (String) AbstractC7332o.m15721I(m11769a(objM11770c, false))) == null) {
            return null;
        }
        EnumC4310b0 enumC4310b1 = c4334u.f21637b;
        if (enumC4310b1 != null) {
            return enumC4310b1;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return EnumC4310b0.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return EnumC4310b0.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return EnumC4310b0.WARN;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final Object m11778i(Object annotation) {
        Object objM11778i;
        AbstractC6405j.m14278f(annotation, "annotation");
        if (!((C4334u) this.f21576a.f812c).f21639d) {
            if (AbstractC7332o.m15710A(AbstractC4337x.f21668j, m11771d(annotation)) || m11773f(annotation, AbstractC4337x.f21662d)) {
                return annotation;
            }
            if (m11773f(annotation, AbstractC4337x.f21663e)) {
                InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d((InterfaceC9536b) annotation);
                AbstractC6405j.m14275c(interfaceC9196fM2943d);
                ConcurrentHashMap concurrentHashMap = this.f21577b;
                Object obj = concurrentHashMap.get(interfaceC9196fM2943d);
                if (obj != null) {
                    return obj;
                }
                Iterator it = m11772e(annotation).iterator();
                do {
                    if (!it.hasNext()) {
                        objM11778i = null;
                        break;
                    }
                    objM11778i = m11778i(it.next());
                } while (objM11778i == null);
                if (objM11778i != null) {
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC9196fM2943d, objM11778i);
                    return objPutIfAbsent == null ? objM11778i : objPutIfAbsent;
                }
            }
        }
        return null;
    }
}
