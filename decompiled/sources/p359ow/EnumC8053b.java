package p359ow;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import mu.AbstractC7315c0;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ow.b[], still in use, count: 1, list:
  (r0v1 ow.b[]) from 0x0042: INVOKE (r0v1 ow.b[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ow.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8053b {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C8052a Companion = new C8052a();
    private static final Map<Integer, EnumC8053b> entryById;

    /* JADX INFO: renamed from: id */
    private final int f34111id;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC8053b[]{r0, r1, r2, r3, r4, r5});
        EnumC8053b[] enumC8053bArrValues = values();
        int iM15647a = AbstractC7315c0.m15647a(enumC8053bArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (EnumC8053b enumC8053b : enumC8053bArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC8053b.f34111id), enumC8053b);
        }
        entryById = linkedHashMap;
    }

    public EnumC8053b(int i11) {
        super(str, i);
        this.f34111id = i11;
    }

    public static EnumC8053b valueOf(String str) {
        return (EnumC8053b) Enum.valueOf(EnumC8053b.class, str);
    }

    public static EnumC8053b[] values() {
        return (EnumC8053b[]) $VALUES.clone();
    }
}
