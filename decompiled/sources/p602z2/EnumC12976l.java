package p602z2;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z2.l */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12976l implements Executor {
    private static final /* synthetic */ EnumC12976l[] $VALUES;
    public static final EnumC12976l INSTANCE;

    static {
        EnumC12976l enumC12976l = new EnumC12976l("INSTANCE", 0);
        INSTANCE = enumC12976l;
        $VALUES = new EnumC12976l[]{enumC12976l};
    }

    public static EnumC12976l valueOf(String str) {
        return (EnumC12976l) Enum.valueOf(EnumC12976l.class, str);
    }

    public static EnumC12976l[] values() {
        return (EnumC12976l[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
