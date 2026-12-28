package com.sec.spac.shaded.google.protobuf;

import java.util.Objects;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.n2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3481n2 extends AbstractC3455h0 {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final C3481n2 DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

    static {
        C3481n2 c3481n2 = new C3481n2();
        DEFAULT_INSTANCE = c3481n2;
        AbstractC3455h0.m10574q(C3481n2.class, c3481n2);
    }

    /* JADX INFO: renamed from: F */
    public static C3473l2 m10645F() {
        return (C3473l2) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: s */
    public static void m10646s(C3481n2 c3481n2, boolean z9) {
        c3481n2.kindCase_ = 4;
        c3481n2.kind_ = Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: t */
    public static void m10647t(C3481n2 c3481n2, C3511v1 c3511v1) {
        c3481n2.getClass();
        c3481n2.kind_ = c3511v1;
        c3481n2.kindCase_ = 5;
    }

    /* JADX INFO: renamed from: u */
    public static void m10648u(C3516x0 c3516x0, C3481n2 c3481n2) {
        c3481n2.getClass();
        c3481n2.kind_ = c3516x0;
        c3481n2.kindCase_ = 6;
    }

    /* JADX INFO: renamed from: v */
    public static void m10649v(C3481n2 c3481n2, EnumC3452g1 enumC3452g1) {
        c3481n2.getClass();
        c3481n2.kind_ = Integer.valueOf(enumC3452g1.mo2163a());
        c3481n2.kindCase_ = 1;
    }

    /* JADX INFO: renamed from: w */
    public static void m10650w(C3481n2 c3481n2, double d11) {
        c3481n2.kindCase_ = 2;
        c3481n2.kind_ = Double.valueOf(d11);
    }

    /* JADX INFO: renamed from: x */
    public static void m10651x(C3481n2 c3481n2, String str) {
        c3481n2.getClass();
        Objects.requireNonNull(str);
        c3481n2.kindCase_ = 3;
        c3481n2.kind_ = str;
    }

    /* JADX INFO: renamed from: z */
    public static C3481n2 m10652z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final EnumC3477m2 m10653A() {
        switch (this.kindCase_) {
            case 0:
                return EnumC3477m2.KIND_NOT_SET;
            case 1:
                return EnumC3477m2.NULL_VALUE;
            case 2:
                return EnumC3477m2.NUMBER_VALUE;
            case 3:
                return EnumC3477m2.STRING_VALUE;
            case 4:
                return EnumC3477m2.BOOL_VALUE;
            case 5:
                return EnumC3477m2.STRUCT_VALUE;
            case 6:
                return EnumC3477m2.LIST_VALUE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final C3516x0 m10654B() {
        return this.kindCase_ == 6 ? (C3516x0) this.kind_ : C3516x0.m10750t();
    }

    /* JADX INFO: renamed from: C */
    public final double m10655C() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: D */
    public final String m10656D() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }

    /* JADX INFO: renamed from: E */
    public final C3511v1 m10657E() {
        return this.kindCase_ == 5 ? (C3511v1) this.kind_ : C3511v1.m10745t();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC3469k2.f19237a[enumC3451g0.ordinal()]) {
            case 1:
                return new C3481n2();
            case 2:
                return new C3473l2(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", C3511v1.class, C3516x0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C3481n2.class) {
                    try {
                        c3447f0 = PARSER;
                        if (c3447f0 == null) {
                            c3447f0 = new C3447f0(DEFAULT_INSTANCE);
                            PARSER = c3447f0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return c3447f0;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m10658y() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }
}
