package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4817t1 extends AbstractC3455h0 {
    public static final int CHAT_COMPLETION_FIELD_NUMBER = 2;
    private static final C4817t1 DEFAULT_INSTANCE;
    public static final int HEADERS_FIELD_NUMBER = 1;
    public static final int IMAGE_EDIT_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private C4769d1 headers_;
    private int payloadCase_ = 0;
    private Object payload_;

    static {
        C4817t1 c4817t1 = new C4817t1();
        DEFAULT_INSTANCE = c4817t1;
        AbstractC3455h0.m10574q(C4817t1.class, c4817t1);
    }

    /* JADX INFO: renamed from: s */
    public static void m12268s(C4817t1 c4817t1, C4830z c4830z) {
        c4817t1.getClass();
        c4817t1.payload_ = c4830z;
        c4817t1.payloadCase_ = 2;
    }

    /* JADX INFO: renamed from: t */
    public static C4814s1 m12269t() {
        return (C4814s1) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4811r1.f23170a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4817t1();
            case 2:
                return new C4814s1(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"payload_", "payloadCase_", "bitField0_", "headers_", C4830z.class, C4784i1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4817t1.class) {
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
