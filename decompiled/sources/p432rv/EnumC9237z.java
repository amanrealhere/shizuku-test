package p432rv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rv.z */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9237z {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9237z[] $VALUES;
    public static final EnumC9237z ABSTRACT;
    public static final C9235y Companion;
    public static final EnumC9237z FINAL;
    public static final EnumC9237z OPEN;
    public static final EnumC9237z SEALED;

    static {
        EnumC9237z enumC9237z = new EnumC9237z("FINAL", 0);
        FINAL = enumC9237z;
        EnumC9237z enumC9237z2 = new EnumC9237z("SEALED", 1);
        SEALED = enumC9237z2;
        EnumC9237z enumC9237z3 = new EnumC9237z("OPEN", 2);
        OPEN = enumC9237z3;
        EnumC9237z enumC9237z4 = new EnumC9237z("ABSTRACT", 3);
        ABSTRACT = enumC9237z4;
        EnumC9237z[] enumC9237zArr = {enumC9237z, enumC9237z2, enumC9237z3, enumC9237z4};
        $VALUES = enumC9237zArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC9237zArr);
        Companion = new C9235y();
    }

    public static EnumC9237z valueOf(String str) {
        return (EnumC9237z) Enum.valueOf(EnumC9237z.class, str);
    }

    public static EnumC9237z[] values() {
        return (EnumC9237z[]) $VALUES.clone();
    }
}
