package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0694b0 extends AbstractC3455h0 {
    public static final int ATTESTATION_OBJECT_CREATED_AT_FIELD_NUMBER = 2;
    public static final int ATTESTATION_OBJECT_FIELD_NUMBER = 1;
    private static final C0694b0 DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private C3520y1 attestationObjectCreatedAt_;
    private AbstractC3458i attestationObject_ = AbstractC3458i.f19210b;
    private int bitField0_;

    static {
        C0694b0 c0694b0 = new C0694b0();
        DEFAULT_INSTANCE = c0694b0;
        AbstractC3455h0.m10574q(C0694b0.class, c0694b0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0692a0.f3491a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0694b0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002ဉ\u0000", new Object[]{"bitField0_", "attestationObject_", "attestationObjectCreatedAt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0694b0.class) {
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
