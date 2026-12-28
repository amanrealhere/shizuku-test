package androidx.core.widget;

import a10.C0009b;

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
/* JADX INFO: renamed from: androidx.core.widget.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC0306b0 {
    private static final /* synthetic */ EnumC0306b0[] $VALUES;
    public static final EnumC0306b0 HIDING;
    public static final EnumC0306b0 NONE;
    public static final EnumC0306b0 PRESSED;
    public static final EnumC0306b0 SHOWN;

    static {
        EnumC0306b0 enumC0306b0 = new EnumC0306b0() { // from class: androidx.core.widget.x
            @Override // androidx.core.widget.EnumC0306b0
            /* JADX INFO: renamed from: a */
            public final void mo850a(C0310d0 c0310d0) {
                c0310d0.f1544k.set(0, 0, 0, 0);
            }
        };
        NONE = enumC0306b0;
        EnumC0306b0 enumC0306b1 = new EnumC0306b0() { // from class: androidx.core.widget.y
            @Override // androidx.core.widget.EnumC0306b0
            /* JADX INFO: renamed from: a */
            public final void mo850a(C0310d0 c0310d0) {
            }
        };
        HIDING = enumC0306b1;
        EnumC0306b0 enumC0306b2 = new EnumC0306b0() { // from class: androidx.core.widget.z
            @Override // androidx.core.widget.EnumC0306b0
            /* JADX INFO: renamed from: a */
            public final void mo850a(C0310d0 c0310d0) {
                ((C0009b) c0310d0.f1538e).m28M(c0310d0.f1556w);
                c0310d0.m865f(c0310d0.f1539f.f1599f, c0310d0.f1544k);
            }
        };
        SHOWN = enumC0306b2;
        EnumC0306b0 enumC0306b3 = new EnumC0306b0() { // from class: androidx.core.widget.a0
            @Override // androidx.core.widget.EnumC0306b0
            /* JADX INFO: renamed from: a */
            public final void mo850a(C0310d0 c0310d0) {
                ((C0009b) c0310d0.f1538e).m28M(c0310d0.f1556w);
                c0310d0.m865f(c0310d0.f1539f.f1599f, c0310d0.f1544k);
            }
        };
        PRESSED = enumC0306b3;
        $VALUES = new EnumC0306b0[]{enumC0306b0, enumC0306b1, enumC0306b2, enumC0306b3};
    }

    public static EnumC0306b0 valueOf(String str) {
        return (EnumC0306b0) Enum.valueOf(EnumC0306b0.class, str);
    }

    public static EnumC0306b0[] values() {
        return (EnumC0306b0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo850a(C0310d0 c0310d0);
}
