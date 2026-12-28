package p192hc;

import nc.AbstractC7535o;
import nc.C7534n;
import p373pc.C8217b;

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
/* JADX INFO: renamed from: hc.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC5402i {
    private static final /* synthetic */ EnumC5402i[] $VALUES;

    /* JADX INFO: renamed from: EQ */
    public static final EnumC5402i f25023EQ;

    /* JADX INFO: renamed from: GE */
    public static final EnumC5402i f25024GE;

    /* JADX INFO: renamed from: GT */
    public static final EnumC5402i f25025GT;

    /* JADX INFO: renamed from: LE */
    public static final EnumC5402i f25026LE;

    /* JADX INFO: renamed from: LT */
    public static final EnumC5402i f25027LT;

    /* JADX INFO: renamed from: NE */
    public static final EnumC5402i f25028NE;

    static {
        EnumC5402i enumC5402i = new EnumC5402i() { // from class: hc.c
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31598u, null, AbstractC7535o.f31453C, null);
            }
        };
        f25027LT = enumC5402i;
        EnumC5402i enumC5402i2 = new EnumC5402i() { // from class: hc.d
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31604w, null, AbstractC7535o.f31459E, null);
            }
        };
        f25026LE = enumC5402i2;
        EnumC5402i enumC5402i3 = new EnumC5402i() { // from class: hc.e
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31592s, AbstractC7535o.f31610y, AbstractC7535o.f31447A, AbstractC7535o.f31465G);
            }
        };
        f25023EQ = enumC5402i3;
        EnumC5402i enumC5402i4 = new EnumC5402i() { // from class: hc.f
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31601v, null, AbstractC7535o.f31456D, null);
            }
        };
        f25024GE = enumC5402i4;
        EnumC5402i enumC5402i5 = new EnumC5402i() { // from class: hc.g
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31607x, null, AbstractC7535o.f31462F, null);
            }
        };
        f25025GT = enumC5402i5;
        EnumC5402i enumC5402i6 = new EnumC5402i() { // from class: hc.h
            @Override // p192hc.EnumC5402i
            /* JADX INFO: renamed from: a */
            public final C7534n mo12928a(C8217b c8217b) {
                return AbstractC7535o.m16068a(c8217b, AbstractC7535o.f31595t, AbstractC7535o.f31613z, AbstractC7535o.f31450B, AbstractC7535o.f31468H);
            }
        };
        f25028NE = enumC5402i6;
        $VALUES = new EnumC5402i[]{enumC5402i, enumC5402i2, enumC5402i3, enumC5402i4, enumC5402i5, enumC5402i6};
    }

    public static EnumC5402i valueOf(String str) {
        return (EnumC5402i) Enum.valueOf(EnumC5402i.class, str);
    }

    public static EnumC5402i[] values() {
        return (EnumC5402i[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract C7534n mo12928a(C8217b c8217b);
}
