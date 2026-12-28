package p277l4;

import androidx.datastore.preferences.protobuf.AbstractC0341a0;
import androidx.datastore.preferences.protobuf.AbstractC0410x;
import androidx.datastore.preferences.protobuf.C0349c1;
import androidx.datastore.preferences.protobuf.C0356f;
import androidx.datastore.preferences.protobuf.C0413y;
import androidx.datastore.preferences.protobuf.EnumC0416z;
import androidx.datastore.preferences.protobuf.InterfaceC0411x0;

/* JADX INFO: renamed from: l4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6575i extends AbstractC0341a0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C6575i DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC0411x0 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C6575i c6575i = new C6575i();
        DEFAULT_INSTANCE = c6575i;
        AbstractC0341a0.m891j(C6575i.class, c6575i);
    }

    /* JADX INFO: renamed from: D */
    public static C6573g m14622D() {
        return (C6573g) ((AbstractC0410x) DEFAULT_INSTANCE.mo892c(EnumC0416z.NEW_BUILDER));
    }

    /* JADX INFO: renamed from: l */
    public static void m14623l(C6575i c6575i, long j11) {
        c6575i.valueCase_ = 4;
        c6575i.value_ = Long.valueOf(j11);
    }

    /* JADX INFO: renamed from: m */
    public static void m14624m(C6575i c6575i, String str) {
        c6575i.getClass();
        c6575i.valueCase_ = 5;
        c6575i.value_ = str;
    }

    /* JADX INFO: renamed from: n */
    public static void m14625n(C6575i c6575i, C6572f c6572f) {
        c6575i.getClass();
        c6575i.value_ = c6572f;
        c6575i.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: o */
    public static void m14626o(C6575i c6575i, double d11) {
        c6575i.valueCase_ = 7;
        c6575i.value_ = Double.valueOf(d11);
    }

    /* JADX INFO: renamed from: p */
    public static void m14627p(C6575i c6575i, C0356f c0356f) {
        c6575i.getClass();
        c6575i.valueCase_ = 8;
        c6575i.value_ = c0356f;
    }

    /* JADX INFO: renamed from: q */
    public static void m14628q(C6575i c6575i, boolean z9) {
        c6575i.valueCase_ = 1;
        c6575i.value_ = Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: r */
    public static void m14629r(C6575i c6575i, float f11) {
        c6575i.valueCase_ = 2;
        c6575i.value_ = Float.valueOf(f11);
    }

    /* JADX INFO: renamed from: s */
    public static void m14630s(C6575i c6575i, int i11) {
        c6575i.valueCase_ = 3;
        c6575i.value_ = Integer.valueOf(i11);
    }

    /* JADX INFO: renamed from: v */
    public static C6575i m14631v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final String m14632A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: B */
    public final C6572f m14633B() {
        return this.valueCase_ == 6 ? (C6572f) this.value_ : C6572f.m14619m();
    }

    /* JADX INFO: renamed from: C */
    public final EnumC6574h m14634C() {
        switch (this.valueCase_) {
            case 0:
                return EnumC6574h.VALUE_NOT_SET;
            case 1:
                return EnumC6574h.BOOLEAN;
            case 2:
                return EnumC6574h.FLOAT;
            case 3:
                return EnumC6574h.INTEGER;
            case 4:
                return EnumC6574h.LONG;
            case 5:
                return EnumC6574h.STRING;
            case 6:
                return EnumC6574h.STRING_SET;
            case 7:
                return EnumC6574h.DOUBLE;
            case 8:
                return EnumC6574h.BYTES;
            default:
                return null;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0341a0
    /* JADX INFO: renamed from: c */
    public final Object mo892c(EnumC0416z enumC0416z) {
        InterfaceC0411x0 c0413y;
        switch (AbstractC6567a.f28745a[enumC0416z.ordinal()]) {
            case 1:
                return new C6575i();
            case 2:
                return new C6573g(DEFAULT_INSTANCE);
            case 3:
                return new C0349c1(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C6572f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0411x0 interfaceC0411x0 = PARSER;
                if (interfaceC0411x0 != null) {
                    return interfaceC0411x0;
                }
                synchronized (C6575i.class) {
                    try {
                        c0413y = PARSER;
                        if (c0413y == null) {
                            c0413y = new C0413y();
                            PARSER = c0413y;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return c0413y;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m14635t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final C0356f m14636u() {
        return this.valueCase_ == 8 ? (C0356f) this.value_ : C0356f.f1633c;
    }

    /* JADX INFO: renamed from: w */
    public final double m14637w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final float m14638x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public final int m14639y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final long m14640z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
