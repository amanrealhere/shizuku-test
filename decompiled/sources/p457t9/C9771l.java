package p457t9;

import ac.C0222h;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p545x9.AbstractC11903u9;
import p545x9.AbstractC11927w9;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t9.l */
/* JADX INFO: loaded from: classes.dex */
public final class C9771l implements Map, Serializable {

    /* JADX INFO: renamed from: s */
    public static final C9771l f40159s = new C9771l(0, null, new Object[0]);

    /* JADX INFO: renamed from: a */
    public transient C9768i f40160a;

    /* JADX INFO: renamed from: b */
    public transient C9769j f40161b;

    /* JADX INFO: renamed from: c */
    public transient C9770k f40162c;

    /* JADX INFO: renamed from: d */
    public final transient Object f40163d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f40164e;

    /* JADX INFO: renamed from: f */
    public final transient int f40165f;

    public C9771l(int i11, Object obj, Object[] objArr) {
        this.f40163d = obj;
        this.f40164e = objArr;
        this.f40165f = i11;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01be  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: a */
    public static C9771l m19013a(int i11, Object[] objArr, C0222h c0222h) {
        int iHighestOneBit;
        boolean z9;
        int i12;
        char c11;
        ?? r5;
        char c12;
        short[] sArr;
        boolean z11;
        int i13;
        ?? r16;
        boolean z12;
        ?? r11;
        Object[] objArr2;
        C9764e c9764e;
        boolean z13;
        int i14 = i11;
        Object[] objArrCopyOf = objArr;
        if (i14 == 0) {
            return f40159s;
        }
        C9764e c9764e2 = null;
        ?? r12 = 0;
        C9764e c9764e3 = null;
        C9764e c9764e4 = null;
        boolean z14 = false;
        int i15 = 1;
        if (i14 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C9771l(1, null, objArrCopyOf);
        }
        AbstractC11903u9.m21299b(i14, objArrCopyOf.length >> 1);
        char c13 = 2;
        int iMax = Math.max(i14, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i14 != 1) {
            int i16 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i17 = 0;
                int i18 = 0;
                while (i17 < i14) {
                    int i19 = i18 + i18;
                    int i21 = i17 + i17;
                    Object obj = objArrCopyOf[i21];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i21 ^ i15];
                    Objects.requireNonNull(obj2);
                    int iM21314a = AbstractC11927w9.m21314a(obj.hashCode());
                    while (true) {
                        int i22 = iM21314a & i16;
                        z11 = z14;
                        i13 = i15;
                        int i23 = bArr[i22] & 255;
                        if (i23 == 255) {
                            bArr[i22] = (byte) i19;
                            if (i18 < i17) {
                                objArrCopyOf[i19] = obj;
                                objArrCopyOf[i19 ^ 1] = obj2;
                            }
                            i18++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i23 == true ? 1 : 0])) {
                            int i24 = ~i23;
                            Object obj3 = objArrCopyOf[i24 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            C9764e c9764e5 = new C9764e(obj, obj2, obj3);
                            objArrCopyOf[i24 == true ? 1 : 0] = obj2;
                            c9764e3 = c9764e5;
                            break;
                        }
                        iM21314a = i22 + 1;
                        z14 = z11;
                        i15 = i13;
                    }
                    i17++;
                    z14 = z11;
                    i15 = i13;
                }
                z9 = z14;
                i12 = i15;
                if (i18 == i14) {
                    c11 = 2;
                    r5 = bArr;
                    r16 = z9;
                } else {
                    sArr = new Object[3];
                    sArr[z9 ? 1 : 0] = bArr;
                    sArr[i12] = Integer.valueOf(i18);
                    sArr[2] = c9764e3;
                    r12 = sArr;
                    z13 = z9;
                }
            } else {
                z9 = false;
                i12 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i25 = 0;
                    for (int i26 = 0; i26 < i14; i26++) {
                        int i27 = i25 + i25;
                        int i28 = i26 + i26;
                        Object obj4 = objArrCopyOf[i28];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i28 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM21314a2 = AbstractC11927w9.m21314a(obj4.hashCode());
                        while (true) {
                            int i29 = iM21314a2 & i16;
                            char c14 = (char) sArr[i29];
                            if (c14 == 65535) {
                                sArr[i29] = (short) i27;
                                if (i25 < i26) {
                                    objArrCopyOf[i27] = obj4;
                                    objArrCopyOf[i27 ^ 1] = obj5;
                                }
                                i25++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c14])) {
                                int i31 = c14 ^ 1;
                                Object obj6 = objArrCopyOf[i31 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                C9764e c9764e6 = new C9764e(obj4, obj5, obj6);
                                objArrCopyOf[i31 == true ? 1 : 0] = obj5;
                                c9764e4 = c9764e6;
                                break;
                            }
                            iM21314a2 = i29 + 1;
                        }
                    }
                    if (i25 == i14) {
                        r12 = sArr;
                        z13 = z9;
                    } else {
                        r12 = new Object[]{sArr, Integer.valueOf(i25), c9764e4};
                        z13 = z9;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i32 = 0;
                    int i33 = 0;
                    while (i32 < i14) {
                        int i34 = i33 + i33;
                        int i35 = i32 + i32;
                        Object obj7 = objArrCopyOf[i35];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i35 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iM21314a3 = AbstractC11927w9.m21314a(obj7.hashCode());
                        while (true) {
                            int i36 = iM21314a3 & i16;
                            int i37 = iArr[i36];
                            if (i37 == -1) {
                                iArr[i36] = i34;
                                if (i33 < i32) {
                                    objArrCopyOf[i34] = obj7;
                                    objArrCopyOf[i34 ^ 1] = obj8;
                                }
                                i33++;
                                c12 = c13;
                                break;
                            }
                            c12 = c13;
                            if (obj7.equals(objArrCopyOf[i37])) {
                                int i38 = i37 ^ 1;
                                Object obj9 = objArrCopyOf[i38];
                                Objects.requireNonNull(obj9);
                                C9764e c9764e7 = new C9764e(obj7, obj8, obj9);
                                objArrCopyOf[i38] = obj8;
                                c9764e2 = c9764e7;
                                break;
                            }
                            iM21314a3 = i36 + 1;
                            c13 = c12;
                        }
                        i32++;
                        c13 = c12;
                    }
                    c11 = c13;
                    if (i33 == i14) {
                        r5 = iArr;
                        r16 = z9;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i33);
                        objArr3[c11] = c9764e2;
                        r5 = objArr3;
                        r16 = z9;
                    }
                }
            }
            z12 = r5 instanceof Object[];
            r11 = r5;
            if (z12) {
                objArr2 = (Object[]) r5;
                c9764e = (C9764e) objArr2[c11];
                if (c0222h != null) {
                    throw c9764e.m19012a();
                }
                c0222h.f678d = c9764e;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i12]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r11 = obj10;
                i14 = iIntValue;
            }
            return new C9771l(i14, r11, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z13 = false;
        i14 = 1;
        i12 = 1;
        c11 = 2;
        r5 = r12;
        r16 = z13;
        z12 = r5 instanceof Object[];
        r11 = r5;
        if (z12) {
            objArr2 = (Object[]) r5;
            c9764e = (C9764e) objArr2[c11];
            if (c0222h != null) {
                throw c9764e.m19012a();
            }
            c0222h.f678d = c9764e;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i12]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r11 = obj11;
            i14 = iIntValue2;
        }
        return new C9771l(i14, r11, objArrCopyOf);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C9770k c9770k = this.f40162c;
        if (c9770k == null) {
            c9770k = new C9770k(1, this.f40165f, this.f40164e);
            this.f40162c = c9770k;
        }
        return c9770k.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C9768i c9768i = this.f40160a;
        if (c9768i != null) {
            return c9768i;
        }
        C9768i c9768i2 = new C9768i(this, this.f40164e, this.f40165f);
        this.f40160a = c9768i2;
        return c9768i2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i11 = this.f40165f;
            Object[] objArr = this.f40164e;
            if (i11 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f40163d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM21314a = AbstractC11927w9.m21314a(obj.hashCode());
                    while (true) {
                        int i12 = iM21314a & length;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i13])) {
                            obj2 = objArr[i13 ^ 1];
                        } else {
                            iM21314a = i12 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM21314a2 = AbstractC11927w9.m21314a(obj.hashCode());
                    while (true) {
                        int i14 = iM21314a2 & length2;
                        char c11 = (char) sArr[i14];
                        if (c11 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c11])) {
                            obj2 = objArr[c11 ^ 1];
                        } else {
                            iM21314a2 = i14 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM21314a3 = AbstractC11927w9.m21314a(obj.hashCode());
                    while (true) {
                        int i15 = iM21314a3 & length3;
                        int i16 = iArr[i15];
                        if (i16 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i16])) {
                            obj2 = objArr[i16 ^ 1];
                        } else {
                            iM21314a3 = i15 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C9768i c9768i = this.f40160a;
        if (c9768i == null) {
            c9768i = new C9768i(this, this.f40164e, this.f40165f);
            this.f40160a = c9768i;
        }
        Iterator it = c9768i.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C9769j c9769j = this.f40161b;
        if (c9769j != null) {
            return c9769j;
        }
        C9769j c9769j2 = new C9769j(this, new C9770k(0, this.f40165f, this.f40164e));
        this.f40161b = c9769j2;
        return c9769j2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f40165f;
    }

    public final String toString() {
        int i11 = this.f40165f;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i11) * 8, 1073741824L));
        sb2.append('{');
        boolean z9 = true;
        for (Map.Entry entry : (C9768i) entrySet()) {
            if (!z9) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z9 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C9770k c9770k = this.f40162c;
        if (c9770k != null) {
            return c9770k;
        }
        C9770k c9770k2 = new C9770k(1, this.f40165f, this.f40164e);
        this.f40162c = c9770k2;
        return c9770k2;
    }
}
