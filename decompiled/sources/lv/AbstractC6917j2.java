package lv;

import androidx.fragment.app.C0436e0;
import aw.C0839n0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6402g;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6411p;
import kotlin.jvm.internal.InterfaceC6418w;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p010a9.C0178c;
import p038bx.AbstractC1226e;
import p202hx.C5500k;
import p202hx.C5502m;
import p202hx.C5511v;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5836d;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p328nw.C7678q;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p358ov.EnumC8042l;
import p406qv.C8708d;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p511vw.AbstractC10835m;
import p522w9.AbstractC11360vf;
import p532wv.C11523a;
import p532wv.C11527e;
import p532wv.C11528f;
import p564xv.AbstractC12109d;
import p564xv.AbstractC12126s;
import p564xv.C12111e;
import p564xv.C12122o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12523mc;
import p578y9.AbstractC12670uf;
import pw.C8291b0;
import pw.C8314j0;
import rw.AbstractC9239a;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;
import zw.AbstractC13195g;
import zw.AbstractC13208t;
import zw.C13188a;
import zw.C13190b;
import zw.C13194f;
import zw.C13197i;
import zw.C13198j;
import zw.C13206r;
import zw.C13207s;
import zw.C13209u;
import zw.C13211w;
import zw.C13214z;

/* JADX INFO: renamed from: lv.j2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6917j2 {

    /* JADX INFO: renamed from: a */
    public static final C10470c f29930a = new C10470c("kotlin.jvm.JvmStatic");

    /* JADX INFO: renamed from: a */
    public static final AbstractC6949u m15085a(InterfaceC5834c interfaceC5834c) {
        AbstractC6949u abstractC6949u = interfaceC5834c instanceof AbstractC6949u ? (AbstractC6949u) interfaceC5834c : null;
        if (abstractC6949u != null) {
            return abstractC6949u;
        }
        C6919k0 c6919k0M15086b = m15086b(interfaceC5834c);
        return c6919k0M15086b != null ? c6919k0M15086b : m15087c(interfaceC5834c);
    }

    /* JADX INFO: renamed from: b */
    public static final C6919k0 m15086b(Object obj) {
        C6919k0 c6919k0 = obj instanceof C6919k0 ? (C6919k0) obj : null;
        if (c6919k0 != null) {
            return c6919k0;
        }
        AbstractC6402g abstractC6402g = obj instanceof AbstractC6402g ? (AbstractC6402g) obj : null;
        InterfaceC5834c interfaceC5834cCompute = abstractC6402g != null ? abstractC6402g.compute() : null;
        if (interfaceC5834cCompute instanceof C6919k0) {
            return (C6919k0) interfaceC5834cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC6939q1 m15087c(Object obj) {
        AbstractC6939q1 abstractC6939q1 = obj instanceof AbstractC6939q1 ? (AbstractC6939q1) obj : null;
        if (abstractC6939q1 != null) {
            return abstractC6939q1;
        }
        AbstractC6411p abstractC6411p = obj instanceof AbstractC6411p ? (AbstractC6411p) obj : null;
        InterfaceC5834c interfaceC5834cCompute = abstractC6411p != null ? abstractC6411p.compute() : null;
        if (interfaceC5834cCompute instanceof AbstractC6939q1) {
            return (AbstractC6939q1) interfaceC5834cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final List m15088d(InterfaceC9184b interfaceC9184b) {
        Annotation annotationM15093i;
        AbstractC6405j.m14278f(interfaceC9184b, "<this>");
        InterfaceC9542h<InterfaceC9536b> annotations = interfaceC9184b.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC9536b interfaceC9536b : annotations) {
            InterfaceC9216o0 interfaceC9216o0Mo12358o = interfaceC9536b.mo12358o();
            if (interfaceC9216o0Mo12358o instanceof C11523a) {
                annotationM15093i = ((C11523a) interfaceC9216o0Mo12358o).f44555a;
            } else if (interfaceC9216o0Mo12358o instanceof C11528f) {
                AbstractC12126s abstractC12126s = ((C11528f) interfaceC9216o0Mo12358o).f44563a;
                C12111e c12111e = abstractC12126s instanceof C12111e ? (C12111e) abstractC12126s : null;
                annotationM15093i = c12111e != null ? c12111e.f46045a : null;
            } else {
                annotationM15093i = m15093i(interfaceC9536b);
            }
            if (annotationM15093i != null) {
                arrayList.add(annotationM15093i);
            }
        }
        return m15096l(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m15089e(Type type) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (cls.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (cls.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (cls.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (cls.equals(Integer.TYPE)) {
            return 0;
        }
        if (cls.equals(Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (cls.equals(Long.TYPE)) {
            return 0L;
        }
        if (cls.equals(Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (cls.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC9184b m15090f(Class moduleAnchor, AbstractC10835m proto, InterfaceC9244f nameResolver, C0178c c0178c, AbstractC9239a metadataVersion, Function2 function2) {
        List list;
        AbstractC6405j.m14278f(moduleAnchor, "moduleAnchor");
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        C11527e c11527eM15057a = AbstractC6885b2.m15057a(moduleAnchor);
        if (proto instanceof C8291b0) {
            list = ((C8291b0) proto).f34904L;
        } else {
            if (!(proto instanceof C8314j0)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((C8314j0) proto).f35096L;
        }
        List list2 = list;
        C5500k c5500k = c11527eM15057a.f44561a;
        InterfaceC9182a0 interfaceC9182a0 = c5500k.f25282b;
        C9249k c9249k = C9249k.f38171b;
        AbstractC6405j.m14275c(list2);
        return (InterfaceC9184b) function2.invoke(new C5511v(new C5502m(c5500k, nameResolver, interfaceC9182a0, c0178c, c9249k, metadataVersion, null, null, list2)), proto);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: g */
    public static final boolean m15091g(C6960x1 c6960x1) {
        InterfaceC5836d interfaceC5836dMo13406e = c6960x1.mo13406e();
        C6891d0 c6891d0 = interfaceC5836dMo13406e instanceof C6891d0 ? (C6891d0) interfaceC5836dMo13406e : null;
        if (c6891d0 == null || !c6891d0.mo14265h()) {
            return false;
        }
        C0839n0 c0839n0 = (C0839n0) ((C6879a0) c6891d0.f29901c.getValue()).f29853c.getValue();
        return (c0839n0 != null ? c0839n0.f3829m : null) == null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: h */
    public static final Class m15092h(ClassLoader classLoader, C10469b kotlinClassId, int i11) {
        AbstractC6405j.m14278f(kotlinClassId, "kotlinClassId");
        String str = C8708d.f36538a;
        C10469b c10469bM17865f = C8708d.m17865f(kotlinClassId.m19754a().f41884a);
        if (c10469bM17865f == null) {
            c10469bM17865f = kotlinClassId;
        }
        if (!c10469bM17865f.equals(kotlinClassId)) {
            classLoader = AbstractC12109d.m21545d(Unit.class);
        }
        String str2 = c10469bM17865f.f41880a.f41884a.f41887a;
        String str3 = c10469bM17865f.f41881b.f41884a.f41887a;
        if (AbstractC6405j.m14274b(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str2.length() > 0) {
            sb2.append(str2.concat("."));
        }
        sb2.append(AbstractC12172v.m21692m(str3, '.', '$'));
        if (i11 > 0) {
            sb2.append(";");
        }
        return AbstractC12523mc.m22039a(classLoader, sb2.toString());
    }

    /* JADX INFO: renamed from: i */
    public static final Annotation m15093i(InterfaceC9536b interfaceC9536b) {
        InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d(interfaceC9536b);
        Class clsM15094j = interfaceC9196fM2943d != null ? m15094j(interfaceC9196fM2943d) : null;
        if (clsM15094j == null) {
            clsM15094j = null;
        }
        if (clsM15094j == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = interfaceC9536b.mo12357b().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            C10473f c10473f = (C10473f) entry.getKey();
            AbstractC13195g abstractC13195g = (AbstractC13195g) entry.getValue();
            ClassLoader classLoader = clsM15094j.getClassLoader();
            AbstractC6405j.m14277e(classLoader, "getClassLoader(...)");
            Object objM15095k = m15095k(abstractC13195g, classLoader);
            Pair pair = objM15095k != null ? new Pair(c10473f.m19776b(), objM15095k) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapM15645l = AbstractC7313b0.m15645l(arrayList);
        Set setKeySet = mapM15645l.keySet();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(clsM15094j.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) AbstractC11360vf.m20608a(clsM15094j, mapM15645l, arrayList2);
    }

    /* JADX INFO: renamed from: j */
    public static final Class m15094j(InterfaceC9196f interfaceC9196f) {
        AbstractC6405j.m14278f(interfaceC9196f, "<this>");
        InterfaceC9216o0 interfaceC9216o0Mo13478o = interfaceC9196f.mo13478o();
        AbstractC6405j.m14277e(interfaceC9216o0Mo13478o, "getSource(...)");
        if (interfaceC9216o0Mo13478o instanceof C7678q) {
            return ((C7678q) interfaceC9216o0Mo13478o).f32140a.f44556a;
        }
        if (interfaceC9216o0Mo13478o instanceof C11528f) {
            AbstractC12126s abstractC12126s = ((C11528f) interfaceC9216o0Mo13478o).f44563a;
            AbstractC6405j.m14276d(abstractC12126s, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((C12122o) abstractC12126s).f46058a;
        }
        C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9196f);
        if (c10469bM2945f == null) {
            return null;
        }
        return m15092h(AbstractC12109d.m21545d(interfaceC9196f.getClass()), c10469bM2945f, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final Object m15095k(AbstractC13195g abstractC13195g, ClassLoader classLoader) {
        AbstractC7022x abstractC7022x;
        Class clsM15092h;
        if (abstractC13195g instanceof C13188a) {
            return m15093i((InterfaceC9536b) ((C13188a) abstractC13195g).f48430a);
        }
        int i11 = 0;
        if (abstractC13195g instanceof C13190b) {
            C13190b c13190b = (C13190b) abstractC13195g;
            C13214z c13214z = c13190b instanceof C13214z ? (C13214z) c13190b : null;
            if (c13214z != null && (abstractC7022x = c13214z.f48440c) != null) {
                Object obj = c13190b.f48430a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(m15095k((AbstractC13195g) it.next(), classLoader));
                }
                C10473f c10473f = AbstractC8039i.f34015e;
                InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                EnumC8042l enumC8042lM17077r = interfaceC9203iMo13435f == null ? null : AbstractC8039i.m17077r(interfaceC9203iMo13435f);
                switch (enumC8042lM17077r == null ? -1 : AbstractC6913i2.f29924a[enumC8042lM17077r.ordinal()]) {
                    case -1:
                        if (!AbstractC8039i.m17080y(abstractC7022x)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC7022x).toString());
                        }
                        AbstractC7022x abstractC7022xMo15190b = ((AbstractC7007p0) AbstractC7332o.m15749k0(abstractC7022x.mo15166R())).mo15190b();
                        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                        InterfaceC9203i interfaceC9203iMo13435f2 = abstractC7022xMo15190b.mo15168i0().mo13435f();
                        InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f2 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f2 : null;
                        if (interfaceC9196f == null) {
                            throw new IllegalStateException(("Not a class type: " + abstractC7022xMo15190b).toString());
                        }
                        if (AbstractC8039i.m17072G(abstractC7022xMo15190b)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i11 < size) {
                                Object obj2 = arrayList.get(i11);
                                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.String");
                                strArr[i11] = obj2;
                                i11++;
                            }
                            return strArr;
                        }
                        if (AbstractC8039i.m17076b(interfaceC9196f, AbstractC8046p.f34045Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i11 < size2) {
                                Object obj3 = arrayList.get(i11);
                                AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i11] = obj3;
                                i11++;
                            }
                            return clsArr;
                        }
                        C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9196f);
                        if (c10469bM2945f != null && (clsM15092h = m15092h(classLoader, c10469bM2945f, 0)) != null) {
                            Object objNewInstance = Array.newInstance((Class<?>) clsM15092h, ((List) obj).size());
                            AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i11 < size3) {
                                objArr[i11] = arrayList.get(i11);
                                i11++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new C0436e0(7);
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i11] = ((Boolean) obj4).booleanValue();
                            i11++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i11 < size5) {
                            Object obj5 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj5, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i11] = ((Character) obj5).charValue();
                            i11++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i11 < size6) {
                            Object obj6 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj6, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i11] = ((Byte) obj6).byteValue();
                            i11++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i11 < size7) {
                            Object obj7 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj7, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i11] = ((Short) obj7).shortValue();
                            i11++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i11 < size8) {
                            Object obj8 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj8, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i11] = ((Integer) obj8).intValue();
                            i11++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i11 < size9) {
                            Object obj9 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj9, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i11] = ((Float) obj9).floatValue();
                            i11++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i11 < size10) {
                            Object obj10 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj10, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i11] = ((Long) obj10).longValue();
                            i11++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i11 < size11) {
                            Object obj11 = arrayList.get(i11);
                            AbstractC6405j.m14276d(obj11, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i11] = ((Double) obj11).doubleValue();
                            i11++;
                        }
                        return dArr;
                }
            }
        } else if (abstractC13195g instanceof C13197i) {
            Pair pair = (Pair) ((C13197i) abstractC13195g).f48430a;
            C10469b c10469b = (C10469b) pair.f28131a;
            C10473f c10473f2 = (C10473f) pair.f28132b;
            Class clsM15092h2 = m15092h(classLoader, c10469b, 0);
            if (clsM15092h2 != null) {
                return Enum.valueOf(clsM15092h2, c10473f2.m19776b());
            }
        } else {
            if (!(abstractC13195g instanceof C13209u)) {
                if ((abstractC13195g instanceof C13198j) || (abstractC13195g instanceof C13211w)) {
                    return null;
                }
                return abstractC13195g.mo22666b();
            }
            AbstractC13208t abstractC13208t = (AbstractC13208t) ((C13209u) abstractC13195g).f48430a;
            if (abstractC13208t instanceof C13207s) {
                C13194f c13194f = ((C13207s) abstractC13208t).f48439a;
                return m15092h(classLoader, c13194f.f48428a, c13194f.f48429b);
            }
            if (!(abstractC13208t instanceof C13206r)) {
                throw new C0436e0(7);
            }
            InterfaceC9203i interfaceC9203iMo13435f3 = ((C13206r) abstractC13208t).f48438a.mo15168i0().mo13435f();
            InterfaceC9196f interfaceC9196f2 = interfaceC9203iMo13435f3 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f3 : null;
            if (interfaceC9196f2 != null) {
                return m15094j(interfaceC9196f2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final List m15096l(ArrayList arrayList) throws IllegalAccessException, InvocationTargetException {
        List listM15779i;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (AbstractC12670uf.m22192b(AbstractC12670uf.m22191a((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Annotation annotation = (Annotation) it2.next();
                        Class clsM22192b = AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation));
                        if (!clsM22192b.getSimpleName().equals("Container") || clsM22192b.getAnnotation(InterfaceC6418w.class) == null) {
                            listM15779i = AbstractC7333p.m15779i(annotation);
                        } else {
                            Object objInvoke = clsM22192b.getDeclaredMethod("value", null).invoke(annotation, null);
                            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listM15779i = AbstractC7329l.m15686c((Annotation[]) objInvoke);
                        }
                        AbstractC7337t.m15788r(arrayList2, listM15779i);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }
}
