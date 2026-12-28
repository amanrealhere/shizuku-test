package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4823v1 extends AbstractC3455h0 {
    public static final int CHAT_COMPLETION_CHUNK_FIELD_NUMBER = 2;
    private static final C4823v1 DEFAULT_INSTANCE;
    public static final int HEADERS_FIELD_NUMBER = 1;
    public static final int IMAGE_EDIT_CHUNK_FIELD_NUMBER = 5;
    public static final int IS_FINAL_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private C4769d1 headers_;
    private boolean isFinal_;
    private int payloadCase_ = 0;
    private Object payload_;

    static {
        C4823v1 c4823v1 = new C4823v1();
        DEFAULT_INSTANCE = c4823v1;
        AbstractC3455h0.m10574q(C4823v1.class, c4823v1);
    }

    /* JADX INFO: renamed from: t */
    public static C4823v1 m12281t(byte[] bArr) {
        return (C4823v1) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4820u1.f23173a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4823v1();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003\u0007\u0005<\u0000", new Object[]{"payload_", "payloadCase_", "bitField0_", "headers_", C4831z0.class, "isFinal_", C4808q1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4823v1.class) {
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

    /* JADX INFO: renamed from: s */
    public final C4831z0 m12282s() {
        return this.payloadCase_ == 2 ? (C4831z0) this.payload_ : C4831z0.m12306u();
    }
}
