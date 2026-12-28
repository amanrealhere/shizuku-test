package p546xa;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xa.b[], still in use, count: 1, list:
  (r0v1 xa.b[]) from 0x002a: INVOKE (r0v1 xa.b[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: xa.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11966b {
    START_FIRST("start_first"),
    START_SECOND("start_second"),
    END_FIRST("end_first");

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: id */
    private final String f45522id;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC11966bArr);
    }

    public EnumC11966b(String str) {
        super(str, i);
        this.f45522id = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m21375a() {
        return $ENTRIES;
    }

    public static EnumC11966b valueOf(String str) {
        return (EnumC11966b) Enum.valueOf(EnumC11966b.class, str);
    }

    public static EnumC11966b[] values() {
        return (EnumC11966b[]) $VALUES.clone();
    }

    public final String getId() {
        return this.f45522id;
    }
}
