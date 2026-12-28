package io;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3502t;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: io.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5692e extends AbstractC3455h0 {
    private static final C5692e DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int POLLING_INTERVAL_FIELD_NUMBER = 2;
    public static final int REVOCATION_LIST_FIELD_NUMBER = 4;
    public static final int SERVICE_ENDPOINT_FIELD_NUMBER = 1;
    public static final int TOKEN_LIFETIME_POLICY_FIELD_NUMBER = 3;
    private int bitField0_;
    private C3502t pollingInterval_;
    private C5710i revocationList_;
    private C5712k serviceEndpoint_;
    private C5820m tokenLifetimePolicy_;

    static {
        C5692e c5692e = new C5692e();
        DEFAULT_INSTANCE = c5692e;
        AbstractC3455h0.m10574q(C5692e.class, c5692e);
    }

    /* JADX INFO: renamed from: s */
    public static C5692e m13207s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5691d.f25842a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5692e();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "serviceEndpoint_", "pollingInterval_", "tokenLifetimePolicy_", "revocationList_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5692e.class) {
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
    public final C3502t m13208t() {
        C3502t c3502t = this.pollingInterval_;
        return c3502t == null ? C3502t.m10740s() : c3502t;
    }

    /* JADX INFO: renamed from: u */
    public final C5710i m13209u() {
        C5710i c5710i = this.revocationList_;
        return c5710i == null ? C5710i.m13253s() : c5710i;
    }

    /* JADX INFO: renamed from: v */
    public final C5712k m13210v() {
        C5712k c5712k = this.serviceEndpoint_;
        return c5712k == null ? C5712k.m13257t() : c5712k;
    }

    /* JADX INFO: renamed from: w */
    public final C5820m m13211w() {
        C5820m c5820m = this.tokenLifetimePolicy_;
        return c5820m == null ? C5820m.m13381s() : c5820m;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m13212x() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m13213y() {
        return (this.bitField0_ & 8) != 0;
    }
}
