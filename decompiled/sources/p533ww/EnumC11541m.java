package p533ww;

import java.util.ArrayList;
import java.util.Set;
import kotlin.enums.EnumEntries;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 ww.m[], still in use, count: 1, list:
  (r0v3 ww.m[]) from 0x00a8: INVOKE (r0v3 ww.m[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ww.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11541m {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final Set<EnumC11541m> ALL;
    public static final Set<EnumC11541m> ALL_EXCEPT_ANNOTATIONS;
    public static final C11540l Companion = new C11540l();
    private final boolean includeByDefault;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC11541m[]{r0, r1, r3, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
        EnumC11541m[] enumC11541mArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC11541m enumC11541m : enumC11541mArrValues) {
            if (enumC11541m.includeByDefault) {
                arrayList.add(enumC11541m);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = AbstractC7332o.m15711A0(arrayList);
        ALL = AbstractC7329l.m15683Q(values());
    }

    public EnumC11541m(boolean z9) {
        super(str, i);
        this.includeByDefault = z9;
    }

    public static EnumC11541m valueOf(String str) {
        return (EnumC11541m) Enum.valueOf(EnumC11541m.class, str);
    }

    public static EnumC11541m[] values() {
        return (EnumC11541m[]) $VALUES.clone();
    }
}
