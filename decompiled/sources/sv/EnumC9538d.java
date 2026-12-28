package sv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;
import p545x9.AbstractC11723f9;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 sv.d[], still in use, count: 1, list:
  (r0v1 sv.d[]) from 0x007b: INVOKE (r0v1 sv.d[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: sv.d */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9538d {
    ALL(null),
    FIELD(null),
    FILE(null),
    PROPERTY(null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String renderName;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC9538dArr);
    }

    public EnumC9538d(String str) {
        super(str, i);
        this.renderName = str == null ? AbstractC11723f9.m21017c(name()) : str;
    }

    public static EnumC9538d valueOf(String str) {
        return (EnumC9538d) Enum.valueOf(EnumC9538d.class, str);
    }

    public static EnumC9538d[] values() {
        return (EnumC9538d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m18697a() {
        return this.renderName;
    }
}
