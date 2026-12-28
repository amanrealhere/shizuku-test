package mv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7344a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7344a[] $VALUES;
    public static final EnumC7344a CALL_BY_NAME;
    public static final EnumC7344a POSITIONAL_CALL;

    static {
        EnumC7344a enumC7344a = new EnumC7344a("CALL_BY_NAME", 0);
        CALL_BY_NAME = enumC7344a;
        EnumC7344a enumC7344a2 = new EnumC7344a("POSITIONAL_CALL", 1);
        POSITIONAL_CALL = enumC7344a2;
        EnumC7344a[] enumC7344aArr = {enumC7344a, enumC7344a2};
        $VALUES = enumC7344aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7344aArr);
    }

    public static EnumC7344a valueOf(String str) {
        return (EnumC7344a) Enum.valueOf(EnumC7344a.class, str);
    }

    public static EnumC7344a[] values() {
        return (EnumC7344a[]) $VALUES.clone();
    }
}
