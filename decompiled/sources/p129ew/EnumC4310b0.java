package p129ew;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ew.b0[], still in use, count: 1, list:
  (r0v1 ew.b0[]) from 0x002a: INVOKE (r0v1 ew.b0[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ew.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4310b0 {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C4308a0 Companion = new C4308a0();
    private final String description;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC4310b0[]{r0, r1, r2});
    }

    public EnumC4310b0(String str) {
        super(str, i);
        this.description = str;
    }

    public static EnumC4310b0 valueOf(String str) {
        return (EnumC4310b0) Enum.valueOf(EnumC4310b0.class, str);
    }

    public static EnumC4310b0[] values() {
        return (EnumC4310b0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m11779a() {
        return this.description;
    }
}
