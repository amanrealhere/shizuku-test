package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13047l0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13047l0[] $VALUES;
    public static final EnumC13047l0 BLOCKED;
    public static final EnumC13047l0 CANCELLED;
    public static final EnumC13047l0 ENQUEUED;
    public static final EnumC13047l0 FAILED;
    public static final EnumC13047l0 RUNNING;
    public static final EnumC13047l0 SUCCEEDED;

    static {
        EnumC13047l0 enumC13047l0 = new EnumC13047l0("ENQUEUED", 0);
        ENQUEUED = enumC13047l0;
        EnumC13047l0 enumC13047l1 = new EnumC13047l0("RUNNING", 1);
        RUNNING = enumC13047l1;
        EnumC13047l0 enumC13047l2 = new EnumC13047l0("SUCCEEDED", 2);
        SUCCEEDED = enumC13047l2;
        EnumC13047l0 enumC13047l3 = new EnumC13047l0("FAILED", 3);
        FAILED = enumC13047l3;
        EnumC13047l0 enumC13047l4 = new EnumC13047l0("BLOCKED", 4);
        BLOCKED = enumC13047l4;
        EnumC13047l0 enumC13047l5 = new EnumC13047l0("CANCELLED", 5);
        CANCELLED = enumC13047l5;
        EnumC13047l0[] enumC13047l0Arr = {enumC13047l0, enumC13047l1, enumC13047l2, enumC13047l3, enumC13047l4, enumC13047l5};
        $VALUES = enumC13047l0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13047l0Arr);
    }

    public static EnumC13047l0 valueOf(String str) {
        return (EnumC13047l0) Enum.valueOf(EnumC13047l0.class, str);
    }

    public static EnumC13047l0[] values() {
        return (EnumC13047l0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22538a() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
