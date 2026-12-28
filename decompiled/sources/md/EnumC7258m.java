package md;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: md.m */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7258m implements Executor {
    public static final EnumC7258m zza;
    private static final /* synthetic */ EnumC7258m[] zzb;

    static {
        EnumC7258m enumC7258m = new EnumC7258m("INSTANCE", 0);
        zza = enumC7258m;
        zzb = new EnumC7258m[]{enumC7258m};
    }

    public static EnumC7258m[] values() {
        return (EnumC7258m[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C7252g.m15602a().f30715a.post(runnable);
    }
}
