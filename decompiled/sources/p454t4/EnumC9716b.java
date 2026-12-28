package p454t4;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t4.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9716b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9716b[] $VALUES;
    public static final EnumC9716b DETECT_FRAGMENT_REUSE;
    public static final EnumC9716b DETECT_FRAGMENT_TAG_USAGE;
    public static final EnumC9716b DETECT_RETAIN_INSTANCE_USAGE;
    public static final EnumC9716b DETECT_SET_USER_VISIBLE_HINT;
    public static final EnumC9716b DETECT_TARGET_FRAGMENT_USAGE;
    public static final EnumC9716b DETECT_WRONG_FRAGMENT_CONTAINER;
    public static final EnumC9716b DETECT_WRONG_NESTED_HIERARCHY;
    public static final EnumC9716b PENALTY_DEATH;
    public static final EnumC9716b PENALTY_LOG;

    static {
        EnumC9716b enumC9716b = new EnumC9716b("PENALTY_LOG", 0);
        PENALTY_LOG = enumC9716b;
        EnumC9716b enumC9716b2 = new EnumC9716b("PENALTY_DEATH", 1);
        PENALTY_DEATH = enumC9716b2;
        EnumC9716b enumC9716b3 = new EnumC9716b("DETECT_FRAGMENT_REUSE", 2);
        DETECT_FRAGMENT_REUSE = enumC9716b3;
        EnumC9716b enumC9716b4 = new EnumC9716b("DETECT_FRAGMENT_TAG_USAGE", 3);
        DETECT_FRAGMENT_TAG_USAGE = enumC9716b4;
        EnumC9716b enumC9716b5 = new EnumC9716b("DETECT_WRONG_NESTED_HIERARCHY", 4);
        DETECT_WRONG_NESTED_HIERARCHY = enumC9716b5;
        EnumC9716b enumC9716b6 = new EnumC9716b("DETECT_RETAIN_INSTANCE_USAGE", 5);
        DETECT_RETAIN_INSTANCE_USAGE = enumC9716b6;
        EnumC9716b enumC9716b7 = new EnumC9716b("DETECT_SET_USER_VISIBLE_HINT", 6);
        DETECT_SET_USER_VISIBLE_HINT = enumC9716b7;
        EnumC9716b enumC9716b8 = new EnumC9716b("DETECT_TARGET_FRAGMENT_USAGE", 7);
        DETECT_TARGET_FRAGMENT_USAGE = enumC9716b8;
        EnumC9716b enumC9716b9 = new EnumC9716b("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        DETECT_WRONG_FRAGMENT_CONTAINER = enumC9716b9;
        EnumC9716b[] enumC9716bArr = {enumC9716b, enumC9716b2, enumC9716b3, enumC9716b4, enumC9716b5, enumC9716b6, enumC9716b7, enumC9716b8, enumC9716b9};
        $VALUES = enumC9716bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC9716bArr);
    }

    public static EnumC9716b valueOf(String str) {
        return (EnumC9716b) Enum.valueOf(EnumC9716b.class, str);
    }

    public static EnumC9716b[] values() {
        return (EnumC9716b[]) $VALUES.clone();
    }
}
