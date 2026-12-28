package p474u9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: u9.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10121g {
    public static final EnumC10121g zza;
    public static final EnumC10121g zzb;
    public static final EnumC10121g zzc;
    private static final /* synthetic */ EnumC10121g[] zzd;

    static {
        EnumC10121g enumC10121g = new EnumC10121g("DEFAULT", 0);
        zza = enumC10121g;
        EnumC10121g enumC10121g2 = new EnumC10121g("SIGNED", 1);
        zzb = enumC10121g2;
        EnumC10121g enumC10121g3 = new EnumC10121g("FIXED", 2);
        zzc = enumC10121g3;
        zzd = new EnumC10121g[]{enumC10121g, enumC10121g2, enumC10121g3};
    }

    public static EnumC10121g[] values() {
        return (EnumC10121g[]) zzd.clone();
    }
}
