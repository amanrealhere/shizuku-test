package p370p8;

import android.util.SparseArray;

/* JADX INFO: renamed from: p8.u */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8206u {
    MOBILE(0),
    WIFI(1),
    MOBILE_MMS(2),
    MOBILE_SUPL(3),
    MOBILE_DUN(4),
    MOBILE_HIPRI(5),
    WIMAX(6),
    BLUETOOTH(7),
    DUMMY(8),
    ETHERNET(9),
    MOBILE_FOTA(10),
    MOBILE_IMS(11),
    MOBILE_CBS(12),
    WIFI_P2P(13),
    MOBILE_IA(14),
    MOBILE_EMERGENCY(15),
    PROXY(16),
    VPN(17),
    NONE(-1);

    private static final SparseArray<EnumC8206u> valueMap;
    private final int value;

    static {
        EnumC8206u enumC8206u = MOBILE;
        EnumC8206u enumC8206u2 = WIFI;
        EnumC8206u enumC8206u3 = MOBILE_MMS;
        EnumC8206u enumC8206u4 = MOBILE_SUPL;
        EnumC8206u enumC8206u5 = MOBILE_DUN;
        EnumC8206u enumC8206u6 = MOBILE_HIPRI;
        EnumC8206u enumC8206u7 = WIMAX;
        EnumC8206u enumC8206u8 = BLUETOOTH;
        EnumC8206u enumC8206u9 = DUMMY;
        EnumC8206u enumC8206u10 = ETHERNET;
        EnumC8206u enumC8206u11 = MOBILE_FOTA;
        EnumC8206u enumC8206u12 = MOBILE_IMS;
        EnumC8206u enumC8206u13 = MOBILE_CBS;
        EnumC8206u enumC8206u14 = WIFI_P2P;
        EnumC8206u enumC8206u15 = MOBILE_IA;
        EnumC8206u enumC8206u16 = MOBILE_EMERGENCY;
        EnumC8206u enumC8206u17 = PROXY;
        EnumC8206u enumC8206u18 = VPN;
        EnumC8206u enumC8206u19 = NONE;
        SparseArray<EnumC8206u> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, enumC8206u);
        sparseArray.put(1, enumC8206u2);
        sparseArray.put(2, enumC8206u3);
        sparseArray.put(3, enumC8206u4);
        sparseArray.put(4, enumC8206u5);
        sparseArray.put(5, enumC8206u6);
        sparseArray.put(6, enumC8206u7);
        sparseArray.put(7, enumC8206u8);
        sparseArray.put(8, enumC8206u9);
        sparseArray.put(9, enumC8206u10);
        sparseArray.put(10, enumC8206u11);
        sparseArray.put(11, enumC8206u12);
        sparseArray.put(12, enumC8206u13);
        sparseArray.put(13, enumC8206u14);
        sparseArray.put(14, enumC8206u15);
        sparseArray.put(15, enumC8206u16);
        sparseArray.put(16, enumC8206u17);
        sparseArray.put(17, enumC8206u18);
        sparseArray.put(-1, enumC8206u19);
    }

    EnumC8206u(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC8206u m17306a(int i11) {
        return valueMap.get(i11);
    }

    /* JADX INFO: renamed from: b */
    public final int m17307b() {
        return this.value;
    }
}
