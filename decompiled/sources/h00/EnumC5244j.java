package h00;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h00.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5244j {
    private static final /* synthetic */ EnumC5244j[] $VALUES;
    public static final EnumC5244j AGREEMENT;
    public static final EnumC5244j ANY;
    public static final EnumC5244j AUTHENTICATION;
    public static final EnumC5244j DECRYPTION;
    public static final EnumC5244j ENCRYPTION;
    public static final EnumC5244j KEYGEN;
    public static final EnumC5244j PRF;
    public static final EnumC5244j SIGNING;
    public static final EnumC5244j VERIFICATION;
    public static final EnumC5244j VERIFYING;

    static {
        EnumC5244j enumC5244j = new EnumC5244j("AGREEMENT", 0);
        AGREEMENT = enumC5244j;
        EnumC5244j enumC5244j2 = new EnumC5244j("ENCRYPTION", 1);
        ENCRYPTION = enumC5244j2;
        EnumC5244j enumC5244j3 = new EnumC5244j("DECRYPTION", 2);
        DECRYPTION = enumC5244j3;
        EnumC5244j enumC5244j4 = new EnumC5244j("KEYGEN", 3);
        KEYGEN = enumC5244j4;
        EnumC5244j enumC5244j5 = new EnumC5244j("SIGNING", 4);
        SIGNING = enumC5244j5;
        EnumC5244j enumC5244j6 = new EnumC5244j("VERIFYING", 5);
        VERIFYING = enumC5244j6;
        EnumC5244j enumC5244j7 = new EnumC5244j("AUTHENTICATION", 6);
        AUTHENTICATION = enumC5244j7;
        EnumC5244j enumC5244j8 = new EnumC5244j("VERIFICATION", 7);
        VERIFICATION = enumC5244j8;
        EnumC5244j enumC5244j9 = new EnumC5244j("PRF", 8);
        PRF = enumC5244j9;
        EnumC5244j enumC5244j10 = new EnumC5244j(ParameterTypeConst.TYPE_ANY, 9);
        ANY = enumC5244j10;
        $VALUES = new EnumC5244j[]{enumC5244j, enumC5244j2, enumC5244j3, enumC5244j4, enumC5244j5, enumC5244j6, enumC5244j7, enumC5244j8, enumC5244j9, enumC5244j10};
    }

    public static EnumC5244j valueOf(String str) {
        return (EnumC5244j) Enum.valueOf(EnumC5244j.class, str);
    }

    public static EnumC5244j[] values() {
        return (EnumC5244j[]) $VALUES.clone();
    }
}
