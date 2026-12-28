package p533ww;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;
import p566xx.AbstractC12172v;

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
/* JADX INFO: renamed from: ww.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC11552x {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11552x[] $VALUES;
    public static final EnumC11552x HTML;
    public static final EnumC11552x PLAIN;

    static {
        EnumC11552x enumC11552x = new EnumC11552x() { // from class: ww.w
            @Override // p533ww.EnumC11552x
            /* JADX INFO: renamed from: a */
            public final String mo20801a(String string) {
                AbstractC6405j.m14278f(string, "string");
                return string;
            }
        };
        PLAIN = enumC11552x;
        EnumC11552x enumC11552x2 = new EnumC11552x() { // from class: ww.v
            @Override // p533ww.EnumC11552x
            /* JADX INFO: renamed from: a */
            public final String mo20801a(String string) {
                AbstractC6405j.m14278f(string, "string");
                return AbstractC12172v.m21691l(AbstractC12172v.m21691l(string, "<", "&lt;", false), ">", "&gt;", false);
            }
        };
        HTML = enumC11552x2;
        EnumC11552x[] enumC11552xArr = {enumC11552x, enumC11552x2};
        $VALUES = enumC11552xArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11552xArr);
    }

    public static EnumC11552x valueOf(String str) {
        return (EnumC11552x) Enum.valueOf(EnumC11552x.class, str);
    }

    public static EnumC11552x[] values() {
        return (EnumC11552x[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo20801a(String str);
}
