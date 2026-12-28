package p461tq;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tq.q */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9856q {

    /* JADX INFO: renamed from: a */
    public static final EnumC9856q f40415a;

    /* JADX INFO: renamed from: b */
    public static final EnumC9856q f40416b;

    /* JADX INFO: renamed from: c */
    public static final EnumC9856q f40417c;

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ EnumC9856q[] f40418d;

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ EnumEntries f40419e;

    static {
        EnumC9856q enumC9856q = new EnumC9856q("ATTESTATION", 0);
        f40415a = enumC9856q;
        EnumC9856q enumC9856q2 = new EnumC9856q("POLICY", 1);
        f40416b = enumC9856q2;
        EnumC9856q enumC9856q3 = new EnumC9856q("REVOCATION", 2);
        f40417c = enumC9856q3;
        EnumC9856q[] enumC9856qArr = {enumC9856q, enumC9856q2, enumC9856q3};
        f40418d = enumC9856qArr;
        f40419e = AbstractC11664aa.m20951a(enumC9856qArr);
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m19077a() {
        return f40419e;
    }

    public static EnumC9856q valueOf(String str) {
        return (EnumC9856q) Enum.valueOf(EnumC9856q.class, str);
    }

    public static EnumC9856q[] values() {
        return (EnumC9856q[]) f40418d.clone();
    }
}
