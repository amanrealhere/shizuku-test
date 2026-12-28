package com.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import je.C6146a;
import p474u9.AbstractC10149i5;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.r9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1967r9 {

    /* JADX INFO: renamed from: c */
    public static final C1967r9 f8048c;

    /* JADX INFO: renamed from: a */
    public final C2003u9 f8049a;

    /* JADX INFO: renamed from: b */
    public final C1795d5 f8050b;

    static {
        int i11 = C2003u9.f8140a;
        f8048c = new C1967r9(AbstractC1991t9.f8111a, C1795d5.m3988a());
    }

    public C1967r9(C2003u9 c2003u9, C1795d5 c1795d5) {
        this.f8049a = c2003u9;
        this.f8050b = c1795d5;
    }

    /* JADX INFO: renamed from: d */
    public static void m4564d(int i11, int i12, List list, C6146a c6146a) {
        int iMo4358D;
        for (Object obj : list) {
            c6146a.m13930j(String.valueOf(i11));
            c6146a.m13930j(": ");
            int i13 = i12 & 7;
            if (i13 == 0) {
                long jLongValue = ((Long) obj).longValue();
                Logger logger = AbstractC1979s9.f8084a;
                c6146a.m13930j(jLongValue >= 0 ? Long.toString(jLongValue) : BigInteger.valueOf(jLongValue & Long.MAX_VALUE).setBit(63).toString());
            } else if (i13 == 1) {
                c6146a.m13930j(String.format(null, "0x%016x", (Long) obj));
            } else if (i13 == 2) {
                try {
                    ByteString byteString = (ByteString) obj;
                    C2039x9 c2039x9M3946j = C1776ba.m3946j();
                    try {
                        try {
                            AbstractC1957r abstractC1957rMo3847x = byteString.mo3847x();
                            do {
                                iMo4358D = abstractC1957rMo3847x.mo4358D();
                                if (iMo4358D == 0) {
                                    break;
                                }
                            } while (c2039x9M3946j.m4747A(iMo4358D, abstractC1957rMo3847x));
                            abstractC1957rMo3847x.mo4368a(0);
                            C1776ba c1776baM4750m = c2039x9M3946j.mo3874z();
                            c6146a.m13930j("{");
                            c6146a.m13926d();
                            ((StringBuilder) c6146a.f27440c).append("  ");
                            m4565e(c1776baM4750m, c6146a);
                            c6146a.m13929i();
                            c6146a.m13930j(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
                        } catch (C1760a7 e2) {
                            throw e2;
                        }
                    } catch (IOException e11) {
                        throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e11);
                    }
                } catch (C1760a7 unused) {
                    c6146a.m13930j("\"");
                    Logger logger2 = AbstractC1979s9.f8084a;
                    c6146a.m13930j(AbstractC10149i5.m19392a((ByteString) obj));
                    c6146a.m13930j("\"");
                }
            } else if (i13 == 3) {
                m4565e((C1776ba) obj, c6146a);
            } else {
                if (i13 != 5) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Bad tag: "));
                }
                c6146a.m13930j(String.format(null, "0x%08x", (Integer) obj));
            }
            c6146a.m13926d();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4565e(C1776ba c1776ba, C6146a c6146a) {
        if (c1776ba.f7467a.isEmpty()) {
            return;
        }
        TreeMap treeMap = c1776ba.f7467a;
        for (Map.Entry entry : (treeMap.isEmpty() ? Collections.EMPTY_MAP : (Map) treeMap.clone()).entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            C2063z9 c2063z9 = (C2063z9) entry.getValue();
            m4564d(iIntValue, 0, c2063z9.f8355a, c6146a);
            m4564d(iIntValue, 5, c2063z9.f8356b, c6146a);
            m4564d(iIntValue, 1, c2063z9.f8357c, c6146a);
            m4564d(iIntValue, 2, c2063z9.f8358d, c6146a);
            for (C1776ba c1776ba2 : c2063z9.f8359e) {
                c6146a.m13930j(((Integer) entry.getKey()).toString());
                c6146a.m13930j(" {");
                c6146a.m13926d();
                ((StringBuilder) c6146a.f27440c).append("  ");
                m4565e(c1776ba2, c6146a);
                c6146a.m13929i();
                c6146a.m13930j(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
                c6146a.m13926d();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4566a(InterfaceC1906m8 interfaceC1906m8, C6146a c6146a) {
        if (interfaceC1906m8.mo3893g().f7411e.equals("google.protobuf.Any")) {
            C1757a4 c1757a4Mo3893g = interfaceC1906m8.mo3893g();
            C1878k4 c1878k4M3904m = c1757a4Mo3893g.m3904m(1);
            C1878k4 c1878k4M3904m2 = c1757a4Mo3893g.m3904m(2);
            if (c1878k4M3904m != null && c1878k4M3904m.m4207s() == EnumC1866j4.STRING && c1878k4M3904m2 != null && c1878k4M3904m2.m4207s() == EnumC1866j4.BYTES) {
                String str = (String) interfaceC1906m8.mo4226o(c1878k4M3904m);
                if (!str.isEmpty()) {
                    Object objMo4226o = interfaceC1906m8.mo4226o(c1878k4M3904m2);
                    try {
                        this.f8049a.getClass();
                        String[] strArrSplit = str.split("/");
                        if (strArrSplit.length <= 1) {
                            throw new C1760a7("Invalid type url found: ".concat(str));
                        }
                        C1757a4 c1757a4 = (C1757a4) Collections.EMPTY_MAP.get(strArrSplit[strArrSplit.length - 1]);
                        if (c1757a4 != null) {
                            C1998u4 c1998u4 = new C1998u4(C2010v4.m4710D(c1757a4).f8170b);
                            c1998u4.m3864K((ByteString) objMo4226o, this.f8050b);
                            c6146a.m13930j("[");
                            c6146a.m13930j(str);
                            c6146a.m13930j("] {");
                            c6146a.m13926d();
                            ((StringBuilder) c6146a.f27440c).append("  ");
                            m4566a(c1998u4, c6146a);
                            c6146a.m13929i();
                            c6146a.m13930j(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
                            c6146a.m13926d();
                            return;
                        }
                    } catch (C1760a7 unused) {
                    }
                }
            }
        }
        for (Map.Entry entry : interfaceC1906m8.mo4227u().entrySet()) {
            C1878k4 c1878k4 = (C1878k4) entry.getKey();
            Object value = entry.getValue();
            if (c1878k4.m4209u()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (List) value) {
                    C1955q9 c1955q9 = new C1955q9();
                    c1955q9.f8020a = obj;
                    ((C1878k4) c1878k4.m4206r().m3905n().get(0)).m4203o();
                    arrayList.add(c1955q9);
                }
                Collections.sort(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m4567b(c1878k4, ((C1955q9) it.next()).f8020a, c6146a);
                }
            } else if (c1878k4.m4213y()) {
                Iterator it2 = ((List) value).iterator();
                while (it2.hasNext()) {
                    m4567b(c1878k4, it2.next(), c6146a);
                }
            } else {
                m4567b(c1878k4, value, c6146a);
            }
        }
        m4565e(interfaceC1906m8.mo4225n(), c6146a);
    }

    /* JADX INFO: renamed from: b */
    public final void m4567b(C1878k4 c1878k4, Object obj, C6146a c6146a) {
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (c2007v1.m4687U()) {
            c6146a.m13930j("[");
            if (c1878k4.f7728M.m3908q().f8075e && c1878k4.m4207s() == EnumC1866j4.MESSAGE && c1878k4.m4210v() && c1878k4.m4202n() == c1878k4.m4206r()) {
                c6146a.m13930j(c1878k4.m4206r().f7411e);
            } else {
                c6146a.m13930j(c1878k4.f7735e);
            }
            c6146a.m13930j("]");
        } else if (c1878k4.m4207s() == EnumC1866j4.GROUP && c1878k4.m4206r().f7409c.m3997N().toLowerCase().equals(c2007v1.m4683Q()) && c1878k4.m4206r().f7412f == c1878k4.f7736f && (!c2007v1.m4687U() ? c1878k4.m4206r().f7414s != c1878k4.f7728M : c1878k4.m4206r().f7414s != c1878k4.m4202n())) {
            c6146a.m13930j(c1878k4.m4206r().f7409c.m3997N());
        } else {
            c6146a.m13930j(c2007v1.m4683Q());
        }
        EnumC1854i4 enumC1854i4M4203o = c1878k4.m4203o();
        EnumC1854i4 enumC1854i4 = EnumC1854i4.MESSAGE;
        if (enumC1854i4M4203o == enumC1854i4) {
            c6146a.m13930j(" {");
            c6146a.m13926d();
            ((StringBuilder) c6146a.f27440c).append("  ");
        } else {
            c6146a.m13930j(": ");
        }
        switch (AbstractC1931o9.f7903b[c1878k4.m4207s().ordinal()]) {
            case 1:
            case 2:
            case 3:
                c6146a.m13930j(((Integer) obj).toString());
                break;
            case 4:
            case 5:
            case 6:
                c6146a.m13930j(((Long) obj).toString());
                break;
            case 7:
                c6146a.m13930j(((Boolean) obj).toString());
                break;
            case 8:
                c6146a.m13930j(((Float) obj).toString());
                break;
            case 9:
                c6146a.m13930j(((Double) obj).toString());
                break;
            case 10:
            case 11:
                int iIntValue = ((Integer) obj).intValue();
                Logger logger = AbstractC1979s9.f8084a;
                c6146a.m13930j(iIntValue >= 0 ? Integer.toString(iIntValue) : Long.toString(((long) iIntValue) & SeslTokenColorPrimitives.basic_token_gray_white));
                break;
            case 12:
            case 13:
                long jLongValue = ((Long) obj).longValue();
                Logger logger2 = AbstractC1979s9.f8084a;
                c6146a.m13930j(jLongValue >= 0 ? Long.toString(jLongValue) : BigInteger.valueOf(jLongValue & Long.MAX_VALUE).setBit(63).toString());
                break;
            case 14:
                c6146a.m13930j("\"");
                C1897m c1897m = ByteString.f7388b;
                c6146a.m13930j(AbstractC10149i5.m19392a(new C1897m(((String) obj).getBytes(AbstractC2048y6.f8318a))));
                c6146a.m13930j("\"");
                break;
            case 15:
                c6146a.m13930j("\"");
                if (obj instanceof ByteString) {
                    Logger logger3 = AbstractC1979s9.f8084a;
                    c6146a.m13930j(AbstractC10149i5.m19392a((ByteString) obj));
                } else {
                    Logger logger4 = AbstractC1979s9.f8084a;
                    c6146a.m13930j(AbstractC10149i5.m19393b(new C2001u7(8, (byte[]) obj)));
                }
                c6146a.m13930j("\"");
                break;
            case 16:
                c6146a.m13930j(((C1842h4) obj).f7613c.m4547N());
                break;
            case 17:
            case 18:
                m4566a((InterfaceC1906m8) obj, c6146a);
                break;
        }
        if (c1878k4.m4203o() == enumC1854i4) {
            c6146a.m13929i();
            c6146a.m13930j(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        }
        c6146a.m13926d();
    }

    /* JADX INFO: renamed from: c */
    public final String m4568c(InterfaceC1906m8 interfaceC1906m8) {
        try {
            StringBuilder sb2 = new StringBuilder();
            Logger logger = AbstractC1979s9.f8084a;
            m4566a(interfaceC1906m8, new C6146a(sb2));
            return sb2.toString();
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }
}
