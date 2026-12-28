package p245jr;

import kotlin.enums.EnumEntries;
import p281l8.C6661d;
import p522w9.AbstractC11322td;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SHOW' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: jr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6188c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6188c[] $VALUES;
    public static final EnumC6188c HIDE;
    public static final EnumC6188c MAGIC_STICK;
    public static final EnumC6188c MOVE;
    public static final EnumC6188c SHOW;
    private final C6661d config;

    static {
        double dM20570b = AbstractC11322td.m20570b(70.0d);
        double dM20569a = AbstractC11322td.m20569a(7.0d);
        EnumC6188c enumC6188c = new EnumC6188c("SHOW", 0, new C6661d(dM20570b, dM20569a));
        SHOW = enumC6188c;
        EnumC6188c enumC6188c2 = new EnumC6188c("MOVE", 1, new C6661d(AbstractC11322td.m20570b(50.0d), AbstractC11322td.m20569a(11.0d)));
        MOVE = enumC6188c2;
        EnumC6188c enumC6188c3 = new EnumC6188c("HIDE", 2, new C6661d(AbstractC11322td.m20570b(30.0d), AbstractC11322td.m20569a(10.0d)));
        HIDE = enumC6188c3;
        EnumC6188c enumC6188c4 = new EnumC6188c("MAGIC_STICK", 3, new C6661d(AbstractC11322td.m20570b(40.0d), dM20569a));
        MAGIC_STICK = enumC6188c4;
        EnumC6188c[] enumC6188cArr = {enumC6188c, enumC6188c2, enumC6188c3, enumC6188c4};
        $VALUES = enumC6188cArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6188cArr);
    }

    public EnumC6188c(String str, int i11, C6661d c6661d) {
        super(str, i11);
        this.config = c6661d;
    }

    public static EnumC6188c valueOf(String str) {
        return (EnumC6188c) Enum.valueOf(EnumC6188c.class, str);
    }

    public static EnumC6188c[] values() {
        return (EnumC6188c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final C6661d m14006a() {
        return this.config;
    }
}
