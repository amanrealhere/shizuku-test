package p378pv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: pv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8277e {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC8277e[] $VALUES;
    public static final C8276d Companion;
    public static final EnumC8277e Function;
    public static final EnumC8277e KFunction;
    public static final EnumC8277e KSuspendFunction;
    public static final EnumC8277e SuspendFunction;
    public static final EnumC8277e UNKNOWN;

    static {
        EnumC8277e enumC8277e = new EnumC8277e("Function", 0);
        Function = enumC8277e;
        EnumC8277e enumC8277e2 = new EnumC8277e("SuspendFunction", 1);
        SuspendFunction = enumC8277e2;
        EnumC8277e enumC8277e3 = new EnumC8277e("KFunction", 2);
        KFunction = enumC8277e3;
        EnumC8277e enumC8277e4 = new EnumC8277e("KSuspendFunction", 3);
        KSuspendFunction = enumC8277e4;
        EnumC8277e enumC8277e5 = new EnumC8277e("UNKNOWN", 4);
        UNKNOWN = enumC8277e5;
        EnumC8277e[] enumC8277eArr = {enumC8277e, enumC8277e2, enumC8277e3, enumC8277e4, enumC8277e5};
        $VALUES = enumC8277eArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC8277eArr);
        Companion = new C8276d();
    }

    public static EnumC8277e valueOf(String str) {
        return (EnumC8277e) Enum.valueOf(EnumC8277e.class, str);
    }

    public static EnumC8277e[] values() {
        return (EnumC8277e[]) $VALUES.clone();
    }
}
