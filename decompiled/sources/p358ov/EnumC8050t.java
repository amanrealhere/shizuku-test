package p358ov;

import kotlin.enums.EnumEntries;
import p489uw.C10469b;
import p489uw.C10473f;
import p545x9.AbstractC11664aa;
import p578y9.AbstractC12620s1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ov.t[], still in use, count: 1, list:
  (r0v1 ov.t[]) from 0x0046: INVOKE (r0v1 ov.t[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ov.t */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8050t {
    UBYTE(AbstractC12620s1.m22153a("kotlin/UByte", false)),
    USHORT(AbstractC12620s1.m22153a("kotlin/UShort", false)),
    UINT(AbstractC12620s1.m22153a("kotlin/UInt", false)),
    ULONG(AbstractC12620s1.m22153a("kotlin/ULong", false));

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final C10469b arrayClassId;
    private final C10469b classId;
    private final C10473f typeName;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC8050tArr);
    }

    public EnumC8050t(C10469b c10469b) {
        super(str, i);
        this.classId = c10469b;
        C10473f c10473fM19758f = c10469b.m19758f();
        this.typeName = c10473fM19758f;
        this.arrayClassId = new C10469b(c10469b.f41880a, C10473f.m19773e(c10473fM19758f.m19776b() + "Array"));
    }

    public static EnumC8050t valueOf(String str) {
        return (EnumC8050t) Enum.valueOf(EnumC8050t.class, str);
    }

    public static EnumC8050t[] values() {
        return (EnumC8050t[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final C10469b m17113a() {
        return this.arrayClassId;
    }

    /* JADX INFO: renamed from: b */
    public final C10469b m17114b() {
        return this.classId;
    }

    /* JADX INFO: renamed from: c */
    public final C10473f m17115c() {
        return this.typeName;
    }
}
