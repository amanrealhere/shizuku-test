package p328nw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7663b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7663b[] $VALUES;
    public static final EnumC7663b BACKING_FIELD;
    public static final EnumC7663b DELEGATE_FIELD;
    public static final EnumC7663b PROPERTY;

    static {
        EnumC7663b enumC7663b = new EnumC7663b("PROPERTY", 0);
        PROPERTY = enumC7663b;
        EnumC7663b enumC7663b2 = new EnumC7663b("BACKING_FIELD", 1);
        BACKING_FIELD = enumC7663b2;
        EnumC7663b enumC7663b3 = new EnumC7663b("DELEGATE_FIELD", 2);
        DELEGATE_FIELD = enumC7663b3;
        EnumC7663b[] enumC7663bArr = {enumC7663b, enumC7663b2, enumC7663b3};
        $VALUES = enumC7663bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7663bArr);
    }

    public static EnumC7663b valueOf(String str) {
        return (EnumC7663b) Enum.valueOf(EnumC7663b.class, str);
    }

    public static EnumC7663b[] values() {
        return (EnumC7663b[]) $VALUES.clone();
    }
}
