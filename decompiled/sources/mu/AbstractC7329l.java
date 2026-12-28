package mu;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6869r;
import lu.C6871t;
import lu.C6873v;
import lu.C6876y;
import p083d4.C3903p0;
import p200hv.C5479h;
import p522w9.AbstractC11306sf;
import p534wx.C11556d;
import p534wx.InterfaceC11562j;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: mu.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7329l extends AbstractC11306sf {
    /* JADX INFO: renamed from: A */
    public static int m15667A(Object obj, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        int i11 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i11 < length) {
                if (objArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i11 < length2) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    public static int m15668B(byte[] bArr, byte b9) {
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (b9 == bArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    public static final void m15669C(Object[] objArr, StringBuilder sb2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, Function1 function1) throws IOException {
        AbstractC6405j.m14278f(objArr, "<this>");
        sb2.append(charSequence2);
        int i12 = 0;
        for (Object obj : objArr) {
            i12++;
            if (i12 > 1) {
                sb2.append(charSequence);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            AbstractC12166p.m21680a(sb2, obj, function1);
        }
        if (i11 >= 0 && i12 > i11) {
            sb2.append(charSequence4);
        }
        sb2.append(charSequence3);
    }

    /* JADX INFO: renamed from: D */
    public static String m15670D(byte[] bArr, String str, Function1 function1, int i11) {
        if ((i11 & 1) != 0) {
            str = ArcCommonLog.TAG_COMMA;
        }
        String str2 = (i11 & 2) != 0 ? "" : "[";
        String str3 = (i11 & 4) == 0 ? "]" : "";
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        AbstractC6405j.m14278f(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i12 = 0;
        for (byte b9 : bArr) {
            i12++;
            if (i12 > 1) {
                sb2.append((CharSequence) str);
            }
            if (function1 != null) {
                sb2.append((CharSequence) function1.invoke(Byte.valueOf(b9)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b9));
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: E */
    public static String m15671E(Object[] objArr, String str, String str2, String str3, Function1 function1, int i11) throws IOException {
        if ((i11 & 1) != 0) {
            str = ArcCommonLog.TAG_COMMA;
        }
        String str4 = str;
        String str5 = (i11 & 2) != 0 ? "" : str2;
        String str6 = (i11 & 4) != 0 ? "" : str3;
        int i12 = (i11 & 8) != 0 ? -1 : 100;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        AbstractC6405j.m14278f(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        m15669C(objArr, sb2, str4, str5, str6, i12, "...", function1);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: F */
    public static Object m15672F(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: G */
    public static byte[] m15673G(byte[] bArr, byte[] elements) {
        AbstractC6405j.m14278f(bArr, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        AbstractC6405j.m14275c(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: H */
    public static Object m15674H(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: I */
    public static byte[] m15675I(byte[] bArr, C5479h indices) {
        AbstractC6405j.m14278f(bArr, "<this>");
        AbstractC6405j.m14278f(indices, "indices");
        return indices.isEmpty() ? new byte[0] : m15697n(indices.f25222a, indices.f25223b + 1, bArr);
    }

    /* JADX INFO: renamed from: J */
    public static float[] m15676J(float[] fArr, C5479h indices) {
        AbstractC6405j.m14278f(indices, "indices");
        if (indices.isEmpty()) {
            return new float[0];
        }
        int i11 = indices.f25222a;
        int i12 = indices.f25223b + 1;
        AbstractC11306sf.m20563a(i12, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i11, i12);
        AbstractC6405j.m14277e(fArrCopyOfRange, "copyOfRange(...)");
        return fArrCopyOfRange;
    }

    /* JADX INFO: renamed from: K */
    public static List m15677K(Object[] objArr, Comparator comparator) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            AbstractC6405j.m14277e(objArr, "copyOf(...)");
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        return m15686c(objArr);
    }

    /* JADX INFO: renamed from: L */
    public static float m15678L(float[] fArr) {
        float f11 = 0.0f;
        for (float f12 : fArr) {
            f11 += f12;
        }
        return f11;
    }

    /* JADX INFO: renamed from: M */
    public static void m15679M(Object[] objArr, AbstractCollection abstractCollection) {
        AbstractC6405j.m14278f(objArr, "<this>");
        for (Object obj : objArr) {
            abstractCollection.add(obj);
        }
    }

    /* JADX INFO: renamed from: N */
    public static List m15680N(float[] fArr) {
        AbstractC6405j.m14278f(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return C7339v.f30921a;
        }
        if (length == 1) {
            return AbstractC7333p.m15779i(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f11 : fArr) {
            arrayList.add(Float.valueOf(f11));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    public static List m15681O(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new C7327j(objArr, false)) : AbstractC7333p.m15779i(objArr[0]);
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: renamed from: P */
    public static Set m15682P(int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            return C7341x.f30923a;
        }
        if (length == 1) {
            return AbstractC7325h0.m15659g(Integer.valueOf(iArr[0]));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(iArr.length));
        for (int i11 : iArr) {
            linkedHashSet.add(Integer.valueOf(i11));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: Q */
    public static Set m15683Q(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return C7341x.f30923a;
        }
        if (length == 1) {
            return AbstractC7325h0.m15659g(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(objArr.length));
        m15679M(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: R */
    public static ArrayList m15684R(Object[] objArr, Object[] other) {
        AbstractC6405j.m14278f(objArr, "<this>");
        AbstractC6405j.m14278f(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(new Pair(objArr[i11], other[i11]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m15685b(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        return objArr.length == 0 ? C7339v.f30921a : new C7331n(0, objArr);
    }

    /* JADX INFO: renamed from: c */
    public static List m15686c(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        AbstractC6405j.m14277e(listAsList, "asList(...)");
        return listAsList;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC11562j m15687d(Object[] objArr) {
        return objArr.length == 0 ? C11556d.f44658a : new C3903p0(1, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0017 A[RETURN] */
    /* JADX INFO: renamed from: e */
    public static boolean m15688e(int i11, int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<this>");
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            if (i11 == iArr[i12]) {
                if (i12 >= 0) {
                    return true;
                }
                return false;
            }
            i12++;
        }
        i12 = -1;
        if (i12 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m15689f(Object obj, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        return m15667A(obj, objArr) >= 0;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m15690g(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = objArr[i11];
                Object obj2 = objArr2[i11];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!m15690g((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof C6869r) && (obj2 instanceof C6869r)) {
                            if (!Arrays.equals(((C6869r) obj).f29842a, ((C6869r) obj2).f29842a)) {
                            }
                        } else if ((obj instanceof C6876y) && (obj2 instanceof C6876y)) {
                            if (!Arrays.equals(((C6876y) obj).f29849a, ((C6876y) obj2).f29849a)) {
                            }
                        } else if ((obj instanceof C6871t) && (obj2 instanceof C6871t)) {
                            if (!Arrays.equals(((C6871t) obj).f29844a, ((C6871t) obj2).f29844a)) {
                            }
                        } else if ((obj instanceof C6873v) && (obj2 instanceof C6873v)) {
                            if (!Arrays.equals(((C6873v) obj).f29846a, ((C6873v) obj2).f29846a)) {
                            }
                        } else if (!obj.equals(obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static void m15691h(int i11, int i12, int i13, Object[] objArr, Object[] destination) {
        AbstractC6405j.m14278f(objArr, "<this>");
        AbstractC6405j.m14278f(destination, "destination");
        System.arraycopy(objArr, i12, destination, i11, i13 - i12);
    }

    /* JADX INFO: renamed from: i */
    public static void m15692i(int i11, int i12, int[] iArr, int[] destination, int i13) {
        AbstractC6405j.m14278f(iArr, "<this>");
        AbstractC6405j.m14278f(destination, "destination");
        System.arraycopy(iArr, i12, destination, i11, i13 - i12);
    }

    /* JADX INFO: renamed from: j */
    public static void m15693j(byte[] bArr, int i11, int i12, byte[] destination, int i13) {
        AbstractC6405j.m14278f(bArr, "<this>");
        AbstractC6405j.m14278f(destination, "destination");
        System.arraycopy(bArr, i12, destination, i11, i13 - i12);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m15694k(int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = bArr.length;
        }
        m15693j(bArr, i11, i12, bArr2, i13);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m15695l(int i11, int i12, int i13, Object[] objArr, Object[] objArr2) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        m15691h(0, i11, i12, objArr, objArr2);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m15696m(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = iArr.length;
        }
        m15692i(i11, 0, iArr, iArr2, i12);
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m15697n(int i11, int i12, byte[] bArr) {
        AbstractC6405j.m14278f(bArr, "<this>");
        AbstractC11306sf.m20563a(i12, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12);
        AbstractC6405j.m14277e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: o */
    public static Object[] m15698o(int i11, int i12, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        AbstractC11306sf.m20563a(i12, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i11, i12);
        AbstractC6405j.m14277e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: p */
    public static List m15699p(int i11, Object[] objArr) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i11;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return C7339v.f30921a;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return m15681O(objArr);
        }
        if (length == 1) {
            return AbstractC7333p.m15779i(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i12 = length2 - length; i12 < length2; i12++) {
            arrayList.add(objArr[i12]);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static void m15700q(int i11, int i12, Object obj, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        Arrays.fill(objArr, i11, i12, obj);
    }

    /* JADX INFO: renamed from: r */
    public static void m15701r(byte[] bArr) {
        int length = bArr.length;
        AbstractC6405j.m14278f(bArr, "<this>");
        Arrays.fill(bArr, 0, length, (byte) 0);
    }

    /* JADX INFO: renamed from: s */
    public static void m15702s(long[] jArr) {
        int length = jArr.length;
        AbstractC6405j.m14278f(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    /* JADX INFO: renamed from: u */
    public static ArrayList m15704u(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public static Object m15705v(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: w */
    public static Object m15706w(Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    /* JADX INFO: renamed from: x */
    public static int m15707x(long[] jArr) {
        AbstractC6405j.m14278f(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: y */
    public static Integer m15708y(int i11, int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<this>");
        if (i11 < 0 || i11 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i11]);
    }

    /* JADX INFO: renamed from: z */
    public static Object m15709z(int i11, Object[] objArr) {
        AbstractC6405j.m14278f(objArr, "<this>");
        if (i11 < 0 || i11 >= objArr.length) {
            return null;
        }
        return objArr[i11];
    }
}
