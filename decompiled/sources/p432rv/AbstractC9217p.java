package p432rv;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import mu.AbstractC7329l;
import o00.AbstractC7729g0;
import p129ew.C4328o;
import p159fx.InterfaceC4908d;
import p433rx.C9263n;
import p488uv.C10450n0;
import p488uv.InterfaceC10448m0;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: rv.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9217p {

    /* JADX INFO: renamed from: a */
    public static final C4328o f38080a;

    /* JADX INFO: renamed from: b */
    public static final C4328o f38081b;

    /* JADX INFO: renamed from: c */
    public static final C4328o f38082c;

    /* JADX INFO: renamed from: d */
    public static final C4328o f38083d;

    /* JADX INFO: renamed from: e */
    public static final C4328o f38084e;

    /* JADX INFO: renamed from: f */
    public static final C4328o f38085f;

    /* JADX INFO: renamed from: g */
    public static final C4328o f38086g;

    /* JADX INFO: renamed from: h */
    public static final C4328o f38087h;

    /* JADX INFO: renamed from: i */
    public static final C4328o f38088i;

    /* JADX INFO: renamed from: j */
    public static final C4328o f38089j;

    /* JADX INFO: renamed from: k */
    public static final C9218p0 f38090k;

    /* JADX INFO: renamed from: l */
    public static final C9218p0 f38091l;

    /* JADX INFO: renamed from: m */
    public static final C9218p0 f38092m;

    /* JADX INFO: renamed from: n */
    public static final C9263n f38093n;

    /* JADX INFO: renamed from: o */
    public static final HashMap f38094o;

    static {
        C9183a1 c9183a1 = C9183a1.f38053d;
        C4328o c4328o = new C4328o(c9183a1, 3);
        f38080a = c4328o;
        C9186b1 c9186b1 = C9186b1.f38056d;
        C4328o c4328o2 = new C4328o(c9186b1, 4);
        f38081b = c4328o2;
        C9189c1 c9189c1 = C9189c1.f38059d;
        C4328o c4328o3 = new C4328o(c9189c1, 5);
        f38082c = c4328o3;
        C9234x0 c9234x0 = C9234x0.f38109d;
        C4328o c4328o4 = new C4328o(c9234x0, 6);
        f38083d = c4328o4;
        C9192d1 c9192d1 = C9192d1.f38062d;
        C4328o c4328o5 = new C4328o(c9192d1, 7);
        f38084e = c4328o5;
        C9238z0 c9238z0 = C9238z0.f38111d;
        C4328o c4328o6 = new C4328o(c9238z0, 8);
        f38085f = c4328o6;
        C9232w0 c9232w0 = C9232w0.f38108d;
        C4328o c4328o7 = new C4328o(c9232w0, 9);
        f38086g = c4328o7;
        C9236y0 c9236y0 = C9236y0.f38110d;
        C4328o c4328o8 = new C4328o(c9236y0, 10);
        f38087h = c4328o8;
        C9195e1 c9195e1 = C9195e1.f38069d;
        C4328o c4328o9 = new C4328o(c9195e1, 11);
        f38088i = c4328o9;
        Collections.unmodifiableSet(AbstractC7329l.m15683Q(new C4328o[]{c4328o, c4328o2, c4328o4, c4328o6}));
        HashMap map = new HashMap(6);
        map.put(c4328o2, 0);
        map.put(c4328o, 0);
        map.put(c4328o4, 1);
        map.put(c4328o3, 1);
        map.put(c4328o5, 2);
        Collections.unmodifiableMap(map);
        f38089j = c4328o5;
        f38090k = new C9218p0(2);
        f38091l = new C9218p0(3);
        f38092m = new C9218p0(4);
        try {
            Iterator it = Arrays.asList(new C9263n[0]).iterator();
            f38093n = it.hasNext() ? (C9263n) it.next() : C9263n.f38204a;
            HashMap map2 = new HashMap();
            f38094o = map2;
            map2.put(c9183a1, c4328o);
            map2.put(c9186b1, c4328o2);
            map2.put(c9189c1, c4328o3);
            map2.put(c9234x0, c4328o4);
            map2.put(c9192d1, c4328o5);
            map2.put(c9238z0, c4328o6);
            map2.put(c9232w0, c4328o7);
            map2.put(c9236y0, c4328o8);
            map2.put(c9195e1, c4328o9);
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m18465a(int i11) {
        String str = i11 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 16 ? 3 : 2];
        if (i11 != 1 && i11 != 3 && i11 != 5 && i11 != 7) {
            switch (i11) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i11 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i11) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Integer m18466b(C4328o c4328o, C4328o c4328o2) {
        if (c4328o == null) {
            m18465a(12);
            throw null;
        }
        AbstractC7729g0 abstractC7729g0 = c4328o.f21621a;
        if (c4328o2 == null) {
            m18465a(13);
            throw null;
        }
        AbstractC7729g0 abstractC7729g1 = c4328o2.f21621a;
        Integer numMo16352d = abstractC7729g0.mo16352d(abstractC7729g1);
        if (numMo16352d != null) {
            return numMo16352d;
        }
        Integer numMo16352d2 = abstractC7729g1.mo16352d(abstractC7729g0);
        if (numMo16352d2 != null) {
            return Integer.valueOf(-numMo16352d2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC9215o m18467c(InterfaceC4908d interfaceC4908d, InterfaceC9215o interfaceC9215o, InterfaceC9209l interfaceC9209l) {
        InterfaceC9215o interfaceC9215oM18467c;
        if (interfaceC9215o == null) {
            m18465a(8);
            throw null;
        }
        if (interfaceC9209l == null) {
            m18465a(9);
            throw null;
        }
        for (InterfaceC9215o interfaceC9215o2 = (InterfaceC9215o) interfaceC9215o.mo16224a(); interfaceC9215o2 != null && interfaceC9215o2.getVisibility() != f38085f; interfaceC9215o2 = (InterfaceC9215o) AbstractC12138e.m21574i(interfaceC9215o2, InterfaceC9215o.class, true)) {
            if (!interfaceC9215o2.getVisibility().m11787a(interfaceC4908d, interfaceC9215o2, interfaceC9209l)) {
                return interfaceC9215o2;
            }
        }
        if (!(interfaceC9215o instanceof InterfaceC10448m0) || (interfaceC9215oM18467c = m18467c(interfaceC4908d, ((C10450n0) ((InterfaceC10448m0) interfaceC9215o)).f41780y2, interfaceC9209l)) == null) {
            return null;
        }
        return interfaceC9215oM18467c;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18468d(InterfaceC9215o interfaceC9215o, InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            m18465a(7);
            throw null;
        }
        C9218p0 c9218p0M21571f = AbstractC12138e.m21571f(interfaceC9209l);
        if (c9218p0M21571f != C9218p0.f38095b) {
            return c9218p0M21571f.equals(AbstractC12138e.m21571f(interfaceC9215o));
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m18469e(C4328o c4328o) {
        if (c4328o != null) {
            return c4328o == f38080a || c4328o == f38081b;
        }
        m18465a(14);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static C4328o m18470f(AbstractC7729g0 abstractC7729g0) {
        if (abstractC7729g0 == null) {
            m18465a(15);
            throw null;
        }
        C4328o c4328o = (C4328o) f38094o.get(abstractC7729g0);
        if (c4328o != null) {
            return c4328o;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + abstractC7729g0);
    }
}
