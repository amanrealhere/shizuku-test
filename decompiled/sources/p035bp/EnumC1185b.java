package p035bp;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1185b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1185b[] $VALUES;
    public static final EnumC1185b DEBUG;
    public static final EnumC1185b ERROR;
    public static final EnumC1185b INFO;
    public static final EnumC1185b NONE;
    public static final EnumC1185b WARN;

    static {
        EnumC1185b enumC1185b = new EnumC1185b("DEBUG", 0);
        DEBUG = enumC1185b;
        EnumC1185b enumC1185b2 = new EnumC1185b("INFO", 1);
        INFO = enumC1185b2;
        EnumC1185b enumC1185b3 = new EnumC1185b("WARN", 2);
        WARN = enumC1185b3;
        EnumC1185b enumC1185b4 = new EnumC1185b("ERROR", 3);
        ERROR = enumC1185b4;
        EnumC1185b enumC1185b5 = new EnumC1185b("NONE", 4);
        NONE = enumC1185b5;
        EnumC1185b[] enumC1185bArr = {enumC1185b, enumC1185b2, enumC1185b3, enumC1185b4, enumC1185b5};
        $VALUES = enumC1185bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC1185bArr);
    }

    public static EnumC1185b valueOf(String str) {
        return (EnumC1185b) Enum.valueOf(EnumC1185b.class, str);
    }

    public static EnumC1185b[] values() {
        return (EnumC1185b[]) $VALUES.clone();
    }
}
