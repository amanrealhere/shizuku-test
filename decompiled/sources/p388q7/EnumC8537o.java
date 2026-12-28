package p388q7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q7.o */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8537o {
    private static final /* synthetic */ EnumC8537o[] $VALUES;
    public static final EnumC8537o BREAK;
    public static final EnumC8537o IEEE_754_DOUBLE_PRECISION_FLOAT;
    public static final EnumC8537o IEEE_754_HALF_PRECISION_FLOAT;
    public static final EnumC8537o IEEE_754_SINGLE_PRECISION_FLOAT;
    public static final EnumC8537o SIMPLE_VALUE;
    public static final EnumC8537o SIMPLE_VALUE_NEXT_BYTE;
    public static final EnumC8537o UNALLOCATED;

    static {
        EnumC8537o enumC8537o = new EnumC8537o("SIMPLE_VALUE", 0);
        SIMPLE_VALUE = enumC8537o;
        EnumC8537o enumC8537o2 = new EnumC8537o("SIMPLE_VALUE_NEXT_BYTE", 1);
        SIMPLE_VALUE_NEXT_BYTE = enumC8537o2;
        EnumC8537o enumC8537o3 = new EnumC8537o("IEEE_754_HALF_PRECISION_FLOAT", 2);
        IEEE_754_HALF_PRECISION_FLOAT = enumC8537o3;
        EnumC8537o enumC8537o4 = new EnumC8537o("IEEE_754_SINGLE_PRECISION_FLOAT", 3);
        IEEE_754_SINGLE_PRECISION_FLOAT = enumC8537o4;
        EnumC8537o enumC8537o5 = new EnumC8537o("IEEE_754_DOUBLE_PRECISION_FLOAT", 4);
        IEEE_754_DOUBLE_PRECISION_FLOAT = enumC8537o5;
        EnumC8537o enumC8537o6 = new EnumC8537o("UNALLOCATED", 5);
        UNALLOCATED = enumC8537o6;
        EnumC8537o enumC8537o7 = new EnumC8537o("BREAK", 6);
        BREAK = enumC8537o7;
        $VALUES = new EnumC8537o[]{enumC8537o, enumC8537o2, enumC8537o3, enumC8537o4, enumC8537o5, enumC8537o6, enumC8537o7};
    }

    public static EnumC8537o valueOf(String str) {
        return (EnumC8537o) Enum.valueOf(EnumC8537o.class, str);
    }

    public static EnumC8537o[] values() {
        return (EnumC8537o[]) $VALUES.clone();
    }
}
