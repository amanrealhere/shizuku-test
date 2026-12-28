package p431rt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rt.e */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9161e {
    private static final /* synthetic */ EnumC9161e[] $VALUES;
    public static final EnumC9161e RECEIVED;
    public static final EnumC9161e SENT;

    static {
        EnumC9161e enumC9161e = new EnumC9161e("SENT", 0);
        SENT = enumC9161e;
        EnumC9161e enumC9161e2 = new EnumC9161e("RECEIVED", 1);
        RECEIVED = enumC9161e2;
        $VALUES = new EnumC9161e[]{enumC9161e, enumC9161e2};
    }

    public static EnumC9161e valueOf(String str) {
        return (EnumC9161e) Enum.valueOf(EnumC9161e.class, str);
    }

    public static EnumC9161e[] values() {
        return (EnumC9161e[]) $VALUES.clone();
    }
}
