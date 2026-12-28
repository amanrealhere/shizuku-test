package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1148c extends AbstractC3455h0 {
    private static final C1148c DEFAULT_INSTANCE;
    public static final int ENCRYPTED_PAYLOAD_FIELD_NUMBER = 1;
    public static final int IS_FINAL_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private AbstractC3458i encryptedPayload_ = AbstractC3458i.f19210b;
    private boolean isFinal_;

    static {
        C1148c c1148c = new C1148c();
        DEFAULT_INSTANCE = c1148c;
        AbstractC3455h0.m10574q(C1148c.class, c1148c);
    }

    /* JADX INFO: renamed from: s */
    public static void m2803s(C1148c c1148c, C3454h c3454h) {
        c1148c.getClass();
        c1148c.encryptedPayload_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m2804t(C1148c c1148c, boolean z9) {
        c1148c.isFinal_ = z9;
    }

    /* JADX INFO: renamed from: u */
    public static C1148c m2805u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static C1146b m2806x() {
        return (C1146b) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1144a.f5025a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1148c();
            case 2:
                return new C1146b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0007", new Object[]{"encryptedPayload_", "isFinal_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1148c.class) {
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
    public final AbstractC3458i m2807v() {
        return this.encryptedPayload_;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m2808w() {
        return this.isFinal_;
    }
}
