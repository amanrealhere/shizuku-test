package mv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mv.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7346b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7346b[] $VALUES;
    public static final EnumC7346b JAVA;
    public static final EnumC7346b KOTLIN;

    static {
        EnumC7346b enumC7346b = new EnumC7346b("JAVA", 0);
        JAVA = enumC7346b;
        EnumC7346b enumC7346b2 = new EnumC7346b("KOTLIN", 1);
        KOTLIN = enumC7346b2;
        EnumC7346b[] enumC7346bArr = {enumC7346b, enumC7346b2};
        $VALUES = enumC7346bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7346bArr);
    }

    public static EnumC7346b valueOf(String str) {
        return (EnumC7346b) Enum.valueOf(EnumC7346b.class, str);
    }

    public static EnumC7346b[] values() {
        return (EnumC7346b[]) $VALUES.clone();
    }
}
