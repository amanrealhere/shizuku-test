package aw;

import bw.C1218h;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;
import rw.AbstractC9242d;
import rw.C9241c;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 aw.i1[], still in use, count: 1, list:
  (r0v1 aw.i1[]) from 0x002e: INVOKE (r0v1 aw.i1[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: aw.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0828i1 {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final C1218h flag;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC0828i1Arr);
    }

    public EnumC0828i1(int i11) {
        super(str, i);
        C9241c MODALITY = AbstractC9242d.f38138e;
        AbstractC6405j.m14277e(MODALITY, "MODALITY");
        this.flag = new C1218h(MODALITY, i11);
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m2319a() {
        return $ENTRIES;
    }

    public static EnumC0828i1 valueOf(String str) {
        return (EnumC0828i1) Enum.valueOf(EnumC0828i1.class, str);
    }

    public static EnumC0828i1[] values() {
        return (EnumC0828i1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b */
    public final C1218h m2320b() {
        return this.flag;
    }
}
