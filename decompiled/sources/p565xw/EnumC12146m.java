package p565xw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xw.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12146m {
    private static final /* synthetic */ EnumC12146m[] $VALUES;
    public static final EnumC12146m CONFLICT;
    public static final EnumC12146m INCOMPATIBLE;
    public static final EnumC12146m OVERRIDABLE;

    static {
        EnumC12146m enumC12146m = new EnumC12146m("OVERRIDABLE", 0);
        OVERRIDABLE = enumC12146m;
        EnumC12146m enumC12146m2 = new EnumC12146m("INCOMPATIBLE", 1);
        INCOMPATIBLE = enumC12146m2;
        EnumC12146m enumC12146m3 = new EnumC12146m("CONFLICT", 2);
        CONFLICT = enumC12146m3;
        $VALUES = new EnumC12146m[]{enumC12146m, enumC12146m2, enumC12146m3};
    }

    public static EnumC12146m valueOf(String str) {
        return (EnumC12146m) Enum.valueOf(EnumC12146m.class, str);
    }

    public static EnumC12146m[] values() {
        return (EnumC12146m[]) $VALUES.clone();
    }
}
