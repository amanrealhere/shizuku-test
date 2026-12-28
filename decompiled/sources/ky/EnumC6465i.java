package ky;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ky.i */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6465i {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6465i[] $VALUES;
    public static final EnumC6465i ALREADY_SELECTED;
    public static final EnumC6465i CANCELLED;
    public static final EnumC6465i REREGISTER;
    public static final EnumC6465i SUCCESSFUL;

    static {
        EnumC6465i enumC6465i = new EnumC6465i("SUCCESSFUL", 0);
        SUCCESSFUL = enumC6465i;
        EnumC6465i enumC6465i2 = new EnumC6465i("REREGISTER", 1);
        REREGISTER = enumC6465i2;
        EnumC6465i enumC6465i3 = new EnumC6465i("CANCELLED", 2);
        CANCELLED = enumC6465i3;
        EnumC6465i enumC6465i4 = new EnumC6465i("ALREADY_SELECTED", 3);
        ALREADY_SELECTED = enumC6465i4;
        EnumC6465i[] enumC6465iArr = {enumC6465i, enumC6465i2, enumC6465i3, enumC6465i4};
        $VALUES = enumC6465iArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6465iArr);
    }

    public static EnumC6465i valueOf(String str) {
        return (EnumC6465i) Enum.valueOf(EnumC6465i.class, str);
    }

    public static EnumC6465i[] values() {
        return (EnumC6465i[]) $VALUES.clone();
    }
}
