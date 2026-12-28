package com.sec.spac.shaded.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.c1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3436c1 {

    /* JADX INFO: renamed from: a */
    public static final char[] f19171a;

    static {
        char[] cArr = new char[80];
        f19171a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m10449a(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            int i12 = 80;
            if (i11 <= 80) {
                i12 = i11;
            }
            sb2.append(f19171a, 0, i12);
            i11 -= i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10450b(StringBuilder sb2, int i11, String str, Object obj) {
        String strReplace;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m10450b(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m10450b(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m10449a(i11, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i12 = 1; i12 < str.length(); i12++) {
                char cCharAt = str.charAt(i12);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof AbstractC3458i) {
                sb2.append(": \"");
                sb2.append(C3453g2.m10557o(((AbstractC3458i) obj).m10584v()));
                sb2.append('\"');
                return;
            }
            if (obj instanceof AbstractC3455h0) {
                sb2.append(" {");
                m10451c((AbstractC3455h0) obj, sb2, i11 + 2);
                sb2.append("\n");
                m10449a(i11, sb2);
                sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb2.append(": ");
                sb2.append(obj);
                return;
            }
            sb2.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i13 = i11 + 2;
            m10450b(sb2, i13, "key", entry.getKey());
            m10450b(sb2, i13, "value", entry.getValue());
            sb2.append("\n");
            m10449a(i11, sb2);
            sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            return;
        }
        sb2.append(": \"");
        String strReplace2 = (String) obj;
        boolean z9 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (int i14 = 0; i14 < strReplace2.length(); i14++) {
            char cCharAt2 = strReplace2.charAt(i14);
            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                strReplace = C3453g2.m10557o(strReplace2.getBytes(StandardCharsets.UTF_8));
                sb2.append(strReplace);
                sb2.append('\"');
            } else {
                if (cCharAt2 == '\"') {
                    z12 = true;
                } else if (cCharAt2 == '\'') {
                    z11 = true;
                } else if (cCharAt2 == '\\') {
                    z9 = true;
                }
            }
        }
        if (z9) {
            strReplace2 = strReplace2.replace("\\", "\\\\");
        }
        strReplace = z11 ? strReplace2.replace("'", "\\'") : strReplace2;
        if (z12) {
            strReplace = strReplace.replace("\"", "\\\"");
        }
        sb2.append(strReplace);
        sb2.append('\"');
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x0204  */
    /* JADX WARN: Code duplicated, block: B:126:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cf  */
    /* JADX INFO: renamed from: c */
    public static void m10451c(AbstractC3455h0 abstractC3455h0, StringBuilder sb2, int i11) {
        int i12;
        Method method;
        Method method2;
        Object objM10569i;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC3455h0.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i12 = 3;
            if (i13 >= length) {
                break;
            }
            Method method5 = declaredMethods[i13];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i12);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method4 = (Method) entry.getValue()) != null && method4.getReturnType().equals(List.class)) {
                m10450b(sb2, i11, AbstractC6317a.m14162f(4, 0, strSubstring), AbstractC3455h0.m10569i(method4, abstractC3455h0, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                m10450b(sb2, i11, AbstractC6317a.m14162f(3, 0, strSubstring), AbstractC3455h0.m10569i(method3, abstractC3455h0, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM10569i = AbstractC3455h0.m10569i(method, abstractC3455h0, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM10569i instanceof Boolean) {
                                    zEquals = !((Boolean) objM10569i).booleanValue();
                                } else if (objM10569i instanceof Integer) {
                                    if (((Integer) objM10569i).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM10569i instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM10569i).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM10569i instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM10569i).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM10569i instanceof String) {
                                    zEquals = objM10569i.equals("");
                                } else if (objM10569i instanceof AbstractC3458i) {
                                    zEquals = objM10569i.equals(AbstractC3458i.f19210b);
                                } else if ((objM10569i instanceof AbstractC3426a) ? !((objM10569i instanceof Enum) && ((Enum) objM10569i).ordinal() == 0) : objM10569i != ((AbstractC3455h0) ((AbstractC3455h0) ((AbstractC3426a) objM10569i)).mo2151g(EnumC3451g0.GET_DEFAULT_INSTANCE))) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC3455h0.m10569i(method2, abstractC3455h0, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                m10450b(sb2, i11, strSubstring, objM10569i);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM10569i = AbstractC3455h0.m10569i(method, abstractC3455h0, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM10569i instanceof Boolean) {
                                zEquals = !((Boolean) objM10569i).booleanValue();
                            } else if (objM10569i instanceof Integer) {
                                if (((Integer) objM10569i).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM10569i instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM10569i).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM10569i instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM10569i).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM10569i instanceof String) {
                                zEquals = objM10569i.equals("");
                            } else if (objM10569i instanceof AbstractC3458i) {
                                zEquals = objM10569i.equals(AbstractC3458i.f19210b);
                            } else if (objM10569i instanceof AbstractC3426a) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC3455h0.m10569i(method2, abstractC3455h0, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            m10450b(sb2, i11, strSubstring, objM10569i);
                        }
                    }
                }
            }
            i12 = 3;
        }
        C3429a2 c3429a2 = abstractC3455h0.unknownFields;
        if (c3429a2 != null) {
            for (int i14 = 0; i14 < c3429a2.f19159a; i14++) {
                m10450b(sb2, i11, String.valueOf(c3429a2.f19160b[i14] >>> 3), c3429a2.f19161c[i14]);
            }
        }
    }
}
