package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C1166l extends AbstractC3455h0 {
    public static final int DECRYPTION_KEY_FIELD_NUMBER = 4;
    private static final C1166l DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REQUEST_CHUNK_FIELD_NUMBER = 2;
    public static final int SETUP_REQUEST_FIELD_NUMBER = 1;
    public static final int TERMINATE_FIELD_NUMBER = 3;
    private int typeCase_ = 0;
    private Object type_;

    static {
        C1166l c1166l = new C1166l();
        DEFAULT_INSTANCE = c1166l;
        AbstractC3455h0.m10574q(C1166l.class, c1166l);
    }

    /* JADX INFO: renamed from: s */
    public static void m2830s(C1166l c1166l, C1154f c1154f) {
        c1166l.getClass();
        c1166l.type_ = c1154f;
        c1166l.typeCase_ = 4;
    }

    /* JADX INFO: renamed from: t */
    public static void m2831t(C1166l c1166l, C1151d0 c1151d0) {
        c1166l.getClass();
        c1151d0.getClass();
        c1166l.type_ = c1151d0;
        c1166l.typeCase_ = 1;
    }

    /* JADX INFO: renamed from: u */
    public static void m2832u(C1166l c1166l, C1148c c1148c) {
        c1166l.getClass();
        c1148c.getClass();
        c1166l.type_ = c1148c;
        c1166l.typeCase_ = 2;
    }

    /* JADX INFO: renamed from: v */
    public static C1166l m2833v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: w */
    public static C1164k m2834w() {
        return (C1164k) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1162j.f5032a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1166l();
            case 2:
                return new C1164k(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"type_", "typeCase_", C1151d0.class, C1148c.class, C1161i0.class, C1154f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1166l.class) {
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
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
