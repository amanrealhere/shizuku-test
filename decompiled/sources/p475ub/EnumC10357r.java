package p475ub;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ub.r */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10357r {
    private static final /* synthetic */ EnumC10357r[] $VALUES;
    public static final EnumC10357r IGNORE_CASE;

    static {
        EnumC10357r enumC10357r = new EnumC10357r("IGNORE_CASE", 0);
        IGNORE_CASE = enumC10357r;
        $VALUES = new EnumC10357r[]{enumC10357r};
    }

    public static EnumC10357r valueOf(String str) {
        return (EnumC10357r) Enum.valueOf(EnumC10357r.class, str);
    }

    public static EnumC10357r[] values() {
        return (EnumC10357r[]) $VALUES.clone();
    }
}
