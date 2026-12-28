package p295lx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lx.c1[], still in use, count: 1, list:
  (r0v1 lx.c1[]) from 0x002f: INVOKE (r0v1 lx.c1[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: lx.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6981c1 {
    INVARIANT(0, "INVARIANT", "", 0),
    IN_VARIANCE(1, "IN_VARIANCE", "in", -1),
    OUT_VARIANCE(2, "OUT_VARIANCE", "out", 1);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final String label;
    private final int superpositionFactor;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC6981c1Arr);
    }

    public EnumC6981c1(int i11, String str, String str2, int i12) {
        super(str, i11);
        this.label = str2;
        this.allowsInPosition = z;
        this.allowsOutPosition = z;
        this.superpositionFactor = i12;
    }

    public static EnumC6981c1 valueOf(String str) {
        return (EnumC6981c1) Enum.valueOf(EnumC6981c1.class, str);
    }

    public static EnumC6981c1[] values() {
        return (EnumC6981c1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m15169a() {
        return this.allowsOutPosition;
    }

    /* JADX INFO: renamed from: b */
    public final String m15170b() {
        return this.label;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.label;
    }
}
