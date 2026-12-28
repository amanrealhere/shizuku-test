package p606z6;

import java.util.concurrent.Executor;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.k */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13044k implements Executor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13044k[] $VALUES;
    public static final EnumC13044k INSTANCE;

    static {
        EnumC13044k enumC13044k = new EnumC13044k("INSTANCE", 0);
        INSTANCE = enumC13044k;
        EnumC13044k[] enumC13044kArr = {enumC13044k};
        $VALUES = enumC13044kArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13044kArr);
    }

    public static EnumC13044k valueOf(String str) {
        return (EnumC13044k) Enum.valueOf(EnumC13044k.class, str);
    }

    public static EnumC13044k[] values() {
        return (EnumC13044k[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        AbstractC6405j.m14278f(command, "command");
        command.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
