package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.ArrayList;

/* JADX INFO: renamed from: bo.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1151d0 extends AbstractC3455h0 {
    public static final int ATTESTATION_MAPPINGS_FIELD_NUMBER = 2;
    private static final C1151d0 DEFAULT_INSTANCE;
    public static final int ENCRYPTED_REQUEST_OHTTP_CONTEXT_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PREFERRED_NODE_ID_FIELD_NUMBER = 4;
    private int bitField0_;
    private int encryptedRequestOhttpContext_;
    private C1175r params_;
    private InterfaceC3483o0 attestationMappings_ = C3472l1.f19239e;
    private AbstractC3458i preferredNodeId_ = AbstractC3458i.f19210b;

    static {
        C1151d0 c1151d0 = new C1151d0();
        DEFAULT_INSTANCE = c1151d0;
        AbstractC3455h0.m10574q(C1151d0.class, c1151d0);
    }

    /* JADX INFO: renamed from: s */
    public static void m2809s(C1151d0 c1151d0, ArrayList arrayList) {
        InterfaceC3483o0 interfaceC3483o0 = c1151d0.attestationMappings_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c1151d0.attestationMappings_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        AbstractC3426a.m10431a(arrayList, c1151d0.attestationMappings_);
    }

    /* JADX INFO: renamed from: t */
    public static void m2810t(C1151d0 c1151d0, C1175r c1175r) {
        c1151d0.getClass();
        c1151d0.params_ = c1175r;
        c1151d0.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static C1149c0 m2811w() {
        return (C1149c0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1183z.f5039a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1151d0();
            case 2:
                return new C1149c0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u001b\u0003ဉ\u0000\u0004ည\u0001", new Object[]{"bitField0_", "encryptedRequestOhttpContext_", "attestationMappings_", C1147b0.class, "params_", "preferredNodeId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1151d0.class) {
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

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m2812u() {
        return this.preferredNodeId_;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2813v() {
        return (this.bitField0_ & 2) != 0;
    }
}
