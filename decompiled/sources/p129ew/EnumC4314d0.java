package p129ew;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ew.d0[], still in use, count: 1, list:
  (r0v1 ew.d0[]) from 0x0029: INVOKE (r0v1 ew.d0[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ew.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4314d0 {
    ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
    OBJECT_PARAMETER_NON_GENERIC(null, true),
    OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final boolean isObjectReplacedWithTypeParameter;
    private final String valueParametersSignature;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC4314d0Arr);
    }

    public EnumC4314d0(String str, boolean z9) {
        super(str, i);
        this.valueParametersSignature = str;
        this.isObjectReplacedWithTypeParameter = z9;
    }

    public static EnumC4314d0 valueOf(String str) {
        return (EnumC4314d0) Enum.valueOf(EnumC4314d0.class, str);
    }

    public static EnumC4314d0[] values() {
        return (EnumC4314d0[]) $VALUES.clone();
    }
}
