package p358ov;

import java.util.Set;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import lu.EnumC6861j;
import mu.AbstractC7329l;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ov.l[], still in use, count: 1, list:
  (r0v1 ov.l[]) from 0x0066: INVOKE (r0v1 ov.l[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: ov.l */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8042l {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C8041k Companion;
    public static final Set<EnumC8042l> NUMBER_TYPES;
    private final Lazy arrayTypeFqName$delegate;
    private final C10473f arrayTypeName;
    private final Lazy typeFqName$delegate;
    private final C10473f typeName;

    static {
        EnumC8042l enumC8042l = CHAR;
        EnumC8042l enumC8042l2 = BYTE;
        EnumC8042l enumC8042l3 = SHORT;
        EnumC8042l enumC8042l4 = INT;
        EnumC8042l enumC8042l5 = FLOAT;
        EnumC8042l enumC8042l6 = LONG;
        EnumC8042l enumC8042l7 = DOUBLE;
        $ENTRIES = AbstractC11664aa.m20951a(enumC8042lArr);
        Companion = new C8041k();
        NUMBER_TYPES = AbstractC7329l.m15683Q(new EnumC8042l[]{enumC8042l, enumC8042l2, enumC8042l3, enumC8042l4, enumC8042l5, enumC8042l6, enumC8042l7});
    }

    public EnumC8042l(String str) {
        super(str, i);
        this.typeName = C10473f.m19773e(str);
        this.arrayTypeName = C10473f.m19773e(str.concat("Array"));
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.typeFqName$delegate = AbstractC11248pe.m20528a(enumC6861j, new C8040j(this, 0));
        this.arrayTypeFqName$delegate = AbstractC11248pe.m20528a(enumC6861j, new C8040j(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public static C10470c m17101a(EnumC8042l enumC8042l) {
        return AbstractC8047q.f34099l.m19760a(enumC8042l.typeName);
    }

    /* JADX INFO: renamed from: b */
    public static C10470c m17102b(EnumC8042l enumC8042l) {
        return AbstractC8047q.f34099l.m19760a(enumC8042l.arrayTypeName);
    }

    public static EnumC8042l valueOf(String str) {
        return (EnumC8042l) Enum.valueOf(EnumC8042l.class, str);
    }

    public static EnumC8042l[] values() {
        return (EnumC8042l[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c */
    public final C10470c m17103c() {
        return (C10470c) this.arrayTypeFqName$delegate.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C10473f m17104d() {
        return this.arrayTypeName;
    }

    /* JADX INFO: renamed from: e */
    public final C10470c m17105e() {
        return (C10470c) this.typeFqName$delegate.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C10473f m17106f() {
        return this.typeName;
    }
}
