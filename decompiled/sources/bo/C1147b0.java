package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1147b0 extends AbstractC3455h0 {
    private static final C1147b0 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 2;
    public static final int NODE_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private AbstractC3458i keyId_;
    private AbstractC3458i nodeId_;

    static {
        C1147b0 c1147b0 = new C1147b0();
        DEFAULT_INSTANCE = c1147b0;
        AbstractC3455h0.m10574q(C1147b0.class, c1147b0);
    }

    public C1147b0() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.nodeId_ = c3454h;
        this.keyId_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m2800s(C1147b0 c1147b0, C3454h c3454h) {
        c1147b0.getClass();
        c1147b0.nodeId_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m2801t(C1147b0 c1147b0, C3454h c3454h) {
        c1147b0.getClass();
        c1147b0.keyId_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static C1145a0 m2802u() {
        return (C1145a0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1183z.f5039a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1147b0();
            case 2:
                return new C1145a0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\n", new Object[]{"nodeId_", "keyId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1147b0.class) {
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
