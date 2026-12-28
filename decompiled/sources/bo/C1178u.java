package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C1178u extends AbstractC3455h0 {
    public static final int ATTESTATION_COUNT_FIELD_NUMBER = 2;
    private static final C1178u DEFAULT_INSTANCE;
    public static final int MODEL_NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private int attestationCount_;
    private String modelName_ = "";

    static {
        C1178u c1178u = new C1178u();
        DEFAULT_INSTANCE = c1178u;
        AbstractC3455h0.m10574q(C1178u.class, c1178u);
    }

    /* JADX INFO: renamed from: s */
    public static void m2853s(C1178u c1178u, String str) {
        c1178u.getClass();
        str.getClass();
        c1178u.modelName_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2854t(C1178u c1178u, int i11) {
        c1178u.attestationCount_ = i11;
    }

    /* JADX INFO: renamed from: u */
    public static C1178u m2855u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static C1177t m2856v() {
        return (C1177t) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1176s.f5036a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1178u();
            case 2:
                return new C1177t(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u000b", new Object[]{"modelName_", "attestationCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1178u.class) {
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
