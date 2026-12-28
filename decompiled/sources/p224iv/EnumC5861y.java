package p224iv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iv.y */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5861y {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC5861y[] $VALUES;

    /* JADX INFO: renamed from: IN */
    public static final EnumC5861y f26365IN;
    public static final EnumC5861y INVARIANT;
    public static final EnumC5861y OUT;

    static {
        EnumC5861y enumC5861y = new EnumC5861y("INVARIANT", 0);
        INVARIANT = enumC5861y;
        EnumC5861y enumC5861y2 = new EnumC5861y("IN", 1);
        f26365IN = enumC5861y2;
        EnumC5861y enumC5861y3 = new EnumC5861y("OUT", 2);
        OUT = enumC5861y3;
        EnumC5861y[] enumC5861yArr = {enumC5861y, enumC5861y2, enumC5861y3};
        $VALUES = enumC5861yArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC5861yArr);
    }

    public static EnumC5861y valueOf(String str) {
        return (EnumC5861y) Enum.valueOf(EnumC5861y.class, str);
    }

    public static EnumC5861y[] values() {
        return (EnumC5861y[]) $VALUES.clone();
    }
}
