package p040c0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c0.j */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1283j {
    private static final /* synthetic */ EnumC1283j[] $VALUES;
    public static final EnumC1283j BoundReached;
    public static final EnumC1283j Finished;

    static {
        EnumC1283j enumC1283j = new EnumC1283j("BoundReached", 0);
        BoundReached = enumC1283j;
        EnumC1283j enumC1283j2 = new EnumC1283j("Finished", 1);
        Finished = enumC1283j2;
        $VALUES = new EnumC1283j[]{enumC1283j, enumC1283j2};
    }

    public static EnumC1283j valueOf(String str) {
        return (EnumC1283j) Enum.valueOf(EnumC1283j.class, str);
    }

    public static EnumC1283j[] values() {
        return (EnumC1283j[]) $VALUES.clone();
    }
}
