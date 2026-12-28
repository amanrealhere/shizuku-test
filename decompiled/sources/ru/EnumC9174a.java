package ru;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ru.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9174a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9174a[] $VALUES;
    public static final EnumC9174a COROUTINE_SUSPENDED;
    public static final EnumC9174a RESUMED;
    public static final EnumC9174a UNDECIDED;

    static {
        EnumC9174a enumC9174a = new EnumC9174a("COROUTINE_SUSPENDED", 0);
        COROUTINE_SUSPENDED = enumC9174a;
        EnumC9174a enumC9174a2 = new EnumC9174a("UNDECIDED", 1);
        UNDECIDED = enumC9174a2;
        EnumC9174a enumC9174a3 = new EnumC9174a("RESUMED", 2);
        RESUMED = enumC9174a3;
        EnumC9174a[] enumC9174aArr = {enumC9174a, enumC9174a2, enumC9174a3};
        $VALUES = enumC9174aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC9174aArr);
    }

    public static EnumC9174a valueOf(String str) {
        return (EnumC9174a) Enum.valueOf(EnumC9174a.class, str);
    }

    public static EnumC9174a[] values() {
        return (EnumC9174a[]) $VALUES.clone();
    }
}
