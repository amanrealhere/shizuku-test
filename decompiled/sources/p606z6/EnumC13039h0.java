package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13039h0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13039h0[] $VALUES;
    public static final EnumC13039h0 DROP_WORK_REQUEST;
    public static final EnumC13039h0 RUN_AS_NON_EXPEDITED_WORK_REQUEST;

    static {
        EnumC13039h0 enumC13039h0 = new EnumC13039h0("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        RUN_AS_NON_EXPEDITED_WORK_REQUEST = enumC13039h0;
        EnumC13039h0 enumC13039h1 = new EnumC13039h0("DROP_WORK_REQUEST", 1);
        DROP_WORK_REQUEST = enumC13039h1;
        EnumC13039h0[] enumC13039h0Arr = {enumC13039h0, enumC13039h1};
        $VALUES = enumC13039h0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13039h0Arr);
    }

    public static EnumC13039h0 valueOf(String str) {
        return (EnumC13039h0) Enum.valueOf(EnumC13039h0.class, str);
    }

    public static EnumC13039h0[] values() {
        return (EnumC13039h0[]) $VALUES.clone();
    }
}
