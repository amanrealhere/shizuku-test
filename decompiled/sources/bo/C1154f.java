package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1154f extends AbstractC3455h0 {
    private static final C1154f DEFAULT_INSTANCE;
    public static final int ENCRYPTED_PAYLOAD_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 2;
    public static final int NODE_ID_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER;
    private AbstractC3458i encryptedPayload_;
    private AbstractC3458i keyId_;
    private AbstractC3458i nodeId_;

    static {
        C1154f c1154f = new C1154f();
        DEFAULT_INSTANCE = c1154f;
        AbstractC3455h0.m10574q(C1154f.class, c1154f);
    }

    public C1154f() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.encryptedPayload_ = c3454h;
        this.keyId_ = c3454h;
        this.nodeId_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m2814s(C1154f c1154f, C3454h c3454h) {
        c1154f.getClass();
        c1154f.encryptedPayload_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m2815t(C1154f c1154f, C3454h c3454h) {
        c1154f.getClass();
        c1154f.keyId_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m2816u(C1154f c1154f, C3454h c3454h) {
        c1154f.getClass();
        c1154f.nodeId_ = c3454h;
    }

    /* JADX INFO: renamed from: x */
    public static C1152e m2817x() {
        return (C1152e) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1150d.f5026a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1154f();
            case 2:
                return new C1152e(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n", new Object[]{"encryptedPayload_", "keyId_", "nodeId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1154f.class) {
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
    public final AbstractC3458i m2818v() {
        return this.keyId_;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC3458i m2819w() {
        return this.nodeId_;
    }
}
