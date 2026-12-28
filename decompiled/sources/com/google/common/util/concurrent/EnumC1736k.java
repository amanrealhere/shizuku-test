package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.common.util.concurrent.k */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1736k implements Executor {
    private static final /* synthetic */ EnumC1736k[] $VALUES;
    public static final EnumC1736k INSTANCE;

    static {
        EnumC1736k enumC1736k = new EnumC1736k("INSTANCE", 0);
        INSTANCE = enumC1736k;
        $VALUES = new EnumC1736k[]{enumC1736k};
    }

    public static EnumC1736k valueOf(String name) {
        return (EnumC1736k) Enum.valueOf(EnumC1736k.class, name);
    }

    public static EnumC1736k[] values() {
        return (EnumC1736k[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
