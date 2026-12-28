package ac;

import co.AbstractC1708a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.routine.CaptureRoutineContract;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import p104dv.AbstractC4040a;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0236v implements Map, Serializable {

    /* JADX INFO: renamed from: s */
    public static final C0236v f713s = new C0236v(0, null, new Object[0]);

    /* JADX INFO: renamed from: a */
    public transient C0233s f714a;

    /* JADX INFO: renamed from: b */
    public transient C0234t f715b;

    /* JADX INFO: renamed from: c */
    public transient C0235u f716c;

    /* JADX INFO: renamed from: d */
    public final transient Object f717d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f718e;

    /* JADX INFO: renamed from: f */
    public final transient int f719f;

    public C0236v(int i11, Object obj, Object[] objArr) {
        this.f717d = obj;
        this.f718e = objArr;
        this.f719f = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C0236v m556a(Map map) {
        if ((map instanceof C0236v) && !(map instanceof SortedMap)) {
            return (C0236v) map;
        }
        Set setEntrySet = map.entrySet();
        C0222h c0222h = new C0222h(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        c0222h.m545t(setEntrySet);
        return c0222h.m534e(true);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: b */
    public static C0236v m557b(int i11, Object[] objArr, C0222h c0222h) {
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
        C0221g c0221g;
        boolean z13;
        int i14 = i11;
        Object[] objArrCopyOf = objArr;
        if (i14 == 0) {
            return f713s;
        }
        C0221g c0221g2 = null;
        ?? r12 = 0;
        C0221g c0221g3 = null;
        C0221g c0221g4 = null;
        boolean z14 = false;
        int i15 = 1;
        if (i14 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C0236v(1, null, objArrCopyOf);
        }
        AbstractC12580pf.m22113j(i14, objArrCopyOf.length >> 1);
        int iM549q = AbstractC0223i.m549q(i14);
        char c13 = 2;
        if (i14 != 1) {
            int i16 = iM549q - 1;
            if (iM549q <= 128) {
                byte[] bArr = new byte[iM549q];
                Arrays.fill(bArr, (byte) -1);
                int i17 = 0;
                int i18 = 0;
                while (i17 < i14) {
                    int i19 = i17 * 2;
                    int i21 = i18 * 2;
                    Object obj = objArrCopyOf[i19];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i19 ^ i15];
                    Objects.requireNonNull(obj2);
                    int iM11467d = AbstractC4040a.m11467d(obj.hashCode());
                    while (true) {
                        int i22 = iM11467d & i16;
                        z11 = z14;
                        i13 = i15;
                        int i23 = bArr[i22] & 255;
                        if (i23 == 255) {
                            bArr[i22] = (byte) i21;
                            if (i18 < i17) {
                                objArrCopyOf[i21] = obj;
                                objArrCopyOf[i21 ^ 1] = obj2;
                            }
                            i18++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i23 == true ? 1 : 0])) {
                            int i24 = ~i23;
                            Object obj3 = objArrCopyOf[i24 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            c0221g3 = new C0221g(obj, obj2, obj3);
                            objArrCopyOf[i24 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iM11467d = i22 + 1;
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
                    r12 = bArr;
                    z13 = z9;
                } else {
                    sArr = new Object[3];
                    sArr[z9 ? 1 : 0] = bArr;
                    sArr[i12] = Integer.valueOf(i18);
                    sArr[2] = c0221g3;
                    r12 = sArr;
                    z13 = z9;
                }
            } else {
                z9 = false;
                i12 = 1;
                if (iM549q <= 32768) {
                    sArr = new short[iM549q];
                    Arrays.fill(sArr, (short) -1);
                    int i25 = 0;
                    for (int i26 = 0; i26 < i14; i26++) {
                        int i27 = i26 * 2;
                        int i28 = i25 * 2;
                        Object obj4 = objArrCopyOf[i27];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i27 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM11467d2 = AbstractC4040a.m11467d(obj4.hashCode());
                        while (true) {
                            int i29 = iM11467d2 & i16;
                            int i31 = sArr[i29] & 65535;
                            if (i31 == 65535) {
                                sArr[i29] = (short) i28;
                                if (i25 < i26) {
                                    objArrCopyOf[i28] = obj4;
                                    objArrCopyOf[i28 ^ 1] = obj5;
                                }
                                i25++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i31 == true ? 1 : 0])) {
                                int i32 = ~i31;
                                Object obj6 = objArrCopyOf[i32 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                c0221g4 = new C0221g(obj4, obj5, obj6);
                                objArrCopyOf[i32 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iM11467d2 = i29 + 1;
                        }
                    }
                    if (i25 == i14) {
                        r12 = sArr;
                        z13 = z9;
                    } else {
                        r12 = new Object[]{sArr, Integer.valueOf(i25), c0221g4};
                        z13 = z9;
                    }
                } else {
                    int[] iArr = new int[iM549q];
                    Arrays.fill(iArr, -1);
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < i14) {
                        int i35 = i33 * 2;
                        int i36 = i34 * 2;
                        Object obj7 = objArrCopyOf[i35];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i35 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iM11467d3 = AbstractC4040a.m11467d(obj7.hashCode());
                        while (true) {
                            int i37 = iM11467d3 & i16;
                            int i38 = iArr[i37];
                            if (i38 == -1) {
                                iArr[i37] = i36;
                                if (i34 < i33) {
                                    objArrCopyOf[i36] = obj7;
                                    objArrCopyOf[i36 ^ 1] = obj8;
                                }
                                i34++;
                                c12 = c13;
                                break;
                            }
                            c12 = c13;
                            if (obj7.equals(objArrCopyOf[i38])) {
                                int i39 = i38 ^ 1;
                                Object obj9 = objArrCopyOf[i39];
                                Objects.requireNonNull(obj9);
                                c0221g2 = new C0221g(obj7, obj8, obj9);
                                objArrCopyOf[i39] = obj8;
                                break;
                            }
                            iM11467d3 = i37 + 1;
                            c13 = c12;
                        }
                        i33++;
                        c13 = c12;
                    }
                    c11 = c13;
                    if (i34 == i14) {
                        r5 = iArr;
                        r16 = z9;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i34);
                        objArr3[c11] = c0221g2;
                        r5 = objArr3;
                        r16 = z9;
                    }
                }
            }
            z12 = r5 instanceof Object[];
            r11 = r5;
            if (z12) {
                objArr2 = (Object[]) r5;
                c0221g = (C0221g) objArr2[c11];
                if (c0222h != null) {
                    throw c0221g.m525a();
                }
                c0222h.f678d = c0221g;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i12]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                r11 = obj10;
                i14 = iIntValue;
            }
            return new C0236v(i14, r11, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z13 = false;
        i12 = 1;
        c11 = 2;
        r5 = r12;
        r16 = z13;
        z12 = r5 instanceof Object[];
        r11 = r5;
        if (z12) {
            objArr2 = (Object[]) r5;
            c0221g = (C0221g) objArr2[c11];
            if (c0222h != null) {
                throw c0221g.m525a();
            }
            c0222h.f678d = c0221g;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i12]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 * 2);
            r11 = obj11;
            i14 = iIntValue2;
        }
        return new C0236v(i14, r11, objArrCopyOf);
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
        C0235u c0235u = this.f716c;
        if (c0235u == null) {
            c0235u = new C0235u(1, this.f719f, this.f718e);
            this.f716c = c0235u;
        }
        return c0235u.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0233s c0233s = this.f714a;
        if (c0233s != null) {
            return c0233s;
        }
        C0233s c0233s2 = new C0233s(this, this.f718e, this.f719f);
        this.f714a = c0233s2;
        return c0233s2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((AbstractC0223i) entrySet()).equals(((Map) obj).entrySet());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f718e;
            if (this.f719f == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f717d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM11467d = AbstractC4040a.m11467d(obj.hashCode());
                    while (true) {
                        int i11 = iM11467d & length;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                        } else {
                            iM11467d = i11 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM11467d2 = AbstractC4040a.m11467d(obj.hashCode());
                    while (true) {
                        int i13 = iM11467d2 & length2;
                        int i14 = sArr[i13] & 65535;
                        if (i14 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i14])) {
                            obj2 = objArr[i14 ^ 1];
                        } else {
                            iM11467d2 = i13 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM11467d3 = AbstractC4040a.m11467d(obj.hashCode());
                    while (true) {
                        int i15 = iM11467d3 & length3;
                        int i16 = iArr[i15];
                        if (i16 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i16])) {
                            obj2 = objArr[i16 ^ 1];
                        } else {
                            iM11467d3 = i15 + 1;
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
        C0233s c0233s = this.f714a;
        if (c0233s == null) {
            c0233s = new C0233s(this, this.f718e, this.f719f);
            this.f714a = c0233s;
        }
        Iterator it = c0233s.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0234t c0234t = this.f715b;
        if (c0234t != null) {
            return c0234t;
        }
        C0234t c0234t2 = new C0234t(this, new C0235u(0, this.f719f, this.f718e));
        this.f715b = c0234t2;
        return c0234t2;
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
        return this.f719f;
    }

    public final String toString() {
        int i11 = this.f719f;
        AbstractC1708a.m3538b(i11, CaptureRoutineContract.Tool.PARAM_SIZE);
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i11) * 8, 1073741824L));
        sb2.append('{');
        AbstractC0239y it = ((C0233s) entrySet()).iterator();
        boolean z9 = true;
        while (true) {
            AbstractC0215a abstractC0215a = (AbstractC0215a) it;
            if (!abstractC0215a.hasNext()) {
                sb2.append('}');
                return sb2.toString();
            }
            Map.Entry entry = (Map.Entry) abstractC0215a.next();
            if (!z9) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z9 = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0235u c0235u = this.f716c;
        if (c0235u != null) {
            return c0235u;
        }
        C0235u c0235u2 = new C0235u(1, this.f719f, this.f718e);
        this.f716c = c0235u2;
        return c0235u2;
    }
}
