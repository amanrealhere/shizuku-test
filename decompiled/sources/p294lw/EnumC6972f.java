package p294lw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6972f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6972f[] $VALUES;
    public static final EnumC6972f BINARY;
    public static final EnumC6972f SOURCE;

    static {
        EnumC6972f enumC6972f = new EnumC6972f("SOURCE", 0);
        SOURCE = enumC6972f;
        EnumC6972f enumC6972f2 = new EnumC6972f("BINARY", 1);
        BINARY = enumC6972f2;
        EnumC6972f[] enumC6972fArr = {enumC6972f, enumC6972f2};
        $VALUES = enumC6972fArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6972fArr);
    }

    public static EnumC6972f valueOf(String str) {
        return (EnumC6972f) Enum.valueOf(EnumC6972f.class, str);
    }

    public static EnumC6972f[] values() {
        return (EnumC6972f[]) $VALUES.clone();
    }
}
