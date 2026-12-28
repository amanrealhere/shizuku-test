package androidx.datastore.preferences.protobuf;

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
import p192hc.AbstractC5394a;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0396s0 {

    /* JADX INFO: renamed from: a */
    public static final char[] f1725a;

    static {
        char[] cArr = new char[80];
        f1725a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m1191a(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            int i12 = 80;
            if (i11 <= 80) {
                i12 = i11;
            }
            sb2.append(f1725a, 0, i12);
            i11 -= i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1192b(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m1192b(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m1192b(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m1191a(i11, sb2);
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
            C0356f c0356f = C0356f.f1633c;
            sb2.append(AbstractC5394a.m12912a(new C0356f(((String) obj).getBytes(AbstractC0348c0.f1620a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof C0356f) {
            sb2.append(": \"");
            sb2.append(AbstractC5394a.m12912a((C0356f) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC0341a0) {
            sb2.append(" {");
            m1193c((AbstractC0341a0) obj, sb2, i11 + 2);
            sb2.append("\n");
            m1191a(i11, sb2);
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
        m1192b(sb2, i13, "key", entry.getKey());
        m1192b(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        m1191a(i11, sb2);
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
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
    public static void m1193c(AbstractC0341a0 abstractC0341a0, StringBuilder sb2, int i11) {
        int i12;
        Method method;
        Method method2;
        Object objM889e;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC0341a0.getClass().getDeclaredMethods();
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
                m1192b(sb2, i11, AbstractC6317a.m14162f(4, 0, strSubstring), AbstractC0341a0.m889e(method4, abstractC0341a0, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                m1192b(sb2, i11, AbstractC6317a.m14162f(3, 0, strSubstring), AbstractC0341a0.m889e(method3, abstractC0341a0, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM889e = AbstractC0341a0.m889e(method, abstractC0341a0, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM889e instanceof Boolean) {
                                    zEquals = !((Boolean) objM889e).booleanValue();
                                } else if (objM889e instanceof Integer) {
                                    if (((Integer) objM889e).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM889e instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM889e).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM889e instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM889e).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM889e instanceof String) {
                                    zEquals = objM889e.equals("");
                                } else if (objM889e instanceof C0356f) {
                                    zEquals = objM889e.equals(C0356f.f1633c);
                                } else if ((objM889e instanceof AbstractC0340a) ? !((objM889e instanceof Enum) && ((Enum) objM889e).ordinal() == 0) : objM889e != ((AbstractC0341a0) ((AbstractC0341a0) ((AbstractC0340a) objM889e)).mo892c(EnumC0416z.GET_DEFAULT_INSTANCE))) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC0341a0.m889e(method2, abstractC0341a0, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                m1192b(sb2, i11, strSubstring, objM889e);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM889e = AbstractC0341a0.m889e(method, abstractC0341a0, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM889e instanceof Boolean) {
                                zEquals = !((Boolean) objM889e).booleanValue();
                            } else if (objM889e instanceof Integer) {
                                if (((Integer) objM889e).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM889e instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM889e).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM889e instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM889e).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM889e instanceof String) {
                                zEquals = objM889e.equals("");
                            } else if (objM889e instanceof C0356f) {
                                zEquals = objM889e.equals(C0356f.f1633c);
                            } else if (objM889e instanceof AbstractC0340a) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC0341a0.m889e(method2, abstractC0341a0, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            m1192b(sb2, i11, strSubstring, objM889e);
                        }
                    }
                }
            }
            i12 = 3;
        }
        C0373k1 c0373k1 = abstractC0341a0.unknownFields;
        if (c0373k1 != null) {
            for (int i14 = 0; i14 < c0373k1.f1681a; i14++) {
                m1192b(sb2, i11, String.valueOf(c0373k1.f1682b[i14] >>> 3), c0373k1.f1683c[i14]);
            }
        }
    }
}
