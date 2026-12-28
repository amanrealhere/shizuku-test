package sr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sr.q */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9499q {
    private static final /* synthetic */ EnumC9499q[] $VALUES;
    public static final EnumC9499q INBOUND;
    public static final EnumC9499q OUTBOUND;

    static {
        EnumC9499q enumC9499q = new EnumC9499q("INBOUND", 0);
        INBOUND = enumC9499q;
        EnumC9499q enumC9499q2 = new EnumC9499q("OUTBOUND", 1);
        OUTBOUND = enumC9499q2;
        $VALUES = new EnumC9499q[]{enumC9499q, enumC9499q2};
    }

    public static EnumC9499q valueOf(String str) {
        return (EnumC9499q) Enum.valueOf(EnumC9499q.class, str);
    }

    public static EnumC9499q[] values() {
        return (EnumC9499q[]) $VALUES.clone();
    }
}
