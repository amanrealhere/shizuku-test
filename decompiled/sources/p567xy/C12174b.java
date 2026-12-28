package p567xy;

import az.C0952g;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p031b8.C1080c;
import p504vm.C10762a;
import p513vy.AbstractC10866h0;
import p513vy.C10857d;
import p513vy.C10862f0;
import p513vy.C10880s;
import p513vy.EnumC10856c0;
import p513vy.InterfaceC10883v;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import t00.C9699a;

/* JADX INFO: renamed from: xy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12174b implements InterfaceC10883v {
    /* JADX WARN: Code duplicated, block: B:169:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0089 A[EDGE_INSN: B:172:0x0089->B:24:0x0089 BREAK  A[LOOP:2: B:18:0x006d->B:22:0x007e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e A[LOOP:2: B:18:0x006d->B:22:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0176  */
    /* JADX WARN: Code duplicated, block: B:71:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:77:0x0195  */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01da  */
    @Override // p513vy.InterfaceC10883v
    /* JADX INFO: renamed from: a */
    public final Response mo2483a(C0952g c0952g) {
        C9699a c9699a;
        C9699a c9699a2;
        int i11;
        int i12;
        int length;
        boolean z9;
        int length2;
        C9699a c9699a3;
        String string;
        C10880s c10880s;
        String string2;
        System.currentTimeMillis();
        C10762a request = c0952g.f4013e;
        AbstractC6405j.m14278f(request, "request");
        C9699a c9699a4 = new C9699a(19, request, null, false);
        C10857d c10857d = (C10857d) request.f42939s;
        if (c10857d == null) {
            int i13 = C10857d.f43223n;
            C10880s c10880s2 = (C10880s) request.f42936d;
            int size = c10880s2.size();
            boolean z11 = true;
            String str = null;
            int i14 = 0;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z21 = true;
            int iM20845y = -1;
            int iM20845y2 = -1;
            int iM20845y3 = -1;
            int iM20845y4 = -1;
            while (i14 < size) {
                String strM20261f = c10880s2.m20261f(i14);
                String strM20264k = c10880s2.m20264k(i14);
                if (AbstractC12172v.m21687h(strM20261f, "Cache-Control", z11)) {
                    if (str == null) {
                        str = strM20264k;
                    }
                    i12 = 0;
                    while (i12 < strM20264k.length()) {
                        length = strM20264k.length();
                        z9 = z11;
                        length2 = i12;
                        while (true) {
                            if (length2 < length) {
                                c9699a3 = c9699a4;
                                length2 = strM20264k.length();
                                break;
                            }
                            c9699a3 = c9699a4;
                            if (AbstractC12165o.m21673t("=,;", strM20264k.charAt(length2))) {
                                break;
                            }
                            length2++;
                            c9699a4 = c9699a3;
                        }
                        String strSubstring = strM20264k.substring(i12, length2);
                        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = AbstractC12165o.m21669X(strSubstring).toString();
                        if (length2 != strM20264k.length() || strM20264k.charAt(length2) == ',' || strM20264k.charAt(length2) == ';') {
                            c10880s = c10880s2;
                            i12 = length2 + 1;
                            string2 = null;
                        } else {
                            int length3 = length2 + 1;
                            byte[] bArr = AbstractC11571b.f44690a;
                            int length4 = strM20264k.length();
                            while (true) {
                                if (length3 >= length4) {
                                    length3 = strM20264k.length();
                                    break;
                                }
                                char cCharAt = strM20264k.charAt(length3);
                                int i15 = length4;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                                length4 = i15;
                            }
                            if (length3 >= strM20264k.length() || strM20264k.charAt(length3) != '\"') {
                                int length5 = strM20264k.length();
                                int length6 = length3;
                                while (true) {
                                    if (length6 >= length5) {
                                        c10880s = c10880s2;
                                        length6 = strM20264k.length();
                                        break;
                                    }
                                    int i16 = length5;
                                    c10880s = c10880s2;
                                    if (AbstractC12165o.m21673t(",;", strM20264k.charAt(length6))) {
                                        break;
                                    }
                                    length6++;
                                    length5 = i16;
                                    c10880s2 = c10880s;
                                }
                                String strSubstring2 = strM20264k.substring(length3, length6);
                                AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string2 = AbstractC12165o.m21669X(strSubstring2).toString();
                                i12 = length6;
                            } else {
                                int i17 = length3 + 1;
                                int iM21679z = AbstractC12165o.m21679z(strM20264k, '\"', i17, 4);
                                string2 = strM20264k.substring(i17, iM21679z);
                                AbstractC6405j.m14277e(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                i12 = iM21679z + 1;
                                c10880s = c10880s2;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z12 = z11;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z13 = z11;
                        } else {
                            if ("max-age".equalsIgnoreCase(string)) {
                                iM20845y = AbstractC11571b.m20845y(-1, string2);
                            } else if ("s-maxage".equalsIgnoreCase(string)) {
                                iM20845y2 = AbstractC11571b.m20845y(-1, string2);
                            } else if ("private".equalsIgnoreCase(string)) {
                                z11 = z9;
                                z14 = z11;
                            } else if ("public".equalsIgnoreCase(string)) {
                                z11 = z9;
                                z15 = z11;
                            } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                z11 = z9;
                                z16 = z11;
                            } else if ("max-stale".equalsIgnoreCase(string)) {
                                iM20845y3 = AbstractC11571b.m20845y(EnumC1814f0.EDITION_MAX_VALUE, string2);
                            } else if ("min-fresh".equalsIgnoreCase(string)) {
                                iM20845y4 = AbstractC11571b.m20845y(-1, string2);
                            } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                z11 = z9;
                                z17 = z11;
                            } else if ("no-transform".equalsIgnoreCase(string)) {
                                z11 = z9;
                                z18 = z11;
                            } else {
                                z11 = z9;
                                if ("immutable".equalsIgnoreCase(string)) {
                                    z19 = z11;
                                }
                            }
                            z11 = z9;
                        }
                        c9699a4 = c9699a3;
                        c10880s2 = c10880s;
                    }
                    i14++;
                    z11 = z11;
                    c9699a4 = c9699a4;
                    c10880s2 = c10880s2;
                } else {
                    if (AbstractC12172v.m21687h(strM20261f, "Pragma", z11)) {
                    }
                    i14++;
                    z11 = z11;
                    c9699a4 = c9699a4;
                    c10880s2 = c10880s2;
                }
                z21 = false;
                i12 = 0;
                while (i12 < strM20264k.length()) {
                    length = strM20264k.length();
                    z9 = z11;
                    length2 = i12;
                    while (true) {
                        if (length2 < length) {
                            c9699a3 = c9699a4;
                            length2 = strM20264k.length();
                            break;
                        }
                        c9699a3 = c9699a4;
                        if (AbstractC12165o.m21673t("=,;", strM20264k.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        c9699a4 = c9699a3;
                    }
                    String strSubstring3 = strM20264k.substring(i12, length2);
                    AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = AbstractC12165o.m21669X(strSubstring3).toString();
                    if (length2 != strM20264k.length()) {
                        c10880s = c10880s2;
                        i12 = length2 + 1;
                        string2 = null;
                    } else {
                        c10880s = c10880s2;
                        i12 = length2 + 1;
                        string2 = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z11 = z9;
                        z12 = z11;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z11 = z9;
                        z13 = z11;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iM20845y = AbstractC11571b.m20845y(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iM20845y2 = AbstractC11571b.m20845y(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z14 = z11;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z15 = z11;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z16 = z11;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iM20845y3 = AbstractC11571b.m20845y(EnumC1814f0.EDITION_MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iM20845y4 = AbstractC11571b.m20845y(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z17 = z11;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z11 = z9;
                            z18 = z11;
                        } else {
                            z11 = z9;
                            if ("immutable".equalsIgnoreCase(string)) {
                                z19 = z11;
                            }
                        }
                        z11 = z9;
                    }
                    c9699a4 = c9699a3;
                    c10880s2 = c10880s;
                }
                i14++;
                z11 = z11;
                c9699a4 = c9699a4;
                c10880s2 = c10880s2;
            }
            c9699a = c9699a4;
            C10857d c10857d2 = new C10857d(z12, z13, iM20845y, iM20845y2, z14, z15, z16, iM20845y3, iM20845y4, z17, z18, z19, !z21 ? null : str);
            request.f42939s = c10857d2;
            c10857d = c10857d2;
        } else {
            c9699a = c9699a4;
        }
        if (c10857d.f43233j) {
            Object obj = null;
            c9699a2 = new C9699a(19, obj, obj, false);
        } else {
            c9699a2 = c9699a;
        }
        C10762a c10762a = (C10762a) c9699a2.f40026b;
        Response response = (Response) c9699a2.f40027c;
        if (c10762a == null && response == null) {
            C1080c c1080c = new C1080c(2);
            EnumC10856c0 protocol = EnumC10856c0.HTTP_1_1;
            AbstractC6405j.m14278f(protocol, "protocol");
            return new Response(request, protocol, "Unsatisfiable Request (only-if-cached)", 504, null, c1080c.m2691e(), AbstractC11571b.f44692c, null, null, null, -1L, System.currentTimeMillis(), null);
        }
        if (c10762a == null) {
            AbstractC6405j.m14275c(response);
            C10862f0 c10862f0M16617e = response.m16617e();
            Response responseM21697a = C12173a.m21697a(response);
            C10862f0.m20245b("cacheResponse", responseM21697a);
            c10862f0M16617e.f43248i = responseM21697a;
            return c10862f0M16617e.m20246a();
        }
        Response responseM2497b = c0952g.m2497b(c10762a);
        if (response != null) {
            if (responseM2497b.f32778d == 304) {
                C10862f0 c10862f0M16617e2 = response.m16617e();
                C10880s c10880s3 = response.f32780f;
                C10880s c10880s4 = responseM2497b.f32780f;
                ArrayList arrayList = new ArrayList(20);
                int size2 = c10880s3.size();
                int i18 = 0;
                while (i18 < size2) {
                    String name = c10880s3.m20261f(i18);
                    int i19 = size2;
                    String value = c10880s3.m20264k(i18);
                    C10880s c10880s5 = c10880s3;
                    if ("Warning".equalsIgnoreCase(name)) {
                        i11 = i18;
                        if (AbstractC12172v.m21694o(value, "1", false)) {
                        }
                        i18 = i11 + 1;
                        size2 = i19;
                        c10880s3 = c10880s5;
                    } else {
                        i11 = i18;
                    }
                    if ("Content-Length".equalsIgnoreCase(name) || "Content-Encoding".equalsIgnoreCase(name) || "Content-Type".equalsIgnoreCase(name) || !C12173a.m21698b(name) || c10880s4.m20260e(name) == null) {
                        AbstractC6405j.m14278f(name, "name");
                        AbstractC6405j.m14278f(value, "value");
                        arrayList.add(name);
                        arrayList.add(AbstractC12165o.m21669X(value).toString());
                    }
                    i18 = i11 + 1;
                    size2 = i19;
                    c10880s3 = c10880s5;
                }
                int size3 = c10880s4.size();
                for (int i21 = 0; i21 < size3; i21++) {
                    String name2 = c10880s4.m20261f(i21);
                    if (!"Content-Length".equalsIgnoreCase(name2) && !"Content-Encoding".equalsIgnoreCase(name2) && !"Content-Type".equalsIgnoreCase(name2) && C12173a.m21698b(name2)) {
                        String value2 = c10880s4.m20264k(i21);
                        AbstractC6405j.m14278f(name2, "name");
                        AbstractC6405j.m14278f(value2, "value");
                        arrayList.add(name2);
                        arrayList.add(AbstractC12165o.m21669X(value2).toString());
                    }
                }
                c10862f0M16617e2.f43245f = new C10880s((String[]) arrayList.toArray(new String[0])).m20263j();
                c10862f0M16617e2.f43250k = responseM2497b.f32772Q;
                c10862f0M16617e2.f43251l = responseM2497b.f32773X;
                Response responseM21697a2 = C12173a.m21697a(response);
                C10862f0.m20245b("cacheResponse", responseM21697a2);
                c10862f0M16617e2.f43248i = responseM21697a2;
                Response responseM21697a3 = C12173a.m21697a(responseM2497b);
                C10862f0.m20245b("networkResponse", responseM21697a3);
                c10862f0M16617e2.f43247h = responseM21697a3;
                c10862f0M16617e2.m20246a();
                AbstractC10866h0 abstractC10866h0 = responseM2497b.f32781s;
                AbstractC6405j.m14275c(abstractC10866h0);
                abstractC10866h0.close();
                AbstractC6405j.m14275c(null);
                throw null;
            }
            AbstractC10866h0 abstractC10866h1 = response.f32781s;
            if (abstractC10866h1 != null) {
                AbstractC11571b.m20824d(abstractC10866h1);
            }
        }
        C10862f0 c10862f0M16617e3 = responseM2497b.m16617e();
        Response responseM21697a4 = C12173a.m21697a(response);
        C10862f0.m20245b("cacheResponse", responseM21697a4);
        c10862f0M16617e3.f43248i = responseM21697a4;
        Response responseM21697a5 = C12173a.m21697a(responseM2497b);
        C10862f0.m20245b("networkResponse", responseM21697a5);
        c10862f0M16617e3.f43247h = responseM21697a5;
        return c10862f0M16617e3.m20246a();
    }
}
