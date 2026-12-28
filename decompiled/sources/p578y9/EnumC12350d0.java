package p578y9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y9.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12350d0 {
    public static final EnumC12350d0 zza;
    public static final EnumC12350d0 zzb;
    public static final EnumC12350d0 zzc;
    private static final /* synthetic */ EnumC12350d0[] zzd;

    static {
        EnumC12350d0 enumC12350d0 = new EnumC12350d0("DEFAULT", 0);
        zza = enumC12350d0;
        EnumC12350d0 enumC12350d1 = new EnumC12350d0("SIGNED", 1);
        zzb = enumC12350d1;
        EnumC12350d0 enumC12350d2 = new EnumC12350d0("FIXED", 2);
        zzc = enumC12350d2;
        zzd = new EnumC12350d0[]{enumC12350d0, enumC12350d1, enumC12350d2};
    }

    public static EnumC12350d0[] values() {
        return (EnumC12350d0[]) zzd.clone();
    }
}
