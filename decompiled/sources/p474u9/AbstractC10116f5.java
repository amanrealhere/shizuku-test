package p474u9;

import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1918n8;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1758a5;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1842h4;
import com.google.protobuf.C1878k4;
import com.google.protobuf.C1881k7;
import com.google.protobuf.C1897m;
import com.google.protobuf.C2007v1;
import com.google.protobuf.C2039x9;
import com.google.protobuf.C2051y9;
import com.google.protobuf.C2058z4;
import com.google.protobuf.C2063z9;
import com.google.protobuf.EnumC1854i4;
import com.google.protobuf.EnumC1930o8;
import com.google.protobuf.EnumC2004ua;
import com.google.protobuf.InterfaceC1906m8;
import com.google.protobuf.InterfaceC1942p8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: u9.f5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10116f5 {
    /* JADX INFO: renamed from: a */
    public static void m19354a(InterfaceC1906m8 interfaceC1906m8, String str, ArrayList arrayList) {
        for (C1878k4 c1878k4 : interfaceC1906m8.mo3893g().m3905n()) {
            if (c1878k4.m4214z() && !interfaceC1906m8.mo4224e(c1878k4)) {
                StringBuilder sbM170v = AbstractC0073a.m170v(str);
                sbM170v.append(c1878k4.f7734d.m4683Q());
                arrayList.add(sbM170v.toString());
            }
        }
        for (Map.Entry entry : interfaceC1906m8.mo4227u().entrySet()) {
            C1878k4 c1878k5 = (C1878k4) entry.getKey();
            Object value = entry.getValue();
            if (c1878k5.m4203o() == EnumC1854i4.MESSAGE) {
                if (c1878k5.m4213y()) {
                    Iterator it = ((List) value).iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        m19354a((InterfaceC1906m8) it.next(), m19356c(str, c1878k5, i11), arrayList);
                        i11++;
                    }
                } else if (interfaceC1906m8.mo4224e(c1878k5)) {
                    m19354a((InterfaceC1906m8) value, m19356c(str, c1878k5, -1), arrayList);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static boolean m19355b(AbstractC1957r abstractC1957r, C2039x9 c2039x9, C1795d5 c1795d5, C1757a4 c1757a4, InterfaceC1942p8 interfaceC1942p8, int i11) {
        AbstractC1777c abstractC1777c;
        Object[] objArr;
        Object objM4034m;
        C2058z4 c2058z4Mo2552g;
        int i12 = 0;
        C1878k4 c1878k4M3904m = null;
        C1897m c1897mMo4375l = null;
        if (!c1757a4.m3908q().f8075e || i11 != 11) {
            int i13 = i11 & 7;
            int i14 = i11 >>> 3;
            int iBinarySearch = Arrays.binarySearch(c1757a4.f7405V1, i14);
            if (iBinarySearch < 0) {
                iBinarySearch = (~iBinarySearch) - 1;
            }
            if (iBinarySearch < 0 || i14 >= c1757a4.f7413h2[iBinarySearch]) {
                if (interfaceC1942p8.mo2553h() == EnumC1930o8.MESSAGE) {
                    c1878k4M3904m = c1757a4.m3904m(i14);
                    abstractC1777c = null;
                } else {
                    abstractC1777c = null;
                }
            } else if (!(c1795d5 instanceof C1758a5) || (c2058z4Mo2552g = interfaceC1942p8.mo2552g((C1758a5) c1795d5, c1757a4, i14)) == null) {
                abstractC1777c = null;
            } else {
                c1878k4M3904m = c2058z4Mo2552g.f8349a;
                abstractC1777c = c2058z4Mo2552g.f8350b;
                if (abstractC1777c == null && c1878k4M3904m.m4203o() == EnumC1854i4.MESSAGE) {
                    throw new IllegalStateException("Message-typed extension lacked default instance: " + c1878k4M3904m.f7735e);
                }
            }
            if (c1878k4M3904m == null) {
                objArr = false;
                i12 = 1;
            } else if (i13 == c1878k4M3904m.m4205q().m4679b()) {
                objArr = false;
            } else if (c1878k4M3904m.m4211w()) {
                c1878k4M3904m.m4205q();
                if (i13 == 2) {
                    objArr = true;
                } else {
                    objArr = false;
                    i12 = 1;
                }
            } else {
                objArr = false;
                i12 = 1;
            }
            if (i12 != 0) {
                return c2039x9 != null ? c2039x9.m4747A(i11, abstractC1957r) : abstractC1957r.mo4361G(i11);
            }
            if (objArr == true) {
                int iMo4373j = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                if (c1878k4M3904m.m4205q() == EnumC2004ua.ENUM) {
                    while (abstractC1957r.mo4369e() > 0) {
                        int iMo4377n = abstractC1957r.mo4377n();
                        if (c1878k4M3904m.m4195A()) {
                            C1842h4 c1842h4M4033l = c1878k4M3904m.m4201m().m4033l(iMo4377n);
                            if (c1842h4M4033l != null) {
                                interfaceC1942p8.mo2554i(c1878k4M3904m, c1842h4M4033l);
                            } else if (c2039x9 != null) {
                                c2039x9.m4749C(i14, iMo4377n);
                            }
                        } else {
                            interfaceC1942p8.mo2554i(c1878k4M3904m, c1878k4M3904m.m4201m().m4034m(iMo4377n));
                        }
                    }
                } else {
                    while (abstractC1957r.mo4369e() > 0) {
                        interfaceC1942p8.mo2554i(c1878k4M3904m, AbstractC10171k5.m19430a(abstractC1957r, c1878k4M3904m.m4205q(), interfaceC1942p8.mo2555j(c1878k4M3904m)));
                    }
                }
                abstractC1957r.mo4372i(iMo4373j);
                return true;
            }
            int i15 = AbstractC1918n8.f7869a[c1878k4M3904m.m4207s().ordinal()];
            if (i15 == 1) {
                interfaceC1942p8.mo2551f(abstractC1957r, c1795d5, c1878k4M3904m, abstractC1777c);
                return true;
            }
            if (i15 == 2) {
                interfaceC1942p8.mo2549c(abstractC1957r, c1795d5, c1878k4M3904m, abstractC1777c);
                return true;
            }
            if (i15 != 3) {
                objM4034m = AbstractC10171k5.m19430a(abstractC1957r, c1878k4M3904m.m4205q(), interfaceC1942p8.mo2555j(c1878k4M3904m));
            } else {
                int iMo4377n2 = abstractC1957r.mo4377n();
                if (c1878k4M3904m.m4195A()) {
                    C1842h4 c1842h4M4033l2 = c1878k4M3904m.m4201m().m4033l(iMo4377n2);
                    if (c1842h4M4033l2 != null) {
                        objM4034m = c1842h4M4033l2;
                    } else if (c2039x9 != null) {
                        c2039x9.m4749C(i14, iMo4377n2);
                    }
                } else {
                    objM4034m = c1878k4M3904m.m4201m().m4034m(iMo4377n2);
                }
            }
            if (c1878k4M3904m.m4213y()) {
                interfaceC1942p8.mo2554i(c1878k4M3904m, objM4034m);
                return true;
            }
            interfaceC1942p8.mo2548b(c1878k4M3904m, objM4034m);
            return true;
        }
        C2058z4 c2058z4Mo2552g2 = null;
        while (true) {
            int iMo4358D = abstractC1957r.mo4358D();
            if (iMo4358D == 0) {
                break;
            }
            if (iMo4358D == 16) {
                int iMo4359E = abstractC1957r.mo4359E();
                if (iMo4359E != 0 && (c1795d5 instanceof C1758a5)) {
                    c2058z4Mo2552g2 = interfaceC1942p8.mo2552g((C1758a5) c1795d5, c1757a4, iMo4359E);
                }
                i12 = iMo4359E;
            } else if (iMo4358D == 26) {
                if (i12 != 0 && c2058z4Mo2552g2 != null) {
                    C1795d5 c1795d6 = C1795d5.f7506b;
                }
                c1897mMo4375l = abstractC1957r.mo4375l();
            } else if (!abstractC1957r.mo4361G(iMo4358D)) {
                break;
            }
        }
        abstractC1957r.mo4368a(12);
        if (c1897mMo4375l != null && i12 != 0) {
            if (c2058z4Mo2552g2 != null) {
                C1878k4 c1878k4 = c2058z4Mo2552g2.f8349a;
                AbstractC1777c abstractC1777c2 = c2058z4Mo2552g2.f8350b;
                if (interfaceC1942p8.mo2550e(c1878k4)) {
                    interfaceC1942p8.mo2548b(c1878k4, interfaceC1942p8.mo2556k(c1897mMo4375l, c1795d5, c1878k4, abstractC1777c2));
                    return true;
                }
                C1795d5 c1795d7 = C1795d5.f7506b;
                interfaceC1942p8.mo2548b(c1878k4, new C1881k7(abstractC1777c2, c1795d5, c1897mMo4375l));
                return true;
            }
            if (c2039x9 != null) {
                int i16 = C2063z9.f8354f;
                C2051y9 c2051y9 = new C2051y9();
                C2063z9 c2063z9 = c2051y9.f8324a;
                if (c2063z9.f8358d == null) {
                    c2063z9.f8358d = new ArrayList();
                }
                c2051y9.f8324a.f8358d.add(c1897mMo4375l);
                c2039x9.m4752z(i12, c2051y9.m4763a());
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static String m19356c(String str, C1878k4 c1878k4, int i11) {
        StringBuilder sb2 = new StringBuilder(str);
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (c2007v1.m4687U()) {
            sb2.append('(');
            sb2.append(c1878k4.f7735e);
            sb2.append(')');
        } else {
            sb2.append(c2007v1.m4683Q());
        }
        if (i11 != -1) {
            sb2.append('[');
            sb2.append(i11);
            sb2.append(']');
        }
        sb2.append('.');
        return sb2.toString();
    }
}
