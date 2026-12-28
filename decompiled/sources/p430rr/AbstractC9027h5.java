package p430rr;

import androidx.fragment.app.C0436e0;
import gt.C5165g;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p20.C8114d;
import p257k3.AbstractC6317a;
import p403qr.AbstractC8658q0;
import p403qr.C8635i1;
import p403qr.C8661r0;
import p403qr.C8668t1;
import p403qr.EnumC8665s1;
import p578y9.AbstractC12616rf;

/* JADX INFO: renamed from: rr.h5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9027h5 {

    /* JADX INFO: renamed from: a */
    public static final C5165g f37465a = new C5165g("io.grpc.internal.GrpcAttributes.securityLevel", 2);

    /* JADX INFO: renamed from: b */
    public static final C5165g f37466b = new C5165g("io.grpc.internal.GrpcAttributes.clientEagAttrs", 2);

    /* JADX INFO: renamed from: a */
    public static void m18326a(List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!(list.get(i11) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i11), Integer.valueOf(i11), list));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC9010f2 m18327b() {
        return C9019g4.f37416e == null ? new C9019g4() : new C8114d(6);
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m18328c(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    /* JADX INFO: renamed from: d */
    public static List m18329d(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    /* JADX INFO: renamed from: e */
    public static Set m18330e(String str, Map map) {
        EnumC8665s1 enumC8665s1ValueOf;
        List listM18329d = m18329d(str, map);
        if (listM18329d == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC8665s1.class);
        for (Object obj : listM18329d) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                int iIntValue = d11.intValue();
                AbstractC12616rf.m22144a("Status code %s is not integral", obj, ((double) iIntValue) == d11.doubleValue());
                enumC8665s1ValueOf = C8668t1.m17835d(iIntValue).f36460a;
                AbstractC12616rf.m22144a("Status code %s is not valid", obj, enumC8665s1ValueOf.m17832c() == d11.intValue());
            } else {
                if (!(obj instanceof String)) {
                    throw new C0436e0("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass(), 16);
                }
                try {
                    enumC8665s1ValueOf = EnumC8665s1.valueOf((String) obj);
                } catch (IllegalArgumentException e2) {
                    throw new C0436e0(16, "Status code " + obj + " is not valid", e2);
                }
            }
            enumSetNoneOf.add(enumC8665s1ValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    /* JADX INFO: renamed from: f */
    public static List m18331f(String str, Map map) {
        List listM18329d = m18329d(str, map);
        if (listM18329d == null) {
            return null;
        }
        for (int i11 = 0; i11 < listM18329d.size(); i11++) {
            if (!(listM18329d.get(i11) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listM18329d.get(i11), Integer.valueOf(i11), listM18329d));
            }
        }
        return listM18329d;
    }

    /* JADX INFO: renamed from: g */
    public static List m18332g(Map map) {
        String strM18336k;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List listM18329d = m18329d("loadBalancingConfig", map);
            if (listM18329d == null) {
                listM18329d = null;
            } else {
                m18326a(listM18329d);
            }
            arrayList.addAll(listM18329d);
        }
        if (arrayList.isEmpty() && (strM18336k = m18336k("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(strM18336k.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: h */
    public static Double m18333h(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    /* JADX INFO: renamed from: i */
    public static Integer m18334i(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d11 = (Double) obj;
        int iIntValue = d11.intValue();
        if (iIntValue == d11.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        throw new ClassCastException("Number expected to be integer: " + d11);
    }

    /* JADX INFO: renamed from: j */
    public static Map m18335j(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    /* JADX INFO: renamed from: k */
    public static String m18336k(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    /* JADX INFO: renamed from: l */
    public static Long m18337l(String str, Map map) {
        String strM18336k = m18336k(str, map);
        if (strM18336k == null) {
            return null;
        }
        try {
            return Long.valueOf(m18339n(strM18336k));
        } catch (ParseException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m18338m(int i11, long j11) {
        if (i11 <= -1000000000 || i11 >= 1000000000) {
            j11 = Math.addExact(j11, i11 / 1000000000);
            i11 %= 1000000000;
        }
        if (j11 > 0 && i11 < 0) {
            i11 += 1000000000;
            j11--;
        }
        if (j11 < 0 && i11 > 0) {
            i11 -= 1000000000;
            j11++;
        }
        if (j11 >= -315576000000L && j11 <= 315576000000L && i11 >= -999999999 && i11 < 1000000000 && ((j11 >= 0 && i11 >= 0) || (j11 <= 0 && i11 <= 0))) {
            long nanos = TimeUnit.SECONDS.toNanos(j11);
            long j12 = i11;
            long j13 = nanos + j12;
            return (((j12 ^ nanos) > 0L ? 1 : ((j12 ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j13) >= 0) ? j13 : ((j13 >>> 63) ^ 1) + Long.MAX_VALUE;
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + j11 + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + i11 + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }

    /* JADX INFO: renamed from: n */
    public static long m18339n(String str) throws ParseException {
        boolean z9;
        String strSubstring;
        int iCharAt;
        if (str.isEmpty() || str.charAt(str.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        if (str.charAt(0) == '-') {
            str = str.substring(1);
            z9 = true;
        } else {
            z9 = false;
        }
        String strM14162f = AbstractC6317a.m14162f(1, 0, str);
        int iIndexOf = strM14162f.indexOf(46);
        if (iIndexOf != -1) {
            strSubstring = strM14162f.substring(iIndexOf + 1);
            strM14162f = strM14162f.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        long j11 = Long.parseLong(strM14162f);
        if (strSubstring.isEmpty()) {
            iCharAt = 0;
        } else {
            iCharAt = 0;
            for (int i11 = 0; i11 < 9; i11++) {
                iCharAt *= 10;
                if (i11 < strSubstring.length()) {
                    if (strSubstring.charAt(i11) < '0' || strSubstring.charAt(i11) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    iCharAt = (strSubstring.charAt(i11) - '0') + iCharAt;
                }
            }
        }
        if (j11 < 0) {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        if (z9) {
            j11 = -j11;
            iCharAt = -iCharAt;
        }
        try {
            return m18338m(iCharAt, j11);
        } catch (IllegalArgumentException unused) {
            throw new ParseException("Duration value is out of range.", 0);
        }
    }

    /* JADX INFO: renamed from: r */
    public static C8635i1 m18340r(List list, C8661r0 c8661r0) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9013f5 c9013f5 = (C9013f5) it.next();
            String str = c9013f5.f37405a;
            AbstractC8658q0 abstractC8658q0M17828b = c8661r0.m17828b(str);
            if (abstractC8658q0M17828b != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(AbstractC9027h5.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                C8635i1 c8635i1Mo13234P = abstractC8658q0M17828b.mo13234P(c9013f5.f37406b);
                return c8635i1Mo13234P.f36383a != null ? c8635i1Mo13234P : new C8635i1(new C9020g5(abstractC8658q0M17828b, c8635i1Mo13234P.f36384b));
            }
            arrayList.add(str);
        }
        return new C8635i1(C8668t1.f36451g.m17841h("None of " + arrayList + " specified by Service Config are available."));
    }

    /* JADX INFO: renamed from: s */
    public static List m18341s(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            arrayList.add(new C9013f5(str, m18335j(str, map)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public abstract int m18342o();

    /* JADX INFO: renamed from: p */
    public abstract boolean mo18284p(ExecutorC9006e5 executorC9006e5);

    /* JADX INFO: renamed from: q */
    public abstract void mo18285q(ExecutorC9006e5 executorC9006e5);
}
