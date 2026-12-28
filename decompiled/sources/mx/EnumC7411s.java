package mx;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.C6997k0;
import p295lx.C7000m;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: mx.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC7411s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7411s[] $VALUES;
    public static final EnumC7411s ACCEPT_NULL;
    public static final EnumC7411s NOT_NULL;
    public static final EnumC7411s START;
    public static final EnumC7411s UNKNOWN;

    static {
        EnumC7411s enumC7411s = new EnumC7411s() { // from class: mx.q
            @Override // mx.EnumC7411s
            /* JADX INFO: renamed from: a */
            public final EnumC7411s mo15941a(AbstractC6978b1 nextType) {
                AbstractC6405j.m14278f(nextType, "nextType");
                return EnumC7411s.m15942b(nextType);
            }
        };
        START = enumC7411s;
        EnumC7411s enumC7411s2 = new EnumC7411s() { // from class: mx.o
            @Override // mx.EnumC7411s
            /* JADX INFO: renamed from: a */
            public final EnumC7411s mo15941a(AbstractC6978b1 nextType) {
                AbstractC6405j.m14278f(nextType, "nextType");
                return EnumC7411s.m15942b(nextType);
            }
        };
        ACCEPT_NULL = enumC7411s2;
        EnumC7411s enumC7411s3 = new EnumC7411s() { // from class: mx.r
            @Override // mx.EnumC7411s
            /* JADX INFO: renamed from: a */
            public final EnumC7411s mo15941a(AbstractC6978b1 nextType) {
                AbstractC6405j.m14278f(nextType, "nextType");
                EnumC7411s enumC7411sM15942b = EnumC7411s.m15942b(nextType);
                return enumC7411sM15942b == EnumC7411s.ACCEPT_NULL ? this : enumC7411sM15942b;
            }
        };
        UNKNOWN = enumC7411s3;
        EnumC7411s enumC7411s4 = new EnumC7411s() { // from class: mx.p
            @Override // mx.EnumC7411s
            /* JADX INFO: renamed from: a */
            public final EnumC7411s mo15941a(AbstractC6978b1 nextType) {
                AbstractC6405j.m14278f(nextType, "nextType");
                return this;
            }
        };
        NOT_NULL = enumC7411s4;
        EnumC7411s[] enumC7411sArr = {enumC7411s, enumC7411s2, enumC7411s3, enumC7411s4};
        $VALUES = enumC7411sArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7411sArr);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC7411s m15942b(AbstractC6978b1 abstractC6978b1) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        if (abstractC6978b1.mo15124k0()) {
            return ACCEPT_NULL;
        }
        if (abstractC6978b1 instanceof C7000m) {
        }
        return AbstractC6979c.m15146h(C7405m.f31036a.m15939c(), AbstractC6979c.m15151m(abstractC6978b1), C6997k0.f30079b) ? NOT_NULL : UNKNOWN;
    }

    public static EnumC7411s valueOf(String str) {
        return (EnumC7411s) Enum.valueOf(EnumC7411s.class, str);
    }

    public static EnumC7411s[] values() {
        return (EnumC7411s[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract EnumC7411s mo15941a(AbstractC6978b1 abstractC6978b1);
}
