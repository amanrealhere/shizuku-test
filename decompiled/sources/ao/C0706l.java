package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C0706l extends AbstractC3455h0 {
    private static final C0706l DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 1;
    public static final int ERRORMESSAGE_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private String errorCode_ = "";
    private String errorMessage_ = "";

    static {
        C0706l c0706l = new C0706l();
        DEFAULT_INSTANCE = c0706l;
        AbstractC3455h0.m10574q(C0706l.class, c0706l);
    }

    /* JADX INFO: renamed from: s */
    public static C0706l m2181s() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static C0706l m2182v(byte[] bArr) {
        return (C0706l) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0705k.f3495a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0706l();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"errorCode_", "errorMessage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0706l.class) {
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
    public final String m2183t() {
        return this.errorCode_;
    }

    /* JADX INFO: renamed from: u */
    public final String m2184u() {
        return this.errorMessage_;
    }
}
