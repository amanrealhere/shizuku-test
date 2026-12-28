package h00;

import b50.AbstractC1071k;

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
/* JADX INFO: renamed from: h00.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC5241h0 {
    private static final /* synthetic */ EnumC5241h0[] $VALUES;
    public static final EnumC5241h0 ASCII;
    public static final EnumC5241h0 PKCS12;
    public static final EnumC5241h0 UTF8;

    static {
        EnumC5241h0 enumC5241h0 = new EnumC5241h0() { // from class: h00.e0
            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: a */
            public final byte[] mo12710a(char[] cArr) {
                return AbstractC5233d0.m12685b(cArr);
            }

            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: b */
            public final String mo12711b() {
                return "ASCII";
            }
        };
        ASCII = enumC5241h0;
        EnumC5241h0 enumC5241h1 = new EnumC5241h0() { // from class: h00.f0
            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: a */
            public final byte[] mo12710a(char[] cArr) {
                return cArr != null ? AbstractC1071k.m2679g(cArr) : new byte[0];
            }

            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: b */
            public final String mo12711b() {
                return "UTF8";
            }
        };
        UTF8 = enumC5241h1;
        EnumC5241h0 enumC5241h2 = new EnumC5241h0() { // from class: h00.g0
            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: a */
            public final byte[] mo12710a(char[] cArr) {
                return AbstractC5233d0.m12684a(cArr);
            }

            @Override // h00.EnumC5241h0
            /* JADX INFO: renamed from: b */
            public final String mo12711b() {
                return "PKCS12";
            }
        };
        PKCS12 = enumC5241h2;
        $VALUES = new EnumC5241h0[]{enumC5241h0, enumC5241h1, enumC5241h2};
    }

    public static EnumC5241h0 valueOf(String str) {
        return (EnumC5241h0) Enum.valueOf(EnumC5241h0.class, str);
    }

    public static EnumC5241h0[] values() {
        return (EnumC5241h0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo12710a(char[] cArr);

    /* JADX INFO: renamed from: b */
    public abstract String mo12711b();
}
