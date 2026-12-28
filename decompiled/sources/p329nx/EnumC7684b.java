package p329nx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nx.b[], still in use, count: 1, list:
  (r0v1 nx.b[]) from 0x005a: INVOKE (r0v1 nx.b[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: nx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7684b {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String debugText;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC7684bArr);
    }

    public EnumC7684b(String str) {
        super(str, i);
        this.debugText = str;
    }

    public static EnumC7684b valueOf(String str) {
        return (EnumC7684b) Enum.valueOf(EnumC7684b.class, str);
    }

    public static EnumC7684b[] values() {
        return (EnumC7684b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m16216a() {
        return this.debugText;
    }
}
