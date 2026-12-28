package p126ep;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ep.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4286a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4286a[] $VALUES;
    public static final EnumC4286a BINDING_DISPROVED;
    public static final EnumC4286a CONSISTENCY_PROOF_DISPROVED;
    public static final EnumC4286a NONE;
    public static final EnumC4286a NO_RECENT_VERIFICATION;
    public static final EnumC4286a PENDING_BINDING_EXPIRED;
    public static final EnumC4286a STORE_INTEGRITY_LOST;
    public static final EnumC4286a VERIFICATION_FAILURE;

    static {
        EnumC4286a enumC4286a = new EnumC4286a("NONE", 0);
        NONE = enumC4286a;
        EnumC4286a enumC4286a2 = new EnumC4286a("VERIFICATION_FAILURE", 1);
        VERIFICATION_FAILURE = enumC4286a2;
        EnumC4286a enumC4286a3 = new EnumC4286a("NO_RECENT_VERIFICATION", 2);
        NO_RECENT_VERIFICATION = enumC4286a3;
        EnumC4286a enumC4286a4 = new EnumC4286a("CONSISTENCY_PROOF_DISPROVED", 3);
        CONSISTENCY_PROOF_DISPROVED = enumC4286a4;
        EnumC4286a enumC4286a5 = new EnumC4286a("BINDING_DISPROVED", 4);
        BINDING_DISPROVED = enumC4286a5;
        EnumC4286a enumC4286a6 = new EnumC4286a("PENDING_BINDING_EXPIRED", 5);
        PENDING_BINDING_EXPIRED = enumC4286a6;
        EnumC4286a enumC4286a7 = new EnumC4286a("STORE_INTEGRITY_LOST", 6);
        STORE_INTEGRITY_LOST = enumC4286a7;
        EnumC4286a[] enumC4286aArr = {enumC4286a, enumC4286a2, enumC4286a3, enumC4286a4, enumC4286a5, enumC4286a6, enumC4286a7};
        $VALUES = enumC4286aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4286aArr);
    }

    public static EnumC4286a valueOf(String str) {
        return (EnumC4286a) Enum.valueOf(EnumC4286a.class, str);
    }

    public static EnumC4286a[] values() {
        return (EnumC4286a[]) $VALUES.clone();
    }
}
