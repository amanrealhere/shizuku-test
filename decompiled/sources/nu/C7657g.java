package nu;

import bv.InterfaceC1209e;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11136jg;

/* JADX INFO: renamed from: nu.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7657g implements Map, Serializable, InterfaceC1209e {

    /* JADX INFO: renamed from: Z */
    public static final C7657g f32087Z;

    /* JADX INFO: renamed from: H */
    public int f32088H;

    /* JADX INFO: renamed from: L */
    public int f32089L;

    /* JADX INFO: renamed from: M */
    public C7658h f32090M;

    /* JADX INFO: renamed from: Q */
    public C7659i f32091Q;

    /* JADX INFO: renamed from: X */
    public C7658h f32092X;

    /* JADX INFO: renamed from: Y */
    public boolean f32093Y;

    /* JADX INFO: renamed from: a */
    public Object[] f32094a;

    /* JADX INFO: renamed from: b */
    public Object[] f32095b;

    /* JADX INFO: renamed from: c */
    public int[] f32096c;

    /* JADX INFO: renamed from: d */
    public int[] f32097d;

    /* JADX INFO: renamed from: e */
    public int f32098e;

    /* JADX INFO: renamed from: f */
    public int f32099f;

    /* JADX INFO: renamed from: s */
    public int f32100s;

    static {
        C7657g c7657g = new C7657g(0);
        c7657g.f32093Y = true;
        f32087Z = c7657g;
    }

    public C7657g() {
        this(8);
    }

    /* JADX INFO: renamed from: a */
    public final int m16185a(Object obj) {
        m16187c();
        while (true) {
            int iM16194j = m16194j(obj);
            int i11 = this.f32098e * 2;
            int length = this.f32097d.length / 2;
            if (i11 > length) {
                i11 = length;
            }
            int i12 = 0;
            while (true) {
                int[] iArr = this.f32097d;
                int i13 = iArr[iM16194j];
                if (i13 <= 0) {
                    int i14 = this.f32099f;
                    Object[] objArr = this.f32094a;
                    if (i14 >= objArr.length) {
                        m16191g(1);
                        break;
                    }
                    int i15 = i14 + 1;
                    this.f32099f = i15;
                    objArr[i14] = obj;
                    this.f32096c[i14] = iM16194j;
                    iArr[iM16194j] = i15;
                    this.f32089L++;
                    this.f32088H++;
                    if (i12 > this.f32098e) {
                        this.f32098e = i12;
                    }
                    return i14;
                }
                if (AbstractC6405j.m14274b(this.f32094a[i13 - 1], obj)) {
                    return -i13;
                }
                i12++;
                if (i12 > i11) {
                    m16195k(this.f32097d.length * 2);
                    break;
                }
                iM16194j = iM16194j == 0 ? this.f32097d.length - 1 : iM16194j - 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7657g m16186b() {
        m16187c();
        this.f32093Y = true;
        if (this.f32089L > 0) {
            return this;
        }
        C7657g c7657g = f32087Z;
        AbstractC6405j.m14276d(c7657g, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c7657g;
    }

    /* JADX INFO: renamed from: c */
    public final void m16187c() {
        if (this.f32093Y) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m16187c();
        int i11 = this.f32099f - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                int[] iArr = this.f32096c;
                int i13 = iArr[i12];
                if (i13 >= 0) {
                    this.f32097d[i13] = 0;
                    iArr[i12] = -1;
                }
                if (i12 == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        AbstractC11136jg.m20435b(0, this.f32099f, this.f32094a);
        Object[] objArr = this.f32095b;
        if (objArr != null) {
            AbstractC11136jg.m20435b(0, this.f32099f, objArr);
        }
        this.f32089L = 0;
        this.f32099f = 0;
        this.f32088H++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m16192h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m16193i(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m16188d(boolean z9) {
        int i11;
        Object[] objArr = this.f32095b;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = this.f32099f;
            if (i12 >= i11) {
                break;
            }
            int[] iArr = this.f32096c;
            int i14 = iArr[i12];
            if (i14 >= 0) {
                Object[] objArr2 = this.f32094a;
                objArr2[i13] = objArr2[i12];
                if (objArr != null) {
                    objArr[i13] = objArr[i12];
                }
                if (z9) {
                    iArr[i13] = i14;
                    this.f32097d[i14] = i13 + 1;
                }
                i13++;
            }
            i12++;
        }
        AbstractC11136jg.m20435b(i13, i11, this.f32094a);
        if (objArr != null) {
            AbstractC11136jg.m20435b(i13, this.f32099f, objArr);
        }
        this.f32099f = i13;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m16189e(Collection m9) {
        AbstractC6405j.m14278f(m9, "m");
        for (Object obj : m9) {
            if (obj != null) {
                try {
                    if (!m16190f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C7658h c7658h = this.f32092X;
        if (c7658h != null) {
            return c7658h;
        }
        C7658h c7658h2 = new C7658h(this, 0);
        this.f32092X = c7658h2;
        return c7658h2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f32089L == map.size() && m16189e(map.entrySet());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m16190f(Map.Entry entry) {
        AbstractC6405j.m14278f(entry, "entry");
        int iM16192h = m16192h(entry.getKey());
        if (iM16192h < 0) {
            return false;
        }
        Object[] objArr = this.f32095b;
        AbstractC6405j.m14275c(objArr);
        return AbstractC6405j.m14274b(objArr[iM16192h], entry.getValue());
    }

    /* JADX INFO: renamed from: g */
    public final void m16191g(int i11) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f32094a;
        int length = objArr.length;
        int i12 = this.f32099f;
        int i13 = length - i12;
        int i14 = i12 - this.f32089L;
        if (i13 < i11 && i13 + i14 >= i11 && i14 >= objArr.length / 4) {
            m16188d(true);
            return;
        }
        int i15 = i12 + i11;
        if (i15 < 0) {
            throw new OutOfMemoryError();
        }
        if (i15 > objArr.length) {
            int length2 = objArr.length;
            int i16 = length2 + (length2 >> 1);
            if (i16 - i15 < 0) {
                i16 = i15;
            }
            if (i16 - 2147483639 > 0) {
                i16 = i15 > 2147483639 ? EnumC1814f0.EDITION_MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i16);
            AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(...)");
            this.f32094a = objArrCopyOf2;
            Object[] objArr2 = this.f32095b;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i16);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f32095b = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f32096c, i16);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f32096c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i16 >= 1 ? i16 : 1) * 3);
            if (iHighestOneBit > this.f32097d.length) {
                m16195k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iM16192h = m16192h(obj);
        if (iM16192h < 0) {
            return null;
        }
        Object[] objArr = this.f32095b;
        AbstractC6405j.m14275c(objArr);
        return objArr[iM16192h];
    }

    /* JADX INFO: renamed from: h */
    public final int m16192h(Object obj) {
        int iM16194j = m16194j(obj);
        int i11 = this.f32098e;
        while (true) {
            int i12 = this.f32097d[iM16194j];
            if (i12 == 0) {
                return -1;
            }
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (AbstractC6405j.m14274b(this.f32094a[i13], obj)) {
                    return i13;
                }
            }
            i11--;
            if (i11 < 0) {
                return -1;
            }
            iM16194j = iM16194j == 0 ? this.f32097d.length - 1 : iM16194j - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        C7655e c7655e = new C7655e(this, 0);
        int i11 = 0;
        while (c7655e.hasNext()) {
            int i12 = c7655e.f20440a;
            C7657g c7657g = (C7657g) c7655e.f20443d;
            if (i12 >= c7657g.f32099f) {
                throw new NoSuchElementException();
            }
            c7655e.f20440a = i12 + 1;
            c7655e.f20441b = i12;
            Object obj = c7657g.f32094a[i12];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = c7657g.f32095b;
            AbstractC6405j.m14275c(objArr);
            Object obj2 = objArr[c7655e.f20441b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            c7655e.m11260e();
            i11 += iHashCode ^ iHashCode2;
        }
        return i11;
    }

    /* JADX INFO: renamed from: i */
    public final int m16193i(Object obj) {
        int i11 = this.f32099f;
        while (true) {
            i11--;
            if (i11 < 0) {
                return -1;
            }
            if (this.f32096c[i11] >= 0) {
                Object[] objArr = this.f32095b;
                AbstractC6405j.m14275c(objArr);
                if (AbstractC6405j.m14274b(objArr[i11], obj)) {
                    return i11;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f32089L == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m16194j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f32100s;
    }

    /* JADX INFO: renamed from: k */
    public final void m16195k(int i11) {
        int[] iArr;
        this.f32088H++;
        int i12 = 0;
        if (this.f32099f > this.f32089L) {
            m16188d(false);
        }
        this.f32097d = new int[i11];
        this.f32100s = Integer.numberOfLeadingZeros(i11) + 1;
        while (i12 < this.f32099f) {
            int i13 = i12 + 1;
            int iM16194j = m16194j(this.f32094a[i12]);
            int i14 = this.f32098e;
            while (true) {
                iArr = this.f32097d;
                if (iArr[iM16194j] == 0) {
                    break;
                }
                i14--;
                if (i14 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iM16194j = iM16194j == 0 ? iArr.length - 1 : iM16194j - 1;
            }
            iArr[iM16194j] = i13;
            this.f32096c[i12] = iM16194j;
            i12 = i13;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        C7658h c7658h = this.f32090M;
        if (c7658h != null) {
            return c7658h;
        }
        C7658h c7658h2 = new C7658h(this, 1);
        this.f32090M = c7658h2;
        return c7658h2;
    }

    /* JADX INFO: renamed from: l */
    public final void m16196l(int i11) {
        Object[] objArr = this.f32094a;
        AbstractC6405j.m14278f(objArr, "<this>");
        objArr[i11] = null;
        Object[] objArr2 = this.f32095b;
        if (objArr2 != null) {
            objArr2[i11] = null;
        }
        int length = this.f32096c[i11];
        int i12 = this.f32098e * 2;
        int length2 = this.f32097d.length / 2;
        if (i12 > length2) {
            i12 = length2;
        }
        int i13 = i12;
        int i14 = 0;
        int i15 = length;
        do {
            length = length == 0 ? this.f32097d.length - 1 : length - 1;
            i14++;
            if (i14 > this.f32098e) {
                this.f32097d[i15] = 0;
            } else {
                int[] iArr = this.f32097d;
                int i16 = iArr[length];
                if (i16 == 0) {
                    iArr[i15] = 0;
                } else {
                    if (i16 < 0) {
                        iArr[i15] = -1;
                    } else {
                        int i17 = i16 - 1;
                        int iM16194j = m16194j(this.f32094a[i17]) - length;
                        int[] iArr2 = this.f32097d;
                        if ((iM16194j & (iArr2.length - 1)) >= i14) {
                            iArr2[i15] = i16;
                            this.f32096c[i17] = i15;
                        }
                        i13--;
                    }
                    i15 = length;
                    i14 = 0;
                    i13--;
                }
            }
            this.f32096c[i11] = -1;
            this.f32089L--;
            this.f32088H++;
        } while (i13 >= 0);
        this.f32097d[i15] = -1;
        this.f32096c[i11] = -1;
        this.f32089L--;
        this.f32088H++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m16187c();
        int iM16185a = m16185a(obj);
        Object[] objArr = this.f32095b;
        if (objArr == null) {
            int length = this.f32094a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f32095b = objArr;
        }
        if (iM16185a >= 0) {
            objArr[iM16185a] = obj2;
            return null;
        }
        int i11 = (-iM16185a) - 1;
        Object obj3 = objArr[i11];
        objArr[i11] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        AbstractC6405j.m14278f(from, "from");
        m16187c();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m16191g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iM16185a = m16185a(entry.getKey());
            Object[] objArr = this.f32095b;
            if (objArr == null) {
                int length = this.f32094a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f32095b = objArr;
            }
            if (iM16185a >= 0) {
                objArr[iM16185a] = entry.getValue();
            } else {
                int i11 = (-iM16185a) - 1;
                if (!AbstractC6405j.m14274b(entry.getValue(), objArr[i11])) {
                    objArr[i11] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m16187c();
        int iM16192h = m16192h(obj);
        if (iM16192h < 0) {
            return null;
        }
        Object[] objArr = this.f32095b;
        AbstractC6405j.m14275c(objArr);
        Object obj2 = objArr[iM16192h];
        m16196l(iM16192h);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f32089L;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f32089L * 3) + 2);
        sb2.append("{");
        C7655e c7655e = new C7655e(this, 0);
        int i11 = 0;
        while (c7655e.hasNext()) {
            if (i11 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            int i12 = c7655e.f20440a;
            C7657g c7657g = (C7657g) c7655e.f20443d;
            if (i12 >= c7657g.f32099f) {
                throw new NoSuchElementException();
            }
            c7655e.f20440a = i12 + 1;
            c7655e.f20441b = i12;
            Object obj = c7657g.f32094a[i12];
            if (obj == c7657g) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = c7657g.f32095b;
            AbstractC6405j.m14275c(objArr);
            Object obj2 = objArr[c7655e.f20441b];
            if (obj2 == c7657g) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            c7655e.m11260e();
            i11++;
        }
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        C7659i c7659i = this.f32091Q;
        if (c7659i != null) {
            return c7659i;
        }
        C7659i c7659i2 = new C7659i(0, this);
        this.f32091Q = c7659i2;
        return c7659i2;
    }

    public C7657g(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i11];
        int[] iArr = new int[i11];
        int iHighestOneBit = Integer.highestOneBit((i11 < 1 ? 1 : i11) * 3);
        this.f32094a = objArr;
        this.f32095b = null;
        this.f32096c = iArr;
        this.f32097d = new int[iHighestOneBit];
        this.f32098e = 2;
        this.f32099f = 0;
        this.f32100s = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
