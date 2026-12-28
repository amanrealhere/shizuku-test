package ge;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ge.d */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5134d {
    private static final /* synthetic */ EnumC5134d[] $VALUES;
    public static final EnumC5134d DANA;
    public static final EnumC5134d EMVCo_BHARAT;
    public static final EnumC5134d EMVCo_IND;
    public static final EnumC5134d EMVCo_OTHER;
    public static final EnumC5134d EMVCo_PIX;
    public static final EnumC5134d PAYTM;
    public static final EnumC5134d UPI;
    public static final EnumC5134d UPI_PAYTM;

    static {
        EnumC5134d enumC5134d = new EnumC5134d("UPI", 0);
        UPI = enumC5134d;
        EnumC5134d enumC5134d2 = new EnumC5134d("PAYTM", 1);
        PAYTM = enumC5134d2;
        EnumC5134d enumC5134d3 = new EnumC5134d("UPI_PAYTM", 2);
        UPI_PAYTM = enumC5134d3;
        EnumC5134d enumC5134d4 = new EnumC5134d("DANA", 3);
        DANA = enumC5134d4;
        EnumC5134d enumC5134d5 = new EnumC5134d("EMVCo_IND", 4);
        EMVCo_IND = enumC5134d5;
        EnumC5134d enumC5134d6 = new EnumC5134d("EMVCo_PIX", 5);
        EMVCo_PIX = enumC5134d6;
        EnumC5134d enumC5134d7 = new EnumC5134d("EMVCo_BHARAT", 6);
        EMVCo_BHARAT = enumC5134d7;
        EnumC5134d enumC5134d8 = new EnumC5134d("EMVCo_OTHER", 7);
        EMVCo_OTHER = enumC5134d8;
        $VALUES = new EnumC5134d[]{enumC5134d, enumC5134d2, enumC5134d3, enumC5134d4, enumC5134d5, enumC5134d6, enumC5134d7, enumC5134d8};
    }

    public static EnumC5134d valueOf(String str) {
        return (EnumC5134d) Enum.valueOf(EnumC5134d.class, str);
    }

    public static EnumC5134d[] values() {
        return (EnumC5134d[]) $VALUES.clone();
    }
}
