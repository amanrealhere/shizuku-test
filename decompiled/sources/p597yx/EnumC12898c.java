package p597yx;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yx.c[], still in use, count: 1, list:
  (r0v1 yx.c[]) from 0x005a: INVOKE (r0v1 yx.c[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: yx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12898c {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final TimeUnit timeUnit;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC12898cArr);
    }

    public EnumC12898c(TimeUnit timeUnit) {
        super(str, i);
        this.timeUnit = timeUnit;
    }

    public static EnumC12898c valueOf(String str) {
        return (EnumC12898c) Enum.valueOf(EnumC12898c.class, str);
    }

    public static EnumC12898c[] values() {
        return (EnumC12898c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final TimeUnit m22383a() {
        return this.timeUnit;
    }
}
