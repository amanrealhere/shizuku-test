package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C12938f0 {

    /* JADX INFO: renamed from: a */
    public int[] f47856a;

    /* JADX INFO: renamed from: b */
    public Object[] f47857b;

    /* JADX INFO: renamed from: c */
    public int f47858c;

    public C12938f0(int i11) {
        this.f47856a = i11 == 0 ? AbstractC0001a.f0a : new int[i11];
        this.f47857b = i11 == 0 ? AbstractC0001a.f2c : new Object[i11 << 1];
    }

    /* JADX INFO: renamed from: a */
    public final int m22427a(Object obj) {
        int i11 = this.f47858c * 2;
        Object[] objArr = this.f47857b;
        if (obj == null) {
            for (int i12 = 1; i12 < i11; i12 += 2) {
                if (objArr[i12] == null) {
                    return i12 >> 1;
                }
            }
            return -1;
        }
        for (int i13 = 1; i13 < i11; i13 += 2) {
            if (obj.equals(objArr[i13])) {
                return i13 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m22428b(int i11) {
        int i12 = this.f47858c;
        int[] iArr = this.f47856a;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f47856a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f47857b, i11 * 2);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f47857b = objArrCopyOf;
        }
        if (this.f47858c != i12) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m22429c(int i11, Object obj) {
        int i12 = this.f47858c;
        if (i12 == 0) {
            return -1;
        }
        int iM3a = AbstractC0001a.m3a(i12, i11, this.f47856a);
        if (iM3a < 0 || AbstractC6405j.m14274b(obj, this.f47857b[iM3a << 1])) {
            return iM3a;
        }
        int i13 = iM3a + 1;
        while (i13 < i12 && this.f47856a[i13] == i11) {
            if (AbstractC6405j.m14274b(obj, this.f47857b[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iM3a - 1; i14 >= 0 && this.f47856a[i14] == i11; i14--) {
            if (AbstractC6405j.m14274b(obj, this.f47857b[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    public final void clear() {
        if (this.f47858c > 0) {
            this.f47856a = AbstractC0001a.f0a;
            this.f47857b = AbstractC0001a.f2c;
            this.f47858c = 0;
        }
        if (this.f47858c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m22430d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m22427a(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m22430d(Object obj) {
        return obj == null ? m22431e() : m22429c(obj.hashCode(), obj);
    }

    /* JADX INFO: renamed from: e */
    public final int m22431e() {
        int i11 = this.f47858c;
        if (i11 == 0) {
            return -1;
        }
        int iM3a = AbstractC0001a.m3a(i11, 0, this.f47856a);
        if (iM3a < 0 || this.f47857b[iM3a << 1] == null) {
            return iM3a;
        }
        int i12 = iM3a + 1;
        while (i12 < i11 && this.f47856a[i12] == 0) {
            if (this.f47857b[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM3a - 1; i13 >= 0 && this.f47856a[i13] == 0; i13--) {
            if (this.f47857b[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C12938f0) {
                int i11 = this.f47858c;
                if (i11 != ((C12938f0) obj).f47858c) {
                    return false;
                }
                C12938f0 c12938f0 = (C12938f0) obj;
                for (int i12 = 0; i12 < i11; i12++) {
                    Object objM22432f = m22432f(i12);
                    Object objM22435i = m22435i(i12);
                    Object obj2 = c12938f0.get(objM22432f);
                    if (objM22435i == null) {
                        if (obj2 != null || !c12938f0.containsKey(objM22432f)) {
                            return false;
                        }
                    } else if (!objM22435i.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f47858c != ((Map) obj).size()) {
                return false;
            }
            int i13 = this.f47858c;
            for (int i14 = 0; i14 < i13; i14++) {
                Object objM22432f2 = m22432f(i14);
                Object objM22435i2 = m22435i(i14);
                Object obj3 = ((Map) obj).get(objM22432f2);
                if (objM22435i2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM22432f2)) {
                        return false;
                    }
                } else if (!objM22435i2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Object m22432f(int i11) {
        boolean z9 = false;
        if (i11 >= 0 && i11 < this.f47858c) {
            z9 = true;
        }
        if (z9) {
            return this.f47857b[i11 << 1];
        }
        AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + i11);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final Object m22433g(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f47858c)) {
            AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        Object[] objArr = this.f47857b;
        int i13 = i11 << 1;
        Object obj = objArr[i13 + 1];
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i14 = i12 - 1;
        int[] iArr = this.f47856a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i11 < i14) {
                int i15 = i11 + 1;
                AbstractC7329l.m15692i(i11, i15, iArr, iArr, i12);
                Object[] objArr2 = this.f47857b;
                AbstractC7329l.m15691h(i13, i15 << 1, i12 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f47857b;
            int i16 = i14 << 1;
            objArr3[i16] = null;
            objArr3[i16 + 1] = null;
        } else {
            int i17 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i17);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f47856a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f47857b, i17 << 1);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f47857b = objArrCopyOf;
            if (i12 != this.f47858c) {
                throw new ConcurrentModificationException();
            }
            if (i11 > 0) {
                AbstractC7329l.m15692i(0, 0, iArr, this.f47856a, i11);
                AbstractC7329l.m15691h(0, 0, i13, objArr, this.f47857b);
            }
            if (i11 < i14) {
                int i18 = i11 + 1;
                AbstractC7329l.m15692i(i11, i18, iArr, this.f47856a, i12);
                AbstractC7329l.m15691h(i13, i18 << 1, i12 << 1, objArr, this.f47857b);
            }
        }
        if (i12 != this.f47858c) {
            throw new ConcurrentModificationException();
        }
        this.f47858c = i14;
        return obj;
    }

    public Object get(Object obj) {
        int iM22430d = m22430d(obj);
        if (iM22430d >= 0) {
            return this.f47857b[(iM22430d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM22430d = m22430d(obj);
        return iM22430d >= 0 ? this.f47857b[(iM22430d << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public final Object m22434h(int i11, Object obj) {
        boolean z9 = false;
        if (i11 >= 0 && i11 < this.f47858c) {
            z9 = true;
        }
        if (!z9) {
            AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        int i12 = (i11 << 1) + 1;
        Object[] objArr = this.f47857b;
        Object obj2 = objArr[i12];
        objArr[i12] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f47856a;
        Object[] objArr = this.f47857b;
        int i11 = this.f47858c;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m22435i(int i11) {
        boolean z9 = false;
        if (i11 >= 0 && i11 < this.f47858c) {
            z9 = true;
        }
        if (z9) {
            return this.f47857b[(i11 << 1) + 1];
        }
        AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + i11);
        throw null;
    }

    public final boolean isEmpty() {
        return this.f47858c <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i11 = this.f47858c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM22429c = obj != null ? m22429c(iHashCode, obj) : m22431e();
        if (iM22429c >= 0) {
            int i12 = (iM22429c << 1) + 1;
            Object[] objArr = this.f47857b;
            Object obj3 = objArr[i12];
            objArr[i12] = obj2;
            return obj3;
        }
        int i13 = ~iM22429c;
        int[] iArr = this.f47856a;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f47856a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f47857b, i14 << 1);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f47857b = objArrCopyOf;
            if (i11 != this.f47858c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr2 = this.f47856a;
            int i15 = i13 + 1;
            AbstractC7329l.m15692i(i15, i13, iArr2, iArr2, i11);
            Object[] objArr2 = this.f47857b;
            AbstractC7329l.m15691h(i15 << 1, i13 << 1, this.f47858c << 1, objArr2, objArr2);
        }
        int i16 = this.f47858c;
        if (i11 == i16) {
            int[] iArr3 = this.f47856a;
            if (i13 < iArr3.length) {
                iArr3[i13] = iHashCode;
                Object[] objArr3 = this.f47857b;
                int i17 = i13 << 1;
                objArr3[i17] = obj;
                objArr3[i17 + 1] = obj2;
                this.f47858c = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM22430d = m22430d(obj);
        if (iM22430d >= 0) {
            return m22433g(iM22430d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM22430d = m22430d(obj);
        if (iM22430d >= 0) {
            return m22434h(iM22430d, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f47858c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f47858c * 28);
        sb2.append('{');
        int i11 = this.f47858c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            Object objM22432f = m22432f(i12);
            if (objM22432f != sb2) {
                sb2.append(objM22432f);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objM22435i = m22435i(i12);
            if (objM22435i != sb2) {
                sb2.append(objM22435i);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM22430d = m22430d(obj);
        if (iM22430d < 0 || !AbstractC6405j.m14274b(obj2, m22435i(iM22430d))) {
            return false;
        }
        m22433g(iM22430d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM22430d = m22430d(obj);
        if (iM22430d < 0 || !AbstractC6405j.m14274b(obj2, m22435i(iM22430d))) {
            return false;
        }
        m22434h(iM22430d, obj3);
        return true;
    }
}
