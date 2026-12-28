package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0701g extends AbstractC3455h0 {
    public static final int CHALLENGE_FIELD_NUMBER = 1;
    public static final int CHALLENGE_KEY_ID_FIELD_NUMBER = 3;
    private static final C0701g DEFAULT_INSTANCE;
    public static final int FRAUD_NONCE_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private AbstractC3458i challengeKeyId_;
    private AbstractC3458i challenge_;
    private AbstractC3458i fraudNonce_;

    static {
        C0701g c0701g = new C0701g();
        DEFAULT_INSTANCE = c0701g;
        AbstractC3455h0.m10574q(C0701g.class, c0701g);
    }

    public C0701g() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.challenge_ = c3454h;
        this.fraudNonce_ = c3454h;
        this.challengeKeyId_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static C0701g m2171u() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0699e.f3493a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0701g();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002ည\u0000\u0003\n", new Object[]{"bitField0_", "challenge_", "fraudNonce_", "challengeKeyId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0701g.class) {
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
    public final AbstractC3458i m2172s() {
        return this.challenge_;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC3458i m2173t() {
        return this.challengeKeyId_;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3458i m2174v() {
        return this.fraudNonce_;
    }
}
