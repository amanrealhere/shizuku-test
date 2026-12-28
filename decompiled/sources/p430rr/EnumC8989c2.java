package p430rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rr.c2 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8989c2 {
    private static final /* synthetic */ EnumC8989c2[] $VALUES;
    public static final EnumC8989c2 DISCONNECTED;
    public static final EnumC8989c2 IDLE;
    public static final EnumC8989c2 IDLE_AND_PING_SENT;
    public static final EnumC8989c2 PING_DELAYED;
    public static final EnumC8989c2 PING_SCHEDULED;
    public static final EnumC8989c2 PING_SENT;

    static {
        EnumC8989c2 enumC8989c2 = new EnumC8989c2("IDLE", 0);
        IDLE = enumC8989c2;
        EnumC8989c2 enumC8989c3 = new EnumC8989c2("PING_SCHEDULED", 1);
        PING_SCHEDULED = enumC8989c3;
        EnumC8989c2 enumC8989c4 = new EnumC8989c2("PING_DELAYED", 2);
        PING_DELAYED = enumC8989c4;
        EnumC8989c2 enumC8989c5 = new EnumC8989c2("PING_SENT", 3);
        PING_SENT = enumC8989c5;
        EnumC8989c2 enumC8989c6 = new EnumC8989c2("IDLE_AND_PING_SENT", 4);
        IDLE_AND_PING_SENT = enumC8989c6;
        EnumC8989c2 enumC8989c7 = new EnumC8989c2("DISCONNECTED", 5);
        DISCONNECTED = enumC8989c7;
        $VALUES = new EnumC8989c2[]{enumC8989c2, enumC8989c3, enumC8989c4, enumC8989c5, enumC8989c6, enumC8989c7};
    }

    public static EnumC8989c2 valueOf(String str) {
        return (EnumC8989c2) Enum.valueOf(EnumC8989c2.class, str);
    }

    public static EnumC8989c2[] values() {
        return (EnumC8989c2[]) $VALUES.clone();
    }
}
