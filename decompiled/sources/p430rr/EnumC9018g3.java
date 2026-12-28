package p430rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rr.g3 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9018g3 {
    private static final /* synthetic */ EnumC9018g3[] $VALUES;
    public static final EnumC9018g3 BODY;
    public static final EnumC9018g3 HEADER;

    static {
        EnumC9018g3 enumC9018g3 = new EnumC9018g3("HEADER", 0);
        HEADER = enumC9018g3;
        EnumC9018g3 enumC9018g4 = new EnumC9018g3("BODY", 1);
        BODY = enumC9018g4;
        $VALUES = new EnumC9018g3[]{enumC9018g3, enumC9018g4};
    }

    public static EnumC9018g3 valueOf(String str) {
        return (EnumC9018g3) Enum.valueOf(EnumC9018g3.class, str);
    }

    public static EnumC9018g3[] values() {
        return (EnumC9018g3[]) $VALUES.clone();
    }
}
