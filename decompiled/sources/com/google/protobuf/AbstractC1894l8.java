package com.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10149i5;

/* JADX INFO: renamed from: com.google.protobuf.l8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1894l8 {

    /* JADX INFO: renamed from: a */
    public static final char[] f7802a;

    static {
        char[] cArr = new char[80];
        f7802a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m4282a(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            int i12 = 80;
            if (i11 <= 80) {
                i12 = i11;
            }
            sb2.append(f7802a, 0, i12);
            i11 -= i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4283b(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m4283b(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m4283b(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m4282a(i11, sb2);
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
        if (obj instanceof String) {
            sb2.append(": \"");
            C1897m c1897m = ByteString.f7388b;
            sb2.append(AbstractC10149i5.m19392a(new C1897m(((String) obj).getBytes(AbstractC2048y6.f8318a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof ByteString) {
            sb2.append(": \"");
            sb2.append(AbstractC10149i5.m19392a((ByteString) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC1940p6) {
            sb2.append(" {");
            m4284c((AbstractC1940p6) obj, sb2, i11 + 2);
            sb2.append("\n");
            m4282a(i11, sb2);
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
        m4283b(sb2, i13, "key", entry.getKey());
        m4283b(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        m4282a(i11, sb2);
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fe  */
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
    public static void m4284c(AbstractC1940p6 abstractC1940p6, StringBuilder sb2, int i11) {
        int i12;
        Method method;
        Method method2;
        Object objM4457A;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC1940p6.getClass().getDeclaredMethods();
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
                m4283b(sb2, i11, AbstractC6317a.m14162f(4, 0, strSubstring), AbstractC1940p6.m4457A(method4, abstractC1940p6, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                m4283b(sb2, i11, AbstractC6317a.m14162f(3, 0, strSubstring), AbstractC1940p6.m4457A(method3, abstractC1940p6, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM4457A = AbstractC1940p6.m4457A(method, abstractC1940p6, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM4457A instanceof Boolean) {
                                    zEquals = !((Boolean) objM4457A).booleanValue();
                                } else if (objM4457A instanceof Integer) {
                                    if (((Integer) objM4457A).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM4457A instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM4457A).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM4457A instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM4457A).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM4457A instanceof String) {
                                    zEquals = objM4457A.equals("");
                                } else if (objM4457A instanceof ByteString) {
                                    zEquals = objM4457A.equals(ByteString.f7388b);
                                } else if ((objM4457A instanceof InterfaceC1870j8) ? !((objM4457A instanceof Enum) && ((Enum) objM4457A).ordinal() == 0) : objM4457A != ((InterfaceC1870j8) objM4457A).mo3881a()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC1940p6.m4457A(method2, abstractC1940p6, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                m4283b(sb2, i11, strSubstring, objM4457A);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM4457A = AbstractC1940p6.m4457A(method, abstractC1940p6, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM4457A instanceof Boolean) {
                                zEquals = !((Boolean) objM4457A).booleanValue();
                            } else if (objM4457A instanceof Integer) {
                                if (((Integer) objM4457A).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM4457A instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM4457A).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM4457A instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM4457A).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM4457A instanceof String) {
                                zEquals = objM4457A.equals("");
                            } else if (objM4457A instanceof ByteString) {
                                zEquals = objM4457A.equals(ByteString.f7388b);
                            } else if (objM4457A instanceof InterfaceC1870j8) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC1940p6.m4457A(method2, abstractC1940p6, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            m4283b(sb2, i11, strSubstring, objM4457A);
                        }
                    }
                }
            }
            i12 = 3;
        }
        C1788ca c1788ca = abstractC1940p6.unknownFields;
        if (c1788ca != null) {
            for (int i14 = 0; i14 < c1788ca.f7483a; i14++) {
                m4283b(sb2, i11, String.valueOf(c1788ca.f7484b[i14] >>> 3), c1788ca.f7485c[i14]);
            }
        }
    }
}
