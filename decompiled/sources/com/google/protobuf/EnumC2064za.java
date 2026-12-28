package com.google.protobuf;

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
/* JADX INFO: renamed from: com.google.protobuf.za */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC2064za {
    private static final /* synthetic */ EnumC2064za[] $VALUES;
    public static final EnumC2064za LAZY;
    public static final EnumC2064za LOOSE;
    public static final EnumC2064za STRICT;

    static {
        EnumC2064za enumC2064za = new EnumC2064za() { // from class: com.google.protobuf.wa
            @Override // com.google.protobuf.EnumC2064za
            /* JADX INFO: renamed from: a */
            public final Object mo4725a(AbstractC1957r abstractC1957r) {
                return abstractC1957r.mo4356B();
            }
        };
        LOOSE = enumC2064za;
        EnumC2064za enumC2064za2 = new EnumC2064za() { // from class: com.google.protobuf.xa
            @Override // com.google.protobuf.EnumC2064za
            /* JADX INFO: renamed from: a */
            public final Object mo4725a(AbstractC1957r abstractC1957r) {
                return abstractC1957r.mo4357C();
            }
        };
        STRICT = enumC2064za2;
        EnumC2064za enumC2064za3 = new EnumC2064za() { // from class: com.google.protobuf.ya
            @Override // com.google.protobuf.EnumC2064za
            /* JADX INFO: renamed from: a */
            public final Object mo4725a(AbstractC1957r abstractC1957r) {
                return abstractC1957r.mo4375l();
            }
        };
        LAZY = enumC2064za3;
        $VALUES = new EnumC2064za[]{enumC2064za, enumC2064za2, enumC2064za3};
    }

    public static EnumC2064za valueOf(String name) {
        return (EnumC2064za) Enum.valueOf(EnumC2064za.class, name);
    }

    public static EnumC2064za[] values() {
        return (EnumC2064za[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo4725a(AbstractC1957r abstractC1957r);
}
