package p560xr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xr.e */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12082e {
    private static final /* synthetic */ EnumC12082e[] $VALUES;
    public static final EnumC12082e ASYNC;
    public static final EnumC12082e BLOCKING;
    public static final EnumC12082e FUTURE;

    static {
        EnumC12082e enumC12082e = new EnumC12082e("BLOCKING", 0);
        BLOCKING = enumC12082e;
        EnumC12082e enumC12082e2 = new EnumC12082e("FUTURE", 1);
        FUTURE = enumC12082e2;
        EnumC12082e enumC12082e3 = new EnumC12082e("ASYNC", 2);
        ASYNC = enumC12082e3;
        $VALUES = new EnumC12082e[]{enumC12082e, enumC12082e2, enumC12082e3};
    }

    public static EnumC12082e valueOf(String str) {
        return (EnumC12082e) Enum.valueOf(EnumC12082e.class, str);
    }

    public static EnumC12082e[] values() {
        return (EnumC12082e[]) $VALUES.clone();
    }
}
