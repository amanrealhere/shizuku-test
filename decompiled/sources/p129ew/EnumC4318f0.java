package p129ew;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ew.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class EnumC4318f0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4318f0[] $VALUES;
    public static final EnumC4318f0 FALSE;
    public static final EnumC4318f0 INDEX;
    public static final EnumC4318f0 MAP_GET_OR_DEFAULT;
    public static final EnumC4318f0 NULL;
    private final Object defaultValue;

    static {
        EnumC4318f0 enumC4318f0 = new EnumC4318f0(0, null, "NULL");
        NULL = enumC4318f0;
        EnumC4318f0 enumC4318f1 = new EnumC4318f0(1, -1, "INDEX");
        INDEX = enumC4318f1;
        EnumC4318f0 enumC4318f2 = new EnumC4318f0(2, Boolean.FALSE, "FALSE");
        FALSE = enumC4318f2;
        C4316e0 c4316e0 = new C4316e0(3, null, "MAP_GET_OR_DEFAULT");
        MAP_GET_OR_DEFAULT = c4316e0;
        EnumC4318f0[] enumC4318f0Arr = {enumC4318f0, enumC4318f1, enumC4318f2, c4316e0};
        $VALUES = enumC4318f0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4318f0Arr);
    }

    public EnumC4318f0(int i11, Object obj, String str) {
        super(str, i11);
        this.defaultValue = obj;
    }

    public static EnumC4318f0 valueOf(String str) {
        return (EnumC4318f0) Enum.valueOf(EnumC4318f0.class, str);
    }

    public static EnumC4318f0[] values() {
        return (EnumC4318f0[]) $VALUES.clone();
    }
}
