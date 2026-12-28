package p578y9;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p522w9.C11362w;

/* JADX INFO: renamed from: y9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12456j extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: M */
    public static final Object f46748M = new Object();

    /* JADX INFO: renamed from: H */
    public transient C12421h f46749H;

    /* JADX INFO: renamed from: L */
    public transient C11362w f46750L;

    /* JADX INFO: renamed from: a */
    public transient Object f46751a;

    /* JADX INFO: renamed from: b */
    public transient int[] f46752b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f46753c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f46754d;

    /* JADX INFO: renamed from: e */
    public transient int f46755e = Math.min(Math.max(12, 1), 1073741823);

    /* JADX INFO: renamed from: f */
    public transient int f46756f;

    /* JADX INFO: renamed from: s */
    public transient C12421h f46757s;

    /* JADX INFO: renamed from: a */
    public final int[] m21968a() {
        int[] iArr = this.f46752b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m21969b() {
        Object[] objArr = this.f46753c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    public final Object[] m21970c() {
        Object[] objArr = this.f46754d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m21973f()) {
            return;
        }
        this.f46755e += 32;
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            this.f46755e = Math.min(Math.max(size(), 3), 1073741823);
            mapM21971d.clear();
            this.f46751a = null;
            this.f46756f = 0;
            return;
        }
        Arrays.fill(m21969b(), 0, this.f46756f, (Object) null);
        Arrays.fill(m21970c(), 0, this.f46756f, (Object) null);
        Object obj = this.f46751a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m21968a(), 0, this.f46756f, 0);
        this.f46756f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            return mapM21971d.containsKey(obj);
        }
        return m21975h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            return mapM21971d.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f46756f; i11++) {
            if (AbstractC12364de.m21889a(obj, m21970c()[i11])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Map m21971d() {
        Object obj = this.f46751a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m21972e(int i11, int i12) {
        Object obj = this.f46751a;
        Objects.requireNonNull(obj);
        int[] iArrM21968a = m21968a();
        Object[] objArrM21969b = m21969b();
        Object[] objArrM21970c = m21970c();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrM21969b[i11] = null;
            objArrM21970c[i11] = null;
            iArrM21968a[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArrM21969b[i13];
        objArrM21969b[i11] = obj2;
        objArrM21970c[i11] = objArrM21970c[i13];
        objArrM21969b[i13] = null;
        objArrM21970c[i13] = null;
        iArrM21968a[i11] = iArrM21968a[i13];
        iArrM21968a[i13] = 0;
        int iM22257a = AbstractC12757zd.m22257a(obj2) & i12;
        int iM22248b = AbstractC12740yd.m22248b(iM22257a, obj);
        if (iM22248b == size) {
            AbstractC12740yd.m22250d(iM22257a, i14, obj);
            return;
        }
        while (true) {
            int i15 = iM22248b - 1;
            int i16 = iArrM21968a[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArrM21968a[i15] = ((~i12) & i16) | (i14 & i12);
                return;
            }
            iM22248b = i17;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C12421h c12421h = this.f46749H;
        if (c12421h != null) {
            return c12421h;
        }
        C12421h c12421h2 = new C12421h(this, 0);
        this.f46749H = c12421h2;
        return c12421h2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m21973f() {
        return this.f46751a == null;
    }

    /* JADX INFO: renamed from: g */
    public final int m21974g() {
        return (1 << (this.f46755e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            return mapM21971d.get(obj);
        }
        int iM21975h = m21975h(obj);
        if (iM21975h == -1) {
            return null;
        }
        return m21970c()[iM21975h];
    }

    /* JADX INFO: renamed from: h */
    public final int m21975h(Object obj) {
        if (m21973f()) {
            return -1;
        }
        int iM22257a = AbstractC12757zd.m22257a(obj);
        int iM21974g = m21974g();
        Object obj2 = this.f46751a;
        Objects.requireNonNull(obj2);
        int iM22248b = AbstractC12740yd.m22248b(iM22257a & iM21974g, obj2);
        if (iM22248b != 0) {
            int i11 = ~iM21974g;
            int i12 = iM22257a & i11;
            do {
                int i13 = iM22248b - 1;
                int i14 = m21968a()[i13];
                if ((i14 & i11) == i12 && AbstractC12364de.m21889a(obj, m21969b()[i13])) {
                    return i13;
                }
                iM22248b = i14 & iM21974g;
            } while (iM22248b != 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public final int m21976i(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objM22249c = AbstractC12740yd.m22249c(i12);
        if (i14 != 0) {
            AbstractC12740yd.m22250d(i13 & i15, i14 + 1, objM22249c);
        }
        Object obj = this.f46751a;
        Objects.requireNonNull(obj);
        int[] iArrM21968a = m21968a();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iM22248b = AbstractC12740yd.m22248b(i16, obj);
            while (iM22248b != 0) {
                int i17 = iM22248b - 1;
                int i18 = iArrM21968a[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iM22248b2 = AbstractC12740yd.m22248b(i21, objM22249c);
                AbstractC12740yd.m22250d(i21, iM22248b, objM22249c);
                iArrM21968a[i17] = ((~i15) & i19) | (iM22248b2 & i15);
                iM22248b = i18 & i11;
            }
        }
        this.f46751a = objM22249c;
        this.f46755e = ((32 - Integer.numberOfLeadingZeros(i15)) & 31) | (this.f46755e & (-32));
        return i15;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final Object m21977j(Object obj) {
        if (!m21973f()) {
            int iM21974g = m21974g();
            Object obj2 = this.f46751a;
            Objects.requireNonNull(obj2);
            int iM22247a = AbstractC12740yd.m22247a(obj, null, iM21974g, obj2, m21968a(), m21969b(), null);
            if (iM22247a != -1) {
                Object obj3 = m21970c()[iM22247a];
                m21972e(iM22247a, iM21974g);
                this.f46756f--;
                this.f46755e += 32;
                return obj3;
            }
        }
        return f46748M;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C12421h c12421h = this.f46757s;
        if (c12421h != null) {
            return c12421h;
        }
        C12421h c12421h2 = new C12421h(this, 1);
        this.f46757s = c12421h2;
        return c12421h2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        int i12 = 32;
        if (m21973f()) {
            if (!m21973f()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i13 = this.f46755e;
            int iMax = Math.max(i13 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f46751a = AbstractC12740yd.m22249c(iMax2);
            this.f46755e = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f46755e & (-32));
            this.f46752b = new int[i13];
            this.f46753c = new Object[i13];
            this.f46754d = new Object[i13];
        }
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            return mapM21971d.put(obj, obj2);
        }
        int[] iArrM21968a = m21968a();
        Object[] objArrM21969b = m21969b();
        Object[] objArrM21970c = m21970c();
        int i14 = this.f46756f;
        int i15 = i14 + 1;
        int iM22257a = AbstractC12757zd.m22257a(obj);
        int iM21974g = m21974g();
        int i16 = iM22257a & iM21974g;
        Object obj3 = this.f46751a;
        Objects.requireNonNull(obj3);
        int iM22248b = AbstractC12740yd.m22248b(i16, obj3);
        if (iM22248b == 0) {
            if (i15 > iM21974g) {
                iM21974g = m21976i(iM21974g, (iM21974g + 1) * (iM21974g < 32 ? 4 : 2), iM22257a, i14);
            } else {
                Object obj4 = this.f46751a;
                Objects.requireNonNull(obj4);
                AbstractC12740yd.m22250d(i16, i15, obj4);
            }
            i11 = 1;
        } else {
            int i17 = ~iM21974g;
            int i18 = iM22257a & i17;
            int i19 = 0;
            while (true) {
                int i21 = iM22248b - 1;
                int i22 = iArrM21968a[i21];
                i11 = 1;
                int i23 = i22 & i17;
                int i24 = i12;
                if (i23 == i18 && AbstractC12364de.m21889a(obj, objArrM21969b[i21])) {
                    Object obj5 = objArrM21970c[i21];
                    objArrM21970c[i21] = obj2;
                    return obj5;
                }
                int i25 = i22 & iM21974g;
                int i26 = i19 + 1;
                if (i25 == 0) {
                    if (i26 < 9) {
                        if (i15 <= iM21974g) {
                            iArrM21968a[i21] = (i15 & iM21974g) | i23;
                            break;
                        }
                        iM21974g = m21976i(iM21974g, (iM21974g + 1) * (iM21974g < i24 ? 4 : 2), iM22257a, i14);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m21974g() + 1, 1.0f);
                    int i27 = isEmpty() ? -1 : 0;
                    while (i27 >= 0) {
                        linkedHashMap.put(m21969b()[i27], m21970c()[i27]);
                        int i28 = i27 + 1;
                        i27 = i28 < this.f46756f ? i28 : -1;
                    }
                    this.f46751a = linkedHashMap;
                    this.f46752b = null;
                    this.f46753c = null;
                    this.f46754d = null;
                    this.f46755e += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i19 = i26;
                iM22248b = i25;
                i12 = i24;
            }
        }
        int length = m21968a().length;
        if (i15 > length) {
            int i29 = i11;
            int iMin = Math.min(1073741823, (Math.max(i29, length >>> 1) + length) | i29);
            if (iMin != length) {
                this.f46752b = Arrays.copyOf(m21968a(), iMin);
                this.f46753c = Arrays.copyOf(m21969b(), iMin);
                this.f46754d = Arrays.copyOf(m21970c(), iMin);
            }
        }
        m21968a()[i14] = (~iM21974g) & iM22257a;
        m21969b()[i14] = obj;
        m21970c()[i14] = obj2;
        this.f46756f = i15;
        this.f46755e += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapM21971d = m21971d();
        if (mapM21971d != null) {
            return mapM21971d.remove(obj);
        }
        Object objM21977j = m21977j(obj);
        if (objM21977j == f46748M) {
            return null;
        }
        return objM21977j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapM21971d = m21971d();
        return mapM21971d != null ? mapM21971d.size() : this.f46756f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C11362w c11362w = this.f46750L;
        if (c11362w != null) {
            return c11362w;
        }
        C11362w c11362w2 = new C11362w(this, 2);
        this.f46750L = c11362w2;
        return c11362w2;
    }
}
