package androidx.datastore.preferences.protobuf;

import com.sec.spac.shaded.google.protobuf.C3495r0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0376l1 {
    /* JADX INFO: renamed from: a */
    public static C0373k1 m1114a(Object obj) {
        AbstractC0341a0 abstractC0341a0 = (AbstractC0341a0) obj;
        C0373k1 c0373k1 = abstractC0341a0.unknownFields;
        if (c0373k1 != C0373k1.f1680f) {
            return c0373k1;
        }
        C0373k1 c0373k2 = new C0373k1(0, new int[8], new Object[8], true);
        abstractC0341a0.unknownFields = c0373k2;
        return c0373k2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1115b(int i11, C0371k c0371k, Object obj) throws C0354e0, C3495r0 {
        int i12 = c0371k.f1675b;
        AbstractC0365i abstractC0365i = (AbstractC0365i) c0371k.f1678e;
        int i13 = i12 >>> 3;
        int i14 = i12 & 7;
        if (i14 == 0) {
            c0371k.m1036K0(0);
            ((C0373k1) obj).m1110c(i13 << 3, Long.valueOf(abstractC0365i.mo983n()));
            return true;
        }
        if (i14 == 1) {
            c0371k.m1036K0(1);
            ((C0373k1) obj).m1110c((i13 << 3) | 1, Long.valueOf(abstractC0365i.mo980k()));
            return true;
        }
        if (i14 == 2) {
            ((C0373k1) obj).m1110c((i13 << 3) | 2, c0371k.m1090s());
            return true;
        }
        if (i14 != 3) {
            if (i14 == 4) {
                return false;
            }
            if (i14 != 5) {
                throw C0354e0.m919b();
            }
            c0371k.m1036K0(5);
            ((C0373k1) obj).m1110c(5 | (i13 << 3), Integer.valueOf(abstractC0365i.mo979j()));
            return true;
        }
        C0373k1 c0373k1 = new C0373k1(0, new int[8], new Object[8], true);
        int i15 = i13 << 3;
        int i16 = i15 | 4;
        int i17 = i11 + 1;
        if (i17 >= 100) {
            throw new C0354e0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0371k.m1058c() != Integer.MAX_VALUE && m1115b(i17, c0371k, c0373k1)) {
        }
        if (i16 != c0371k.f1675b) {
            throw new C0354e0("Protocol message end-group tag did not match expected tag.");
        }
        if (c0373k1.f1685e) {
            c0373k1.f1685e = false;
        }
        ((C0373k1) obj).m1110c(i15 | 3, c0373k1);
        return true;
    }
}
