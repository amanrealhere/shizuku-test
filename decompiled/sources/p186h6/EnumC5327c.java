package p186h6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h6.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5327c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC5327c[] $VALUES;
    public static final EnumC5327c BEGIN_DEFERRED;
    public static final EnumC5327c BEGIN_EXCLUSIVE;
    public static final EnumC5327c BEGIN_IMMEDIATE;
    public static final EnumC5327c END;
    public static final EnumC5327c ROLLBACK;

    static {
        EnumC5327c enumC5327c = new EnumC5327c("END", 0);
        END = enumC5327c;
        EnumC5327c enumC5327c2 = new EnumC5327c("ROLLBACK", 1);
        ROLLBACK = enumC5327c2;
        EnumC5327c enumC5327c3 = new EnumC5327c("BEGIN_EXCLUSIVE", 2);
        BEGIN_EXCLUSIVE = enumC5327c3;
        EnumC5327c enumC5327c4 = new EnumC5327c("BEGIN_IMMEDIATE", 3);
        BEGIN_IMMEDIATE = enumC5327c4;
        EnumC5327c enumC5327c5 = new EnumC5327c("BEGIN_DEFERRED", 4);
        BEGIN_DEFERRED = enumC5327c5;
        EnumC5327c[] enumC5327cArr = {enumC5327c, enumC5327c2, enumC5327c3, enumC5327c4, enumC5327c5};
        $VALUES = enumC5327cArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC5327cArr);
    }

    public static EnumC5327c valueOf(String str) {
        return (EnumC5327c) Enum.valueOf(EnumC5327c.class, str);
    }

    public static EnumC5327c[] values() {
        return (EnumC5327c[]) $VALUES.clone();
    }
}
