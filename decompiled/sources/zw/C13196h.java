package zw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p106dy.C4075x;
import p358ov.EnumC8042l;
import p432rv.InterfaceC9182a0;
import p488uv.C10467z;

/* JADX INFO: renamed from: zw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C13196h {
    /* JADX INFO: renamed from: a */
    public static C13190b m22667a(List list, InterfaceC9182a0 interfaceC9182a0, EnumC8042l enumC8042l) {
        List listM15762v0 = AbstractC7332o.m15762v0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM15762v0.iterator();
        while (it.hasNext()) {
            AbstractC13195g abstractC13195gM22668b = m22668b(it.next(), null);
            if (abstractC13195gM22668b != null) {
                arrayList.add(abstractC13195gM22668b);
            }
        }
        return interfaceC9182a0 != null ? new C13214z(arrayList, interfaceC9182a0.mo16225e().m17096q(enumC8042l)) : new C13190b(arrayList, new C4075x(26, enumC8042l));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: b */
    public static AbstractC13195g m22668b(Object obj, C10467z c10467z) {
        if (obj instanceof Byte) {
            return new C13192d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C13212x(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C13199k(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C13210v(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C13193e((Character) obj);
        }
        if (obj instanceof Float) {
            return new C13191c(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C13191c(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C13191c((Boolean) obj);
        }
        if (obj instanceof String) {
            return new C13213y((String) obj);
        }
        boolean z9 = obj instanceof byte[];
        ?? M15779i = C7339v.f30921a;
        int i11 = 0;
        if (z9) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    M15779i = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i11 < length2) {
                        M15779i.add(Byte.valueOf(bArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Byte.valueOf(bArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    M15779i = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i11 < length4) {
                        M15779i.add(Short.valueOf(sArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Short.valueOf(sArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.SHORT);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length5 = iArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    M15779i = new ArrayList(iArr.length);
                    int length6 = iArr.length;
                    while (i11 < length6) {
                        M15779i.add(Integer.valueOf(iArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Integer.valueOf(iArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length7 = jArr.length;
            if (length7 != 0) {
                if (length7 != 1) {
                    M15779i = new ArrayList(jArr.length);
                    int length8 = jArr.length;
                    while (i11 < length8) {
                        M15779i.add(Long.valueOf(jArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Long.valueOf(jArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length9 = cArr.length;
            if (length9 != 0) {
                if (length9 != 1) {
                    M15779i = new ArrayList(cArr.length);
                    int length10 = cArr.length;
                    while (i11 < length10) {
                        M15779i.add(Character.valueOf(cArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Character.valueOf(cArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.CHAR);
        }
        if (obj instanceof float[]) {
            return m22667a(AbstractC7329l.m15680N((float[]) obj), c10467z, EnumC8042l.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length11 = dArr.length;
            if (length11 != 0) {
                if (length11 != 1) {
                    M15779i = new ArrayList(dArr.length);
                    int length12 = dArr.length;
                    while (i11 < length12) {
                        M15779i.add(Double.valueOf(dArr[i11]));
                        i11++;
                    }
                } else {
                    M15779i = AbstractC7333p.m15779i(Double.valueOf(dArr[0]));
                }
            }
            return m22667a(M15779i, c10467z, EnumC8042l.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new C13211w(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        int length13 = zArr.length;
        if (length13 != 0) {
            if (length13 != 1) {
                M15779i = new ArrayList(zArr.length);
                int length14 = zArr.length;
                while (i11 < length14) {
                    M15779i.add(Boolean.valueOf(zArr[i11]));
                    i11++;
                }
            } else {
                M15779i = AbstractC7333p.m15779i(Boolean.valueOf(zArr[0]));
            }
        }
        return m22667a(M15779i, c10467z, EnumC8042l.BOOLEAN);
    }
}
