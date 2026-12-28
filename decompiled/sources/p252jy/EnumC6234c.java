package p252jy;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6234c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6234c[] $VALUES;
    public static final EnumC6234c BLOCKING;
    public static final EnumC6234c CPU_ACQUIRED;
    public static final EnumC6234c DORMANT;
    public static final EnumC6234c PARKING;
    public static final EnumC6234c TERMINATED;

    static {
        EnumC6234c enumC6234c = new EnumC6234c("CPU_ACQUIRED", 0);
        CPU_ACQUIRED = enumC6234c;
        EnumC6234c enumC6234c2 = new EnumC6234c("BLOCKING", 1);
        BLOCKING = enumC6234c2;
        EnumC6234c enumC6234c3 = new EnumC6234c("PARKING", 2);
        PARKING = enumC6234c3;
        EnumC6234c enumC6234c4 = new EnumC6234c("DORMANT", 3);
        DORMANT = enumC6234c4;
        EnumC6234c enumC6234c5 = new EnumC6234c("TERMINATED", 4);
        TERMINATED = enumC6234c5;
        EnumC6234c[] enumC6234cArr = {enumC6234c, enumC6234c2, enumC6234c3, enumC6234c4, enumC6234c5};
        $VALUES = enumC6234cArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6234cArr);
    }

    public static EnumC6234c valueOf(String str) {
        return (EnumC6234c) Enum.valueOf(EnumC6234c.class, str);
    }

    public static EnumC6234c[] values() {
        return (EnumC6234c[]) $VALUES.clone();
    }
}
