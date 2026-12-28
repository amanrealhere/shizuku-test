package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3462j;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import com.sec.spac.shaded.google.protobuf.C3512w;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C0715u extends AbstractC3455h0 {
    public static final int APP_ID_FIELD_NUMBER = 3;
    private static final C0715u DEFAULT_INSTANCE;
    public static final int EXPIRES_AT_SECONDS_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TOKEN_VALIDATION_POLICY_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private C3520y1 expiresAtSeconds_;
    private String tokenValidationPolicyId_ = "";
    private String appId_ = "";

    static {
        C0715u c0715u = new C0715u();
        DEFAULT_INSTANCE = c0715u;
        AbstractC3455h0.m10574q(C0715u.class, c0715u);
    }

    /* JADX INFO: renamed from: s */
    public static void m2196s(C0715u c0715u, String str) {
        c0715u.getClass();
        str.getClass();
        c0715u.tokenValidationPolicyId_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2197t(C0715u c0715u, C3520y1 c3520y1) {
        c0715u.getClass();
        c3520y1.getClass();
        c0715u.expiresAtSeconds_ = c3520y1;
        c0715u.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static void m2198u(C0715u c0715u, String str) {
        c0715u.getClass();
        str.getClass();
        c0715u.appId_ = str;
    }

    /* JADX INFO: renamed from: y */
    public static C0714t m2199y() {
        return (C0714t) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: z */
    public static C0715u m2200z(AbstractC3458i abstractC3458i) throws C3499s0 {
        C0715u c0715u = DEFAULT_INSTANCE;
        C3512w c3512wM10748a = C3512w.m10748a();
        C3462j c3462jMo10527r = abstractC3458i.mo10527r();
        AbstractC3455h0 abstractC3455h0M10572o = AbstractC3455h0.m10572o(c0715u, c3462jMo10527r, c3512wM10748a);
        c3462jMo10527r.mo10600a(0);
        AbstractC3455h0.m10567e(abstractC3455h0M10572o);
        AbstractC3455h0.m10567e(abstractC3455h0M10572o);
        return (C0715u) abstractC3455h0M10572o;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0713s.f3498a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0715u();
            case 2:
                return new C0714t(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003Ȉ", new Object[]{"bitField0_", "tokenValidationPolicyId_", "expiresAtSeconds_", "appId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0715u.class) {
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

    /* JADX INFO: renamed from: v */
    public final String m2201v() {
        return this.appId_;
    }

    /* JADX INFO: renamed from: w */
    public final C3520y1 m2202w() {
        C3520y1 c3520y1 = this.expiresAtSeconds_;
        return c3520y1 == null ? C3520y1.m10760u() : c3520y1;
    }

    /* JADX INFO: renamed from: x */
    public final String m2203x() {
        return this.tokenValidationPolicyId_;
    }
}
