package io;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: io.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5822o extends AbstractC3455h0 {
    private static final C5822o DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int RENEWAL_WINDOW_END_BEFORE_EXPIRY_SECONDS_FIELD_NUMBER = 5;
    public static final int RENEWAL_WINDOW_START_BEFORE_EXPIRY_SECONDS_FIELD_NUMBER = 4;
    public static final int TOKEN_VALIDATION_POLICY_ID_FIELD_NUMBER = 1;
    public static final int VALIDITY_SECONDS_FIELD_NUMBER = 2;
    public static final int WINDOW_SIZE_SECONDS_FIELD_NUMBER = 3;
    private long renewalWindowEndBeforeExpirySeconds_;
    private long renewalWindowStartBeforeExpirySeconds_;
    private String tokenValidationPolicyId_ = "";
    private long validitySeconds_;
    private long windowSizeSeconds_;

    static {
        C5822o c5822o = new C5822o();
        DEFAULT_INSTANCE = c5822o;
        AbstractC3455h0.m10574q(C5822o.class, c5822o);
    }

    /* JADX INFO: renamed from: s */
    public static C5822o m13386s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5821n.f26327a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5822o();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0002\u0005\u0002", new Object[]{"tokenValidationPolicyId_", "validitySeconds_", "windowSizeSeconds_", "renewalWindowStartBeforeExpirySeconds_", "renewalWindowEndBeforeExpirySeconds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5822o.class) {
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

    /* JADX INFO: renamed from: t */
    public final long m13387t() {
        return this.renewalWindowEndBeforeExpirySeconds_;
    }

    /* JADX INFO: renamed from: u */
    public final long m13388u() {
        return this.renewalWindowStartBeforeExpirySeconds_;
    }

    /* JADX INFO: renamed from: v */
    public final String m13389v() {
        return this.tokenValidationPolicyId_;
    }

    /* JADX INFO: renamed from: w */
    public final long m13390w() {
        return this.validitySeconds_;
    }

    /* JADX INFO: renamed from: x */
    public final long m13391x() {
        return this.windowSizeSeconds_;
    }
}
