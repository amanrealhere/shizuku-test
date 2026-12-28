package p463ty;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ty.a0[], still in use, count: 1, list:
  (r0v1 ty.a0[]) from 0x0036: INVOKE (r0v1 ty.a0[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ty.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9902a0 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public final char begin;
    public final char end;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC9902a0Arr);
    }

    public EnumC9902a0(char c11, char c12) {
        super(str, i);
        this.begin = c11;
        this.end = c12;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m19157a() {
        return $ENTRIES;
    }

    public static EnumC9902a0 valueOf(String str) {
        return (EnumC9902a0) Enum.valueOf(EnumC9902a0.class, str);
    }

    public static EnumC9902a0[] values() {
        return (EnumC9902a0[]) $VALUES.clone();
    }
}
