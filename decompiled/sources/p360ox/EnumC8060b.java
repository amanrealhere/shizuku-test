package p360ox;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ox.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8060b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC8060b[] $VALUES;
    public static final EnumC8060b FOR_INCORPORATION;
    public static final EnumC8060b FOR_SUBTYPING;
    public static final EnumC8060b FROM_EXPRESSION;

    static {
        EnumC8060b enumC8060b = new EnumC8060b("FOR_SUBTYPING", 0);
        FOR_SUBTYPING = enumC8060b;
        EnumC8060b enumC8060b2 = new EnumC8060b("FOR_INCORPORATION", 1);
        FOR_INCORPORATION = enumC8060b2;
        EnumC8060b enumC8060b3 = new EnumC8060b("FROM_EXPRESSION", 2);
        FROM_EXPRESSION = enumC8060b3;
        EnumC8060b[] enumC8060bArr = {enumC8060b, enumC8060b2, enumC8060b3};
        $VALUES = enumC8060bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC8060bArr);
    }

    public static EnumC8060b valueOf(String str) {
        return (EnumC8060b) Enum.valueOf(EnumC8060b.class, str);
    }

    public static EnumC8060b[] values() {
        return (EnumC8060b[]) $VALUES.clone();
    }
}
