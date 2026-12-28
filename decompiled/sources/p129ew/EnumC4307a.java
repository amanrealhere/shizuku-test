package p129ew;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ew.a[], still in use, count: 1, list:
  (r0v1 ew.a[]) from 0x0046: INVOKE (r0v1 ew.a[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ew.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4307a {
    METHOD_RETURN_TYPE("METHOD"),
    VALUE_PARAMETER("PARAMETER"),
    FIELD("FIELD"),
    TYPE_USE("TYPE_USE"),
    TYPE_PARAMETER_BOUNDS("TYPE_USE"),
    TYPE_PARAMETER("TYPE_PARAMETER");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String javaTarget;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC4307aArr);
    }

    public EnumC4307a(String str) {
        super(str, i);
        this.javaTarget = str;
    }

    public static EnumC4307a valueOf(String str) {
        return (EnumC4307a) Enum.valueOf(EnumC4307a.class, str);
    }

    public static EnumC4307a[] values() {
        return (EnumC4307a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m11768a() {
        return this.javaTarget;
    }
}
