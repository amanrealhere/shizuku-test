package p546xa;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xa.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11979h0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11979h0[] $VALUES;
    public static final EnumC11979h0 STATE_ANIMATING_TO_HIDE;
    public static final EnumC11979h0 STATE_ANIMATING_TO_SHOW;
    public static final EnumC11979h0 STATE_HIDE;
    public static final EnumC11979h0 STATE_NONE;
    public static final EnumC11979h0 STATE_SHOW;

    static {
        EnumC11979h0 enumC11979h0 = new EnumC11979h0("STATE_SHOW", 0);
        STATE_SHOW = enumC11979h0;
        EnumC11979h0 enumC11979h1 = new EnumC11979h0("STATE_HIDE", 1);
        STATE_HIDE = enumC11979h1;
        EnumC11979h0 enumC11979h2 = new EnumC11979h0("STATE_ANIMATING_TO_SHOW", 2);
        STATE_ANIMATING_TO_SHOW = enumC11979h2;
        EnumC11979h0 enumC11979h3 = new EnumC11979h0("STATE_ANIMATING_TO_HIDE", 3);
        STATE_ANIMATING_TO_HIDE = enumC11979h3;
        EnumC11979h0 enumC11979h4 = new EnumC11979h0("STATE_NONE", 4);
        STATE_NONE = enumC11979h4;
        EnumC11979h0[] enumC11979h0Arr = {enumC11979h0, enumC11979h1, enumC11979h2, enumC11979h3, enumC11979h4};
        $VALUES = enumC11979h0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11979h0Arr);
    }

    public static EnumC11979h0 valueOf(String str) {
        return (EnumC11979h0) Enum.valueOf(EnumC11979h0.class, str);
    }

    public static EnumC11979h0[] values() {
        return (EnumC11979h0[]) $VALUES.clone();
    }
}
