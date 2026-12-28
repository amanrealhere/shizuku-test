package p432rv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9187c {
    private static final /* synthetic */ EnumC9187c[] $VALUES;
    public static final EnumC9187c DECLARATION;
    public static final EnumC9187c DELEGATION;
    public static final EnumC9187c FAKE_OVERRIDE;
    public static final EnumC9187c SYNTHESIZED;

    static {
        EnumC9187c enumC9187c = new EnumC9187c("DECLARATION", 0);
        DECLARATION = enumC9187c;
        EnumC9187c enumC9187c2 = new EnumC9187c("FAKE_OVERRIDE", 1);
        FAKE_OVERRIDE = enumC9187c2;
        EnumC9187c enumC9187c3 = new EnumC9187c("DELEGATION", 2);
        DELEGATION = enumC9187c3;
        EnumC9187c enumC9187c4 = new EnumC9187c("SYNTHESIZED", 3);
        SYNTHESIZED = enumC9187c4;
        $VALUES = new EnumC9187c[]{enumC9187c, enumC9187c2, enumC9187c3, enumC9187c4};
    }

    public static EnumC9187c valueOf(String str) {
        return (EnumC9187c) Enum.valueOf(EnumC9187c.class, str);
    }

    public static EnumC9187c[] values() {
        return (EnumC9187c[]) $VALUES.clone();
    }
}
