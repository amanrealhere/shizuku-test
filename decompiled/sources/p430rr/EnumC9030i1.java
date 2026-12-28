package p430rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rr.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9030i1 {
    private static final /* synthetic */ EnumC9030i1[] $VALUES;
    public static final EnumC9030i1 HEADER;
    public static final EnumC9030i1 HEADER_COMMENT;
    public static final EnumC9030i1 HEADER_CRC;
    public static final EnumC9030i1 HEADER_EXTRA;
    public static final EnumC9030i1 HEADER_EXTRA_LEN;
    public static final EnumC9030i1 HEADER_NAME;
    public static final EnumC9030i1 INFLATER_NEEDS_INPUT;
    public static final EnumC9030i1 INFLATING;
    public static final EnumC9030i1 INITIALIZE_INFLATER;
    public static final EnumC9030i1 TRAILER;

    static {
        EnumC9030i1 enumC9030i1 = new EnumC9030i1("HEADER", 0);
        HEADER = enumC9030i1;
        EnumC9030i1 enumC9030i2 = new EnumC9030i1("HEADER_EXTRA_LEN", 1);
        HEADER_EXTRA_LEN = enumC9030i2;
        EnumC9030i1 enumC9030i3 = new EnumC9030i1("HEADER_EXTRA", 2);
        HEADER_EXTRA = enumC9030i3;
        EnumC9030i1 enumC9030i4 = new EnumC9030i1("HEADER_NAME", 3);
        HEADER_NAME = enumC9030i4;
        EnumC9030i1 enumC9030i5 = new EnumC9030i1("HEADER_COMMENT", 4);
        HEADER_COMMENT = enumC9030i5;
        EnumC9030i1 enumC9030i6 = new EnumC9030i1("HEADER_CRC", 5);
        HEADER_CRC = enumC9030i6;
        EnumC9030i1 enumC9030i7 = new EnumC9030i1("INITIALIZE_INFLATER", 6);
        INITIALIZE_INFLATER = enumC9030i7;
        EnumC9030i1 enumC9030i8 = new EnumC9030i1("INFLATING", 7);
        INFLATING = enumC9030i8;
        EnumC9030i1 enumC9030i9 = new EnumC9030i1("INFLATER_NEEDS_INPUT", 8);
        INFLATER_NEEDS_INPUT = enumC9030i9;
        EnumC9030i1 enumC9030i10 = new EnumC9030i1("TRAILER", 9);
        TRAILER = enumC9030i10;
        $VALUES = new EnumC9030i1[]{enumC9030i1, enumC9030i2, enumC9030i3, enumC9030i4, enumC9030i5, enumC9030i6, enumC9030i7, enumC9030i8, enumC9030i9, enumC9030i10};
    }

    public static EnumC9030i1 valueOf(String str) {
        return (EnumC9030i1) Enum.valueOf(EnumC9030i1.class, str);
    }

    public static EnumC9030i1[] values() {
        return (EnumC9030i1[]) $VALUES.clone();
    }
}
