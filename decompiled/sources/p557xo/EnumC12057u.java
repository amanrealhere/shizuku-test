package p557xo;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xo.u[], still in use, count: 1, list:
  (r0v1 xo.u[]) from 0x0042: INVOKE (r0v1 xo.u[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: xo.u */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12057u {
    DEVELOPER("developer"),
    SYSTEM("system"),
    USER("user"),
    ASSISTANT("assistant"),
    TOOL("tool");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C12056t Companion = new C12056t();
    private final String value;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC12057u[]{r0, r1, r2, r3, r4});
    }

    public EnumC12057u(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC12057u valueOf(String str) {
        return (EnumC12057u) Enum.valueOf(EnumC12057u.class, str);
    }

    public static EnumC12057u[] values() {
        return (EnumC12057u[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m21479a() {
        return this.value;
    }
}
