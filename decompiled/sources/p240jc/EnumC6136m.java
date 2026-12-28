package p240jc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jc.m */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6136m {
    private static final /* synthetic */ EnumC6136m[] $VALUES;
    public static final EnumC6136m END_CLOBBERED_BY_NEXT;
    public static final EnumC6136m END_CLOBBERED_BY_PREV;
    public static final EnumC6136m END_MOVED;
    public static final EnumC6136m END_REPLACED;
    public static final EnumC6136m END_SIMPLY;
    public static final EnumC6136m START;

    static {
        EnumC6136m enumC6136m = new EnumC6136m("START", 0);
        START = enumC6136m;
        EnumC6136m enumC6136m2 = new EnumC6136m("END_SIMPLY", 1);
        END_SIMPLY = enumC6136m2;
        EnumC6136m enumC6136m3 = new EnumC6136m("END_REPLACED", 2);
        END_REPLACED = enumC6136m3;
        EnumC6136m enumC6136m4 = new EnumC6136m("END_MOVED", 3);
        END_MOVED = enumC6136m4;
        EnumC6136m enumC6136m5 = new EnumC6136m("END_CLOBBERED_BY_PREV", 4);
        END_CLOBBERED_BY_PREV = enumC6136m5;
        EnumC6136m enumC6136m6 = new EnumC6136m("END_CLOBBERED_BY_NEXT", 5);
        END_CLOBBERED_BY_NEXT = enumC6136m6;
        $VALUES = new EnumC6136m[]{enumC6136m, enumC6136m2, enumC6136m3, enumC6136m4, enumC6136m5, enumC6136m6};
    }

    public static EnumC6136m valueOf(String str) {
        return (EnumC6136m) Enum.valueOf(EnumC6136m.class, str);
    }

    public static EnumC6136m[] values() {
        return (EnumC6136m[]) $VALUES.clone();
    }
}
