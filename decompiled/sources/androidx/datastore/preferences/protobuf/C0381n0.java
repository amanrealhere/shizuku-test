package androidx.datastore.preferences.protobuf;

import p277l4.C6575i;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0381n0 {

    /* JADX INFO: renamed from: a */
    public final C0378m0 f1700a;

    public C0381n0(EnumC0415y1 enumC0415y1, EnumC0415y1 enumC0415y2, C6575i c6575i) {
        this.f1700a = new C0378m0(enumC0415y1, enumC0415y2, c6575i);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0129  */
    /* JADX WARN: Code duplicated, block: B:45:0x013b  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0156  */
    /* JADX WARN: Code duplicated, block: B:50:0x015f  */
    /* JADX WARN: Code duplicated, block: B:51:0x016c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0170  */
    /* JADX WARN: Code duplicated, block: B:55:0x017f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0188  */
    /* JADX WARN: Code duplicated, block: B:58:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0198  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01da  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fa  */
    /* JADX INFO: renamed from: a */
    public static int m1149a(C0378m0 c0378m0, Object obj, Object obj2) {
        int iM1120l;
        int iMo886a;
        int iM1119k;
        int i11;
        EnumC0415y1 enumC0415y1;
        int iM1118j;
        int iMo886a2;
        int iM1119k2;
        EnumC0415y1 enumC0415y2 = c0378m0.f1696a;
        int i12 = C0395s.f1722c;
        int iM1120l2 = 1;
        int iM1118j2 = C0377m.m1118j(1);
        EnumC0415y1 enumC0415y3 = EnumC0415y1.GROUP;
        if (enumC0415y2 == enumC0415y3) {
            iM1118j2 *= 2;
        }
        int[] iArr = AbstractC0392r.f1719b;
        switch (iArr[enumC0415y2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                iM1120l = 8;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue >> 31) ^ (iIntValue << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue >> 63) ^ (jLongValue << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                ((Float) obj).getClass();
                iM1120l = 4;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                iM1120l = C0377m.m1120l(((Long) obj).longValue());
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                iM1120l = C0377m.m1120l(((Long) obj).longValue());
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 5:
                iM1120l = C0377m.m1120l(((Integer) obj).intValue());
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 6:
                ((Long) obj).getClass();
                iM1120l = 8;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 7:
                ((Integer) obj).getClass();
                iM1120l = 4;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 8:
                ((Boolean) obj).getClass();
                iM1120l = 1;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                iM1120l = ((AbstractC0341a0) ((AbstractC0340a) obj)).mo886a(null);
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                iMo886a = ((AbstractC0341a0) ((AbstractC0340a) obj)).mo886a(null);
                iM1119k = C0377m.m1119k(iMo886a);
                iM1120l = iMo886a + iM1119k;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof C0356f) {
                    iMo886a = ((C0356f) obj).size();
                    iM1119k = C0377m.m1119k(iMo886a);
                    iM1120l = iMo886a + iM1119k;
                } else {
                    iM1120l = C0377m.m1117i((String) obj);
                }
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                if (obj instanceof C0356f) {
                    iMo886a = ((C0356f) obj).size();
                    iM1119k = C0377m.m1119k(iMo886a);
                } else {
                    iMo886a = ((byte[]) obj).length;
                    iM1119k = C0377m.m1119k(iMo886a);
                }
                iM1120l = iMo886a + iM1119k;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 13:
                iM1120l = C0377m.m1119k(((Integer) obj).intValue());
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iM1120l = 4;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 15:
                ((Long) obj).getClass();
                iM1120l = 8;
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue16 = ((Integer) obj).intValue();
                iM1120l = C0377m.m1119k((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue17 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue17 = ((Long) obj).longValue();
                iM1120l = C0377m.m1120l((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue18 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 18:
                iM1120l = C0377m.m1120l(((Integer) obj).intValue());
                i11 = iM1120l + iM1118j2;
                enumC0415y1 = c0378m0.f1697b;
                iM1118j = C0377m.m1118j(2);
                if (enumC0415y1 == enumC0415y3) {
                    iM1118j *= 2;
                }
                switch (iArr[enumC0415y1.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 2:
                        ((Float) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 3:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 4:
                        iM1120l2 = C0377m.m1120l(((Long) obj2).longValue());
                        return iM1120l2 + iM1118j + i11;
                    case 5:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 6:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 7:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iM1120l2 + iM1118j + i11;
                    case 9:
                        iM1120l2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        return iM1120l2 + iM1118j + i11;
                    case 10:
                        iMo886a2 = ((AbstractC0341a0) ((AbstractC0340a) obj2)).mo886a(null);
                        iM1119k2 = C0377m.m1119k(iMo886a2);
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 11:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                            iM1120l2 = iM1119k2 + iMo886a2;
                        } else {
                            iM1120l2 = C0377m.m1117i((String) obj2);
                        }
                        return iM1120l2 + iM1118j + i11;
                    case 12:
                        if (obj2 instanceof C0356f) {
                            iMo886a2 = ((C0356f) obj2).size();
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        } else {
                            iMo886a2 = ((byte[]) obj2).length;
                            iM1119k2 = C0377m.m1119k(iMo886a2);
                        }
                        iM1120l2 = iM1119k2 + iMo886a2;
                        return iM1120l2 + iM1118j + i11;
                    case 13:
                        iM1120l2 = C0377m.m1119k(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1120l2 = 4;
                        return iM1120l2 + iM1118j + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1120l2 = 8;
                        return iM1120l2 + iM1118j + i11;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iM1120l2 = C0377m.m1119k((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iM1120l2 = C0377m.m1120l((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iM1120l2 + iM1118j + i11;
                    case 18:
                        iM1120l2 = C0377m.m1120l(((Integer) obj2).intValue());
                        return iM1120l2 + iM1118j + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
