package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0553o {
    private static final /* synthetic */ EnumC0553o[] $VALUES;
    public static final C0549m Companion;
    public static final EnumC0553o ON_ANY;
    public static final EnumC0553o ON_CREATE;
    public static final EnumC0553o ON_DESTROY;
    public static final EnumC0553o ON_PAUSE;
    public static final EnumC0553o ON_RESUME;
    public static final EnumC0553o ON_START;
    public static final EnumC0553o ON_STOP;

    static {
        EnumC0553o enumC0553o = new EnumC0553o("ON_CREATE", 0);
        ON_CREATE = enumC0553o;
        EnumC0553o enumC0553o2 = new EnumC0553o("ON_START", 1);
        ON_START = enumC0553o2;
        EnumC0553o enumC0553o3 = new EnumC0553o("ON_RESUME", 2);
        ON_RESUME = enumC0553o3;
        EnumC0553o enumC0553o4 = new EnumC0553o("ON_PAUSE", 3);
        ON_PAUSE = enumC0553o4;
        EnumC0553o enumC0553o5 = new EnumC0553o("ON_STOP", 4);
        ON_STOP = enumC0553o5;
        EnumC0553o enumC0553o6 = new EnumC0553o("ON_DESTROY", 5);
        ON_DESTROY = enumC0553o6;
        EnumC0553o enumC0553o7 = new EnumC0553o("ON_ANY", 6);
        ON_ANY = enumC0553o7;
        $VALUES = new EnumC0553o[]{enumC0553o, enumC0553o2, enumC0553o3, enumC0553o4, enumC0553o5, enumC0553o6, enumC0553o7};
        Companion = new C0549m();
    }

    public static EnumC0553o valueOf(String str) {
        return (EnumC0553o) Enum.valueOf(EnumC0553o.class, str);
    }

    public static EnumC0553o[] values() {
        return (EnumC0553o[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC0555p m1508a() {
        switch (AbstractC0551n.f2175a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0555p.CREATED;
            case 3:
            case 4:
                return EnumC0555p.STARTED;
            case 5:
                return EnumC0555p.RESUMED;
            case 6:
                return EnumC0555p.DESTROYED;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
