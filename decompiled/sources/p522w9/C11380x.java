package p522w9;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p578y9.AbstractC12558ob;
import p578y9.AbstractC12576pb;
import p578y9.AbstractC12612rb;
import p578y9.AbstractC12630sb;

/* JADX INFO: renamed from: w9.x */
/* JADX INFO: loaded from: classes.dex */
public final class C11380x extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: M */
    public static final Object f44253M = new Object();

    /* JADX INFO: renamed from: H */
    public transient C11308t f44254H;

    /* JADX INFO: renamed from: L */
    public transient C11362w f44255L;

    /* JADX INFO: renamed from: a */
    public transient Object f44256a;

    /* JADX INFO: renamed from: b */
    public transient int[] f44257b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f44258c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f44259d;

    /* JADX INFO: renamed from: e */
    public transient int f44260e = Math.min(Math.max(12, 1), 1073741823);

    /* JADX INFO: renamed from: f */
    public transient int f44261f;

    /* JADX INFO: renamed from: s */
    public transient C11308t f44262s;

    /* JADX INFO: renamed from: a */
    public final int[] m20640a() {
        int[] iArr = this.f44257b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m20641b() {
        Object[] objArr = this.f44258c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    public final Object[] m20642c() {
        Object[] objArr = this.f44259d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m20645f()) {
            return;
        }
        this.f44260e += 32;
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            this.f44260e = Math.min(Math.max(size(), 3), 1073741823);
            mapM20643d.clear();
            this.f44256a = null;
            this.f44261f = 0;
            return;
        }
        Arrays.fill(m20641b(), 0, this.f44261f, (Object) null);
        Arrays.fill(m20642c(), 0, this.f44261f, (Object) null);
        Object obj = this.f44256a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m20640a(), 0, this.f44261f, 0);
        this.f44261f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            return mapM20643d.containsKey(obj);
        }
        return m20647h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            return mapM20643d.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f44261f; i11++) {
            if (AbstractC12558ob.m22080a(obj, m20642c()[i11])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Map m20643d() {
        Object obj = this.f44256a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m20644e(int i11, int i12) {
        Object obj = this.f44256a;
        Objects.requireNonNull(obj);
        int[] iArrM20640a = m20640a();
        Object[] objArrM20641b = m20641b();
        Object[] objArrM20642c = m20642c();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrM20641b[i11] = null;
            objArrM20642c[i11] = null;
            iArrM20640a[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArrM20641b[i13];
        objArrM20641b[i11] = obj2;
        objArrM20642c[i11] = objArrM20642c[i13];
        objArrM20641b[i13] = null;
        objArrM20642c[i13] = null;
        iArrM20640a[i11] = iArrM20640a[i13];
        iArrM20640a[i13] = 0;
        int iM22156a = AbstractC12630sb.m22156a(obj2) & i12;
        int iM22139b = AbstractC12612rb.m22139b(iM22156a, obj);
        if (iM22139b == size) {
            AbstractC12612rb.m22141d(iM22156a, i14, obj);
            return;
        }
        while (true) {
            int i15 = iM22139b - 1;
            int i16 = iArrM20640a[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArrM20640a[i15] = ((~i12) & i16) | (i14 & i12);
                return;
            }
            iM22139b = i17;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C11308t c11308t = this.f44254H;
        if (c11308t != null) {
            return c11308t;
        }
        C11308t c11308t2 = new C11308t(this, 0);
        this.f44254H = c11308t2;
        return c11308t2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m20645f() {
        return this.f44256a == null;
    }

    /* JADX INFO: renamed from: g */
    public final int m20646g() {
        return (1 << (this.f44260e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            return mapM20643d.get(obj);
        }
        int iM20647h = m20647h(obj);
        if (iM20647h == -1) {
            return null;
        }
        return m20642c()[iM20647h];
    }

    /* JADX INFO: renamed from: h */
    public final int m20647h(Object obj) {
        if (m20645f()) {
            return -1;
        }
        int iM22156a = AbstractC12630sb.m22156a(obj);
        int iM20646g = m20646g();
        Object obj2 = this.f44256a;
        Objects.requireNonNull(obj2);
        int iM22139b = AbstractC12612rb.m22139b(iM22156a & iM20646g, obj2);
        if (iM22139b != 0) {
            int i11 = ~iM20646g;
            int i12 = iM22156a & i11;
            do {
                int i13 = iM22139b - 1;
                int i14 = m20640a()[i13];
                if ((i14 & i11) == i12 && AbstractC12558ob.m22080a(obj, m20641b()[i13])) {
                    return i13;
                }
                iM22139b = i14 & iM20646g;
            } while (iM22139b != 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public final int m20648i(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objM22140c = AbstractC12612rb.m22140c(i12);
        if (i14 != 0) {
            AbstractC12612rb.m22141d(i13 & i15, i14 + 1, objM22140c);
        }
        Object obj = this.f44256a;
        Objects.requireNonNull(obj);
        int[] iArrM20640a = m20640a();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iM22139b = AbstractC12612rb.m22139b(i16, obj);
            while (iM22139b != 0) {
                int i17 = iM22139b - 1;
                int i18 = iArrM20640a[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iM22139b2 = AbstractC12612rb.m22139b(i21, objM22140c);
                AbstractC12612rb.m22141d(i21, iM22139b, objM22140c);
                iArrM20640a[i17] = ((~i15) & i19) | (iM22139b2 & i15);
                iM22139b = i18 & i11;
            }
        }
        this.f44256a = objM22140c;
        this.f44260e = ((32 - Integer.numberOfLeadingZeros(i15)) & 31) | (this.f44260e & (-32));
        return i15;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final Object m20649j(Object obj) {
        if (!m20645f()) {
            int iM20646g = m20646g();
            Object obj2 = this.f44256a;
            Objects.requireNonNull(obj2);
            int iM22138a = AbstractC12612rb.m22138a(obj, null, iM20646g, obj2, m20640a(), m20641b(), null);
            if (iM22138a != -1) {
                Object obj3 = m20642c()[iM22138a];
                m20644e(iM22138a, iM20646g);
                this.f44261f--;
                this.f44260e += 32;
                return obj3;
            }
        }
        return f44253M;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C11308t c11308t = this.f44262s;
        if (c11308t != null) {
            return c11308t;
        }
        C11308t c11308t2 = new C11308t(this, 1);
        this.f44262s = c11308t2;
        return c11308t2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        int i12 = 32;
        if (m20645f()) {
            AbstractC12576pb.m22091c("Arrays already allocated", m20645f());
            int i13 = this.f44260e;
            int iMax = Math.max(i13 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f44256a = AbstractC12612rb.m22140c(iMax2);
            this.f44260e = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f44260e & (-32));
            this.f44257b = new int[i13];
            this.f44258c = new Object[i13];
            this.f44259d = new Object[i13];
        }
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            return mapM20643d.put(obj, obj2);
        }
        int[] iArrM20640a = m20640a();
        Object[] objArrM20641b = m20641b();
        Object[] objArrM20642c = m20642c();
        int i14 = this.f44261f;
        int i15 = i14 + 1;
        int iM22156a = AbstractC12630sb.m22156a(obj);
        int iM20646g = m20646g();
        int i16 = iM22156a & iM20646g;
        Object obj3 = this.f44256a;
        Objects.requireNonNull(obj3);
        int iM22139b = AbstractC12612rb.m22139b(i16, obj3);
        if (iM22139b == 0) {
            if (i15 > iM20646g) {
                iM20646g = m20648i(iM20646g, (iM20646g + 1) * (iM20646g < 32 ? 4 : 2), iM22156a, i14);
            } else {
                Object obj4 = this.f44256a;
                Objects.requireNonNull(obj4);
                AbstractC12612rb.m22141d(i16, i15, obj4);
            }
            i11 = 1;
        } else {
            int i17 = ~iM20646g;
            int i18 = iM22156a & i17;
            int i19 = 0;
            while (true) {
                int i21 = iM22139b - 1;
                int i22 = iArrM20640a[i21];
                i11 = 1;
                int i23 = i22 & i17;
                int i24 = i12;
                if (i23 == i18 && AbstractC12558ob.m22080a(obj, objArrM20641b[i21])) {
                    Object obj5 = objArrM20642c[i21];
                    objArrM20642c[i21] = obj2;
                    return obj5;
                }
                int i25 = i22 & iM20646g;
                int i26 = i19 + 1;
                if (i25 == 0) {
                    if (i26 < 9) {
                        if (i15 <= iM20646g) {
                            iArrM20640a[i21] = (i15 & iM20646g) | i23;
                            break;
                        }
                        iM20646g = m20648i(iM20646g, (iM20646g + 1) * (iM20646g < i24 ? 4 : 2), iM22156a, i14);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m20646g() + 1, 1.0f);
                    int i27 = isEmpty() ? -1 : 0;
                    while (i27 >= 0) {
                        linkedHashMap.put(m20641b()[i27], m20642c()[i27]);
                        int i28 = i27 + 1;
                        i27 = i28 < this.f44261f ? i28 : -1;
                    }
                    this.f44256a = linkedHashMap;
                    this.f44257b = null;
                    this.f44258c = null;
                    this.f44259d = null;
                    this.f44260e += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i19 = i26;
                iM22139b = i25;
                i12 = i24;
            }
        }
        int length = m20640a().length;
        if (i15 > length) {
            int i29 = i11;
            int iMin = Math.min(1073741823, (Math.max(i29, length >>> 1) + length) | i29);
            if (iMin != length) {
                this.f44257b = Arrays.copyOf(m20640a(), iMin);
                this.f44258c = Arrays.copyOf(m20641b(), iMin);
                this.f44259d = Arrays.copyOf(m20642c(), iMin);
            }
        }
        m20640a()[i14] = (~iM20646g) & iM22156a;
        m20641b()[i14] = obj;
        m20642c()[i14] = obj2;
        this.f44261f = i15;
        this.f44260e += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapM20643d = m20643d();
        if (mapM20643d != null) {
            return mapM20643d.remove(obj);
        }
        Object objM20649j = m20649j(obj);
        if (objM20649j == f44253M) {
            return null;
        }
        return objM20649j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapM20643d = m20643d();
        return mapM20643d != null ? mapM20643d.size() : this.f44261f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C11362w c11362w = this.f44255L;
        if (c11362w != null) {
            return c11362w;
        }
        C11362w c11362w2 = new C11362w(this, 0);
        this.f44255L = c11362w2;
        return c11362w2;
    }
}
