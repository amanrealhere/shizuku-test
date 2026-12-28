package p048c8;

/* JADX INFO: renamed from: c8.m */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1589m {
    STAR(1),
    POLYGON(2);

    private final int value;

    EnumC1589m(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1589m m3450a(int i11) {
        for (EnumC1589m enumC1589m : values()) {
            if (enumC1589m.value == i11) {
                return enumC1589m;
            }
        }
        return null;
    }
}
