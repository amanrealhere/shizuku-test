package p362p;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 p.a[], still in use, count: 1, list:
  (r0v1 p.a[]) from 0x0051: INVOKE (r0v1 p.a[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: p.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8074a {
    SMALL(1.0f),
    MEDIUM(1.15f),
    LARGE(1.3f),
    EXTRA_LARGE(1.5f),
    HUGE(1.7f),
    EXTRA_HUGE(2.0f);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final float ratio;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC8074aArr);
    }

    public EnumC8074a(float f11) {
        super(str, i);
        this.ratio = f11;
    }

    public static EnumC8074a valueOf(String str) {
        return (EnumC8074a) Enum.valueOf(EnumC8074a.class, str);
    }

    public static EnumC8074a[] values() {
        return (EnumC8074a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final float m17162a() {
        return this.ratio;
    }
}
