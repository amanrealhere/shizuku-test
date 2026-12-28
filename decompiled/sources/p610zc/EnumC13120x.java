package p610zc;

import cd.AbstractC1679r1;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: zc.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC13120x {
    private static final /* synthetic */ EnumC13120x[] $VALUES;
    public static final EnumC13120x DEFAULT;
    public static final EnumC13120x STRING;

    static {
        EnumC13120x enumC13120x = new EnumC13120x() { // from class: zc.v
            @Override // p610zc.EnumC13120x
            /* JADX INFO: renamed from: a */
            public final AbstractC13102g0 mo22598a() {
                return AbstractC1679r1.f6684k;
            }
        };
        DEFAULT = enumC13120x;
        EnumC13120x enumC13120x2 = new EnumC13120x() { // from class: zc.w
            @Override // p610zc.EnumC13120x
            /* JADX INFO: renamed from: a */
            public final AbstractC13102g0 mo22598a() {
                return AbstractC1679r1.f6685l;
            }
        };
        STRING = enumC13120x2;
        $VALUES = new EnumC13120x[]{enumC13120x, enumC13120x2};
    }

    public static EnumC13120x valueOf(String str) {
        return (EnumC13120x) Enum.valueOf(EnumC13120x.class, str);
    }

    public static EnumC13120x[] values() {
        return (EnumC13120x[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC13102g0 mo22598a();
}
