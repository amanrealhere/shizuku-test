package p129ew;

import java.util.HashMap;
import p159fx.InterfaceC4908d;
import p432rv.AbstractC9217p;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9215o;
import p488uv.AbstractC10426b0;
import p510vv.C10808a;
import p510vv.C10809b;
import p510vv.C10810c;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: ew.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4329p {

    /* JADX INFO: renamed from: a */
    public static final C4328o f21623a;

    /* JADX INFO: renamed from: b */
    public static final C4328o f21624b;

    /* JADX INFO: renamed from: c */
    public static final C4328o f21625c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f21626d;

    static {
        C10808a c10808a = C10808a.f43113d;
        C4328o c4328o = new C4328o(c10808a, 0);
        f21623a = c4328o;
        C10810c c10810c = C10810c.f43115d;
        C4328o c4328o2 = new C4328o(c10810c, 1);
        f21624b = c4328o2;
        C10809b c10809b = C10809b.f43114d;
        C4328o c4328o3 = new C4328o(c10809b, 2);
        f21625c = c4328o3;
        HashMap map = new HashMap();
        f21626d = map;
        map.put(c10808a, c4328o);
        map.put(c10810c, c4328o2);
        map.put(c10809b, c4328o3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11788a(int i11) {
        String str = (i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i11 == 5 || i11 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i11 == 2 || i11 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i11 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i11 != 5 && i11 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m11789b(InterfaceC4908d interfaceC4908d, InterfaceC9215o interfaceC9215o, InterfaceC9209l interfaceC9209l) {
        InterfaceC9215o interfaceC9215oM21584s;
        if (interfaceC9209l == null) {
            m11788a(1);
            throw null;
        }
        if (interfaceC9215o instanceof InterfaceC9190d) {
            interfaceC9215oM21584s = AbstractC12138e.m21584s((InterfaceC9190d) interfaceC9215o);
        } else {
            int i11 = AbstractC12138e.f46073a;
            interfaceC9215oM21584s = interfaceC9215o;
        }
        if (m11790c(interfaceC9215oM21584s, interfaceC9209l)) {
            return true;
        }
        return AbstractC9217p.f38082c.m11787a(interfaceC4908d, interfaceC9215o, interfaceC9209l);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11790c(InterfaceC9215o interfaceC9215o, InterfaceC9209l interfaceC9209l) {
        if (interfaceC9215o == null) {
            m11788a(2);
            throw null;
        }
        if (interfaceC9209l == null) {
            m11788a(3);
            throw null;
        }
        InterfaceC9197f0 interfaceC9197f0 = (InterfaceC9197f0) AbstractC12138e.m21574i(interfaceC9215o, InterfaceC9197f0.class, false);
        InterfaceC9197f0 interfaceC9197f1 = (InterfaceC9197f0) AbstractC12138e.m21574i(interfaceC9209l, InterfaceC9197f0.class, false);
        return (interfaceC9197f1 == null || interfaceC9197f0 == null || !((AbstractC10426b0) interfaceC9197f0).f41696f.equals(((AbstractC10426b0) interfaceC9197f1).f41696f)) ? false : true;
    }
}
