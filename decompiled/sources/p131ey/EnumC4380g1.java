package p131ey;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ey.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4380g1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4380g1[] $VALUES;
    public static final EnumC4380g1 START;
    public static final EnumC4380g1 STOP;
    public static final EnumC4380g1 STOP_AND_RESET_REPLAY_CACHE;

    static {
        EnumC4380g1 enumC4380g1 = new EnumC4380g1("START", 0);
        START = enumC4380g1;
        EnumC4380g1 enumC4380g2 = new EnumC4380g1("STOP", 1);
        STOP = enumC4380g2;
        EnumC4380g1 enumC4380g3 = new EnumC4380g1("STOP_AND_RESET_REPLAY_CACHE", 2);
        STOP_AND_RESET_REPLAY_CACHE = enumC4380g3;
        EnumC4380g1[] enumC4380g1Arr = {enumC4380g1, enumC4380g2, enumC4380g3};
        $VALUES = enumC4380g1Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4380g1Arr);
    }

    public static EnumC4380g1 valueOf(String str) {
        return (EnumC4380g1) Enum.valueOf(EnumC4380g1.class, str);
    }

    public static EnumC4380g1[] values() {
        return (EnumC4380g1[]) $VALUES.clone();
    }
}
