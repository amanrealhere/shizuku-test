package p606z6;

import kotlin.enums.EnumEntries;
import lu.InterfaceC6854c;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.l */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13046l {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13046l[] $VALUES;
    public static final EnumC13046l CANCEL_AND_REENQUEUE;
    public static final EnumC13046l KEEP;

    @InterfaceC6854c
    public static final EnumC13046l REPLACE;
    public static final EnumC13046l UPDATE;

    static {
        EnumC13046l enumC13046l = new EnumC13046l("REPLACE", 0);
        REPLACE = enumC13046l;
        EnumC13046l enumC13046l2 = new EnumC13046l("KEEP", 1);
        KEEP = enumC13046l2;
        EnumC13046l enumC13046l3 = new EnumC13046l("UPDATE", 2);
        UPDATE = enumC13046l3;
        EnumC13046l enumC13046l4 = new EnumC13046l("CANCEL_AND_REENQUEUE", 3);
        CANCEL_AND_REENQUEUE = enumC13046l4;
        EnumC13046l[] enumC13046lArr = {enumC13046l, enumC13046l2, enumC13046l3, enumC13046l4};
        $VALUES = enumC13046lArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13046lArr);
    }

    public static EnumC13046l valueOf(String str) {
        return (EnumC13046l) Enum.valueOf(EnumC13046l.class, str);
    }

    public static EnumC13046l[] values() {
        return (EnumC13046l[]) $VALUES.clone();
    }
}
