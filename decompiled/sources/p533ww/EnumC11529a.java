package p533ww;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ww.a[], still in use, count: 1, list:
  (r0v1 ww.a[]) from 0x0025: INVOKE (r0v1 ww.a[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ww.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11529a {
    NO_ARGUMENTS(3),
    UNLESS_EMPTY(2),
    ALWAYS_PARENTHESIZED(true, true);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC11529aArr);
    }

    public EnumC11529a(boolean z9, boolean z11) {
        super(str, i);
        this.includeAnnotationArguments = z9;
        this.includeEmptyAnnotationArguments = z11;
    }

    public static EnumC11529a valueOf(String str) {
        return (EnumC11529a) Enum.valueOf(EnumC11529a.class, str);
    }

    public static EnumC11529a[] values() {
        return (EnumC11529a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20735a() {
        return this.includeAnnotationArguments;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20736b() {
        return this.includeEmptyAnnotationArguments;
    }

    public /* synthetic */ EnumC11529a(int i11) {
        this((i11 & 1) == 0, false);
    }
}
