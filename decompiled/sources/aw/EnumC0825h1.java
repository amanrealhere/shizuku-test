package aw;

import bw.C1218h;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;
import rw.AbstractC9242d;
import rw.C9241c;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 aw.h1[], still in use, count: 1, list:
  (r0v1 aw.h1[]) from 0x002e: INVOKE (r0v1 aw.h1[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: aw.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0825h1 {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final C1218h flag;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC0825h1Arr);
    }

    public EnumC0825h1(int i11) {
        super(str, i);
        C9241c MEMBER_KIND = AbstractC9242d.f38149p;
        AbstractC6405j.m14277e(MEMBER_KIND, "MEMBER_KIND");
        this.flag = new C1218h(MEMBER_KIND, i11);
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m2317a() {
        return $ENTRIES;
    }

    public static EnumC0825h1 valueOf(String str) {
        return (EnumC0825h1) Enum.valueOf(EnumC0825h1.class, str);
    }

    public static EnumC0825h1[] values() {
        return (EnumC0825h1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b */
    public final C1218h m2318b() {
        return this.flag;
    }
}
