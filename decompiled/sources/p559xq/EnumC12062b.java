package p559xq;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xq.b[], still in use, count: 1, list:
  (r0v1 xq.b[]) from 0x001e: INVOKE (r0v1 xq.b[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: xq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12062b {
    GRPC("grpc"),
    HTTP2("http2");


    /* JADX INFO: renamed from: b */
    public static final C12061a f45907b = new C12061a();

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ EnumEntries f45911f;

    /* JADX INFO: renamed from: a */
    private final String f45912a;

    static {
        f45911f = AbstractC11664aa.m20951a(new EnumC12062b[]{r0, r1});
    }

    public EnumC12062b(String str) {
        super(str, i);
        this.f45912a = str;
    }

    public static EnumC12062b valueOf(String str) {
        return (EnumC12062b) Enum.valueOf(EnumC12062b.class, str);
    }

    public static EnumC12062b[] values() {
        return (EnumC12062b[]) f45910e.clone();
    }
}
