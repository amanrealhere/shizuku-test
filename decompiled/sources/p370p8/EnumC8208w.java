package p370p8;

import android.util.SparseArray;

/* JADX INFO: renamed from: p8.w */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8208w {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray<EnumC8208w> valueMap;
    private final int value;

    static {
        EnumC8208w enumC8208w = DEFAULT;
        EnumC8208w enumC8208w2 = UNMETERED_ONLY;
        EnumC8208w enumC8208w3 = UNMETERED_OR_DAILY;
        EnumC8208w enumC8208w4 = FAST_IF_RADIO_AWAKE;
        EnumC8208w enumC8208w5 = NEVER;
        EnumC8208w enumC8208w6 = UNRECOGNIZED;
        SparseArray<EnumC8208w> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, enumC8208w);
        sparseArray.put(1, enumC8208w2);
        sparseArray.put(2, enumC8208w3);
        sparseArray.put(3, enumC8208w4);
        sparseArray.put(4, enumC8208w5);
        sparseArray.put(-1, enumC8208w6);
    }

    EnumC8208w(int i11) {
        this.value = i11;
    }
}
