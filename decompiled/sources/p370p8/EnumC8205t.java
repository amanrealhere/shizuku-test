package p370p8;

import android.util.SparseArray;

/* JADX INFO: renamed from: p8.t */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8205t {
    UNKNOWN_MOBILE_SUBTYPE(0),
    GPRS(1),
    EDGE(2),
    UMTS(3),
    CDMA(4),
    EVDO_0(5),
    EVDO_A(6),
    RTT(7),
    HSDPA(8),
    HSUPA(9),
    HSPA(10),
    IDEN(11),
    EVDO_B(12),
    LTE(13),
    EHRPD(14),
    HSPAP(15),
    GSM(16),
    TD_SCDMA(17),
    IWLAN(18),
    LTE_CA(19),
    COMBINED(100);

    private static final SparseArray<EnumC8205t> valueMap;
    private final int value;

    static {
        EnumC8205t enumC8205t = UNKNOWN_MOBILE_SUBTYPE;
        EnumC8205t enumC8205t2 = GPRS;
        EnumC8205t enumC8205t3 = EDGE;
        EnumC8205t enumC8205t4 = UMTS;
        EnumC8205t enumC8205t5 = CDMA;
        EnumC8205t enumC8205t6 = EVDO_0;
        EnumC8205t enumC8205t7 = EVDO_A;
        EnumC8205t enumC8205t8 = RTT;
        EnumC8205t enumC8205t9 = HSDPA;
        EnumC8205t enumC8205t10 = HSUPA;
        EnumC8205t enumC8205t11 = HSPA;
        EnumC8205t enumC8205t12 = IDEN;
        EnumC8205t enumC8205t13 = EVDO_B;
        EnumC8205t enumC8205t14 = LTE;
        EnumC8205t enumC8205t15 = EHRPD;
        EnumC8205t enumC8205t16 = HSPAP;
        EnumC8205t enumC8205t17 = GSM;
        EnumC8205t enumC8205t18 = TD_SCDMA;
        EnumC8205t enumC8205t19 = IWLAN;
        EnumC8205t enumC8205t20 = LTE_CA;
        SparseArray<EnumC8205t> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, enumC8205t);
        sparseArray.put(1, enumC8205t2);
        sparseArray.put(2, enumC8205t3);
        sparseArray.put(3, enumC8205t4);
        sparseArray.put(4, enumC8205t5);
        sparseArray.put(5, enumC8205t6);
        sparseArray.put(6, enumC8205t7);
        sparseArray.put(7, enumC8205t8);
        sparseArray.put(8, enumC8205t9);
        sparseArray.put(9, enumC8205t10);
        sparseArray.put(10, enumC8205t11);
        sparseArray.put(11, enumC8205t12);
        sparseArray.put(12, enumC8205t13);
        sparseArray.put(13, enumC8205t14);
        sparseArray.put(14, enumC8205t15);
        sparseArray.put(15, enumC8205t16);
        sparseArray.put(16, enumC8205t17);
        sparseArray.put(17, enumC8205t18);
        sparseArray.put(18, enumC8205t19);
        sparseArray.put(19, enumC8205t20);
    }

    EnumC8205t(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC8205t m17304a(int i11) {
        return valueMap.get(i11);
    }

    /* JADX INFO: renamed from: b */
    public final int m17305b() {
        return this.value;
    }
}
