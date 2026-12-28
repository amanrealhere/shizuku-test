package mw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7378f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7378f[] $VALUES;
    public static final EnumC7378f MUTABLE;
    public static final EnumC7378f READ_ONLY;

    static {
        EnumC7378f enumC7378f = new EnumC7378f("READ_ONLY", 0);
        READ_ONLY = enumC7378f;
        EnumC7378f enumC7378f2 = new EnumC7378f("MUTABLE", 1);
        MUTABLE = enumC7378f2;
        EnumC7378f[] enumC7378fArr = {enumC7378f, enumC7378f2};
        $VALUES = enumC7378fArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7378fArr);
    }

    public static EnumC7378f valueOf(String str) {
        return (EnumC7378f) Enum.valueOf(EnumC7378f.class, str);
    }

    public static EnumC7378f[] values() {
        return (EnumC7378f[]) $VALUES.clone();
    }
}
