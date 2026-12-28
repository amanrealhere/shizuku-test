package p126ep;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ep.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4287b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4287b[] $VALUES;
    public static final EnumC4287b DEGRADED;
    public static final EnumC4287b ENFORCEMENT;
    public static final EnumC4287b HEALTHY;

    static {
        EnumC4287b enumC4287b = new EnumC4287b("HEALTHY", 0);
        HEALTHY = enumC4287b;
        EnumC4287b enumC4287b2 = new EnumC4287b("DEGRADED", 1);
        DEGRADED = enumC4287b2;
        EnumC4287b enumC4287b3 = new EnumC4287b("ENFORCEMENT", 2);
        ENFORCEMENT = enumC4287b3;
        EnumC4287b[] enumC4287bArr = {enumC4287b, enumC4287b2, enumC4287b3};
        $VALUES = enumC4287bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4287bArr);
    }

    public static EnumC4287b valueOf(String str) {
        return (EnumC4287b) Enum.valueOf(EnumC4287b.class, str);
    }

    public static EnumC4287b[] values() {
        return (EnumC4287b[]) $VALUES.clone();
    }
}
