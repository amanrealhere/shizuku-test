package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C0709o extends AbstractC3455h0 {
    private static final C0709o DEFAULT_INSTANCE;
    public static final int IDP_TYPE_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SAK_CREDENTIAL_FIELD_NUMBER = 3;
    public static final int SAMSUNG_ACCOUNT_CREDENTIAL_FIELD_NUMBER = 2;
    public static final int TIZEN_ATTESTATION_CREDENTIAL_FIELD_NUMBER = 4;
    private Object account_;
    private Object deviceAttestation_;
    private int idpType_;
    private int accountCase_ = 0;
    private int deviceAttestationCase_ = 0;

    static {
        C0709o c0709o = new C0709o();
        DEFAULT_INSTANCE = c0709o;
        AbstractC3455h0.m10574q(C0709o.class, c0709o);
    }

    /* JADX INFO: renamed from: s */
    public static void m2185s(C0709o c0709o, EnumC0710p enumC0710p) {
        c0709o.getClass();
        c0709o.idpType_ = enumC0710p.mo2163a();
    }

    /* JADX INFO: renamed from: t */
    public static void m2186t(C0709o c0709o, C0718x c0718x) {
        c0709o.getClass();
        c0709o.deviceAttestation_ = c0718x;
        c0709o.deviceAttestationCase_ = 3;
    }

    /* JADX INFO: renamed from: u */
    public static C0708n m2187u() {
        return (C0708n) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0707m.f3496a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0709o();
            case 2:
                return new C0708n(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0002\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002<\u0000\u0003<\u0001\u0004<\u0001", new Object[]{"account_", "accountCase_", "deviceAttestation_", "deviceAttestationCase_", "idpType_", C0720z.class, C0718x.class, C0694b0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0709o.class) {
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
