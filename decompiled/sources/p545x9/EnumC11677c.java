package p545x9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x9.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11677c {
    public static final EnumC11677c zza;
    public static final EnumC11677c zzb;
    public static final EnumC11677c zzc;
    private static final /* synthetic */ EnumC11677c[] zzd;

    static {
        EnumC11677c enumC11677c = new EnumC11677c("DEFAULT", 0);
        zza = enumC11677c;
        EnumC11677c enumC11677c2 = new EnumC11677c("SIGNED", 1);
        zzb = enumC11677c2;
        EnumC11677c enumC11677c3 = new EnumC11677c("FIXED", 2);
        zzc = enumC11677c3;
        zzd = new EnumC11677c[]{enumC11677c, enumC11677c2, enumC11677c3};
    }

    public static EnumC11677c[] values() {
        return (EnumC11677c[]) zzd.clone();
    }
}
