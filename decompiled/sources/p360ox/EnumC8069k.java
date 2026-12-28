package p360ox;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ox.k[], still in use, count: 1, list:
  (r0v1 ox.k[]) from 0x002a: INVOKE (r0v1 ox.k[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ox.k */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8069k {
    IN("in"),
    OUT("out"),
    INV("");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String presentation;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC8069kArr);
    }

    public EnumC8069k(String str) {
        super(str, i);
        this.presentation = str;
    }

    public static EnumC8069k valueOf(String str) {
        return (EnumC8069k) Enum.valueOf(EnumC8069k.class, str);
    }

    public static EnumC8069k[] values() {
        return (EnumC8069k[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.presentation;
    }
}
