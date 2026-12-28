package p566xx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xx.n[], still in use, count: 1, list:
  (r0v1 xx.n[]) from 0x0054: INVOKE (r0v1 xx.n[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: xx.n */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12164n implements InterfaceC12154d {
    IGNORE_CASE(2),
    MULTILINE(8),
    LITERAL(16),
    UNIX_LINES(1),
    COMMENTS(4),
    DOT_MATCHES_ALL(32),
    CANON_EQ(128);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final int mask;
    private final int value;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC12164nArr);
    }

    public EnumC12164n(int i11) {
        super(str, i);
        this.value = i11;
        this.mask = i11;
    }

    public static EnumC12164n valueOf(String str) {
        return (EnumC12164n) Enum.valueOf(EnumC12164n.class, str);
    }

    public static EnumC12164n[] values() {
        return (EnumC12164n[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m21645a() {
        return this.value;
    }
}
