package p036bq;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1190a {

    /* JADX INFO: renamed from: a */
    public static final EnumC1190a f5066a;

    /* JADX INFO: renamed from: b */
    public static final EnumC1190a f5067b;

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ EnumC1190a[] f5068c;

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ EnumEntries f5069d;

    static {
        EnumC1190a enumC1190a = new EnumC1190a("AWAITING_LEN_PREFIX", 0);
        f5066a = enumC1190a;
        EnumC1190a enumC1190a2 = new EnumC1190a("AWAITING_DATA", 1);
        f5067b = enumC1190a2;
        EnumC1190a[] enumC1190aArr = {enumC1190a, enumC1190a2};
        f5068c = enumC1190aArr;
        f5069d = AbstractC11664aa.m20951a(enumC1190aArr);
    }

    public static EnumC1190a valueOf(String str) {
        return (EnumC1190a) Enum.valueOf(EnumC1190a.class, str);
    }

    public static EnumC1190a[] values() {
        return (EnumC1190a[]) f5068c.clone();
    }
}
