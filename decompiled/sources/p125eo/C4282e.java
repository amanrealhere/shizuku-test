package p125eo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: eo.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4282e extends AbstractC3455h0 {
    public static final int BLIND_LTT_SIGNATURE_FIELD_NUMBER = 1;
    private static final C4282e DEFAULT_INSTANCE;
    public static final int OHTTP_RELAY_AUTH_SECRET_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private AbstractC3458i blindLttSignature_ = AbstractC3458i.f19210b;
    private C4285h ohttpRelayAuthSecret_;

    static {
        C4282e c4282e = new C4282e();
        DEFAULT_INSTANCE = c4282e;
        AbstractC3455h0.m10574q(C4282e.class, c4282e);
    }

    /* JADX INFO: renamed from: t */
    public static C4282e m11746t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4281d.f21539a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4282e();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002ဉ\u0000", new Object[]{"bitField0_", "blindLttSignature_", "ohttpRelayAuthSecret_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4282e.class) {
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
    public final AbstractC3458i m11747s() {
        return this.blindLttSignature_;
    }

    /* JADX INFO: renamed from: u */
    public final C4285h m11748u() {
        C4285h c4285h = this.ohttpRelayAuthSecret_;
        return c4285h == null ? C4285h.m11753s() : c4285h;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11749v() {
        return (this.bitField0_ & 1) != 0;
    }
}
