package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0355e1 {

    /* JADX INFO: renamed from: a */
    public static final Class f1630a;

    /* JADX INFO: renamed from: b */
    public static final C0376l1 f1631b;

    /* JADX INFO: renamed from: c */
    public static final C0376l1 f1632c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0376l1 c0376l1 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f1630a = cls;
        try {
            C0342a1 c0342a2 = C0342a1.f1611c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c0376l1 = (C0376l1) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f1631b = c0376l1;
        f1632c = new C0376l1();
    }

    /* JADX INFO: renamed from: A */
    public static void m923A(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                long jLongValue = ((Long) list.get(i12)).longValue();
                c0377m.m1126F(i11, (jLongValue >> 63) ^ (jLongValue << 1));
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1120l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            long jLongValue2 = ((Long) list.get(i13)).longValue();
            iM1120l += C0377m.m1120l((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0377m.m1125E(iM1120l);
        while (i12 < list.size()) {
            long jLongValue3 = ((Long) list.get(i12)).longValue();
            c0377m.m1127G((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i12++;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m924B(int i11, List list, C0375l0 c0375l0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0375l0.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((C0377m) c0375l0.f1688a).m1121A(i11, (String) list.get(i12));
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m925C(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1124D(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1119k = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM1119k += C0377m.m1119k(((Integer) list.get(i13)).intValue());
        }
        c0377m.m1125E(iM1119k);
        while (i12 < list.size()) {
            c0377m.m1125E(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m926D(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1126F(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1120l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM1120l += C0377m.m1120l(((Long) list.get(i13)).longValue());
        }
        c0377m.m1125E(iM1120l);
        while (i12 < list.size()) {
            c0377m.m1127G(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m927a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1120l = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM1120l += C0377m.m1120l(((Integer) list.get(i11)).intValue());
        }
        return iM1120l;
    }

    /* JADX INFO: renamed from: b */
    public static int m928b(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0377m.m1118j(i11) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m929c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0377m.m1118j(i11) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m930d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1120l = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM1120l += C0377m.m1120l(((Integer) list.get(i11)).intValue());
        }
        return iM1120l;
    }

    /* JADX INFO: renamed from: e */
    public static int m931e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1120l = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM1120l += C0377m.m1120l(((Long) list.get(i11)).longValue());
        }
        return iM1120l;
    }

    /* JADX INFO: renamed from: f */
    public static int m932f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1119k = 0;
        for (int i11 = 0; i11 < size; i11++) {
            int iIntValue = ((Integer) list.get(i11)).intValue();
            iM1119k += C0377m.m1119k((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM1119k;
    }

    /* JADX INFO: renamed from: g */
    public static int m933g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1120l = 0;
        for (int i11 = 0; i11 < size; i11++) {
            long jLongValue = ((Long) list.get(i11)).longValue();
            iM1120l += C0377m.m1120l((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM1120l;
    }

    /* JADX INFO: renamed from: h */
    public static int m934h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1119k = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM1119k += C0377m.m1119k(((Integer) list.get(i11)).intValue());
        }
        return iM1119k;
    }

    /* JADX INFO: renamed from: i */
    public static int m935i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM1120l = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM1120l += C0377m.m1120l(((Long) list.get(i11)).longValue());
        }
        return iM1120l;
    }

    /* JADX INFO: renamed from: j */
    public static Object m936j(Object obj, int i11, InterfaceC0345b0 interfaceC0345b0, Object obj2, C0376l1 c0376l1) {
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static void m937k(C0376l1 c0376l1, Object obj, Object obj2) {
        c0376l1.getClass();
        AbstractC0341a0 abstractC0341a0 = (AbstractC0341a0) obj;
        C0373k1 c0373k1 = abstractC0341a0.unknownFields;
        C0373k1 c0373k2 = ((AbstractC0341a0) obj2).unknownFields;
        C0373k1 c0373k3 = C0373k1.f1680f;
        if (!c0373k3.equals(c0373k2)) {
            if (c0373k3.equals(c0373k1)) {
                int i11 = c0373k1.f1681a + c0373k2.f1681a;
                int[] iArrCopyOf = Arrays.copyOf(c0373k1.f1682b, i11);
                System.arraycopy(c0373k2.f1682b, 0, iArrCopyOf, c0373k1.f1681a, c0373k2.f1681a);
                Object[] objArrCopyOf = Arrays.copyOf(c0373k1.f1683c, i11);
                System.arraycopy(c0373k2.f1683c, 0, objArrCopyOf, c0373k1.f1681a, c0373k2.f1681a);
                c0373k1 = new C0373k1(i11, iArrCopyOf, objArrCopyOf, true);
            } else {
                c0373k1.getClass();
                if (!c0373k2.equals(c0373k3)) {
                    if (!c0373k1.f1685e) {
                        throw new UnsupportedOperationException();
                    }
                    int i12 = c0373k1.f1681a + c0373k2.f1681a;
                    c0373k1.m1108a(i12);
                    System.arraycopy(c0373k2.f1682b, 0, c0373k1.f1682b, c0373k1.f1681a, c0373k2.f1681a);
                    System.arraycopy(c0373k2.f1683c, 0, c0373k1.f1683c, c0373k1.f1681a, c0373k2.f1681a);
                    c0373k1.f1681a = i12;
                }
            }
        }
        abstractC0341a0.unknownFields = c0373k1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m938l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m939m(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1138q(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Boolean) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13++;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1136o(((Boolean) list.get(i12)).booleanValue() ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m940n(int i11, List list, C0375l0 c0375l0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0375l0.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((C0377m) c0375l0.f1688a).m1139r(i11, (C0356f) list.get(i12));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m941o(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                double dDoubleValue = ((Double) list.get(i12)).doubleValue();
                c0377m.getClass();
                c0377m.m1143v(i11, Double.doubleToRawLongBits(dDoubleValue));
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Double) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 8;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1144w(Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
            i12++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m942p(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1145x(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1120l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM1120l += C0377m.m1120l(((Integer) list.get(i13)).intValue());
        }
        c0377m.m1125E(iM1120l);
        while (i12 < list.size()) {
            c0377m.m1146y(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m943q(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1141t(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Integer) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 4;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1142u(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m944r(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1143v(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Long) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 8;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1144w(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m945s(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                float fFloatValue = ((Float) list.get(i12)).floatValue();
                c0377m.getClass();
                c0377m.m1141t(i11, Float.floatToRawIntBits(fFloatValue));
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Float) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 4;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1142u(Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
            i12++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m946t(int i11, List list, C0375l0 c0375l0, InterfaceC0352d1 interfaceC0352d1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0375l0.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            c0375l0.m1113b(i11, list.get(i12), interfaceC0352d1);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m947u(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1145x(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1120l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM1120l += C0377m.m1120l(((Integer) list.get(i13)).intValue());
        }
        c0377m.m1125E(iM1120l);
        while (i12 < list.size()) {
            c0377m.m1146y(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m948v(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1126F(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1120l = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM1120l += C0377m.m1120l(((Long) list.get(i13)).longValue());
        }
        c0377m.m1125E(iM1120l);
        while (i12 < list.size()) {
            c0377m.m1127G(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m949w(int i11, List list, C0375l0 c0375l0, InterfaceC0352d1 interfaceC0352d1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0375l0.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((C0377m) c0375l0.f1688a).m1147z(i11, (AbstractC0340a) list.get(i12), interfaceC0352d1);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m950x(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1141t(i11, ((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Integer) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 4;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1142u(((Integer) list.get(i12)).intValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m951y(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                c0377m.m1143v(i11, ((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Long) list.get(i14)).getClass();
            Logger logger = C0377m.f1689f;
            i13 += 8;
        }
        c0377m.m1125E(i13);
        while (i12 < list.size()) {
            c0377m.m1144w(((Long) list.get(i12)).longValue());
            i12++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m952z(int i11, List list, C0375l0 c0375l0, boolean z9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        int i12 = 0;
        if (!z9) {
            while (i12 < list.size()) {
                int iIntValue = ((Integer) list.get(i12)).intValue();
                c0377m.m1124D(i11, (iIntValue >> 31) ^ (iIntValue << 1));
                i12++;
            }
            return;
        }
        c0377m.m1123C(i11, 2);
        int iM1119k = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int iIntValue2 = ((Integer) list.get(i13)).intValue();
            iM1119k += C0377m.m1119k((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0377m.m1125E(iM1119k);
        while (i12 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i12)).intValue();
            c0377m.m1125E((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i12++;
        }
    }
}
