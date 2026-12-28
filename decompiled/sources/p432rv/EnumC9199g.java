package p432rv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rv.g[], still in use, count: 1, list:
  (r0v1 rv.g[]) from 0x004d: INVOKE (r0v1 rv.g[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: rv.g */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9199g {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String codeRepresentation;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC9199gArr);
    }

    public EnumC9199g(String str) {
        super(str, i);
        this.codeRepresentation = str;
    }

    public static EnumC9199g valueOf(String str) {
        return (EnumC9199g) Enum.valueOf(EnumC9199g.class, str);
    }

    public static EnumC9199g[] values() {
        return (EnumC9199g[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18462a() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
