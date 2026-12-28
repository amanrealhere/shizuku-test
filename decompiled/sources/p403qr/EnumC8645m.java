package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8645m {
    private static final /* synthetic */ EnumC8645m[] $VALUES;
    public static final EnumC8645m CONNECTING;
    public static final EnumC8645m IDLE;
    public static final EnumC8645m READY;
    public static final EnumC8645m SHUTDOWN;
    public static final EnumC8645m TRANSIENT_FAILURE;

    static {
        EnumC8645m enumC8645m = new EnumC8645m("CONNECTING", 0);
        CONNECTING = enumC8645m;
        EnumC8645m enumC8645m2 = new EnumC8645m("READY", 1);
        READY = enumC8645m2;
        EnumC8645m enumC8645m3 = new EnumC8645m("TRANSIENT_FAILURE", 2);
        TRANSIENT_FAILURE = enumC8645m3;
        EnumC8645m enumC8645m4 = new EnumC8645m("IDLE", 3);
        IDLE = enumC8645m4;
        EnumC8645m enumC8645m5 = new EnumC8645m("SHUTDOWN", 4);
        SHUTDOWN = enumC8645m5;
        $VALUES = new EnumC8645m[]{enumC8645m, enumC8645m2, enumC8645m3, enumC8645m4, enumC8645m5};
    }

    public static EnumC8645m valueOf(String str) {
        return (EnumC8645m) Enum.valueOf(EnumC8645m.class, str);
    }

    public static EnumC8645m[] values() {
        return (EnumC8645m[]) $VALUES.clone();
    }
}
