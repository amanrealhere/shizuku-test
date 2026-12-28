package p358ov;

import kotlin.enums.EnumEntries;
import p489uw.C10469b;
import p489uw.C10473f;
import p545x9.AbstractC11664aa;
import p578y9.AbstractC12620s1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ov.s[], still in use, count: 1, list:
  (r0v1 ov.s[]) from 0x0046: INVOKE (r0v1 ov.s[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ov.s */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8049s {
    UBYTEARRAY(AbstractC12620s1.m22153a("kotlin/UByteArray", false)),
    USHORTARRAY(AbstractC12620s1.m22153a("kotlin/UShortArray", false)),
    UINTARRAY(AbstractC12620s1.m22153a("kotlin/UIntArray", false)),
    ULONGARRAY(AbstractC12620s1.m22153a("kotlin/ULongArray", false));

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final C10469b classId;
    private final C10473f typeName;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC8049sArr);
    }

    public EnumC8049s(C10469b c10469b) {
        super(str, i);
        this.classId = c10469b;
        this.typeName = c10469b.m19758f();
    }

    public static EnumC8049s valueOf(String str) {
        return (EnumC8049s) Enum.valueOf(EnumC8049s.class, str);
    }

    public static EnumC8049s[] values() {
        return (EnumC8049s[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final C10473f m17112a() {
        return this.typeName;
    }
}
