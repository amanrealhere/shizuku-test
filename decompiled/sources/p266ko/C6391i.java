package p266ko;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ko.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6391i extends AbstractC3455h0 {
    public static final int AUTH_FIELD_NUMBER = 1;
    private static final C6391i DEFAULT_INSTANCE;
    public static final int END_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    private int typeCase_ = 0;
    private Object type_;

    static {
        C6391i c6391i = new C6391i();
        DEFAULT_INSTANCE = c6391i;
        AbstractC3455h0.m10574q(C6391i.class, c6391i);
    }

    /* JADX INFO: renamed from: s */
    public static void m14247s(C6391i c6391i, C6385c c6385c) {
        c6391i.getClass();
        c6391i.type_ = c6385c;
        c6391i.typeCase_ = 1;
    }

    /* JADX INFO: renamed from: t */
    public static void m14248t(C6391i c6391i, C3454h c3454h) {
        c6391i.getClass();
        c6391i.typeCase_ = 2;
        c6391i.type_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m14249u(C6391i c6391i, C6388f c6388f) {
        c6391i.getClass();
        c6391i.type_ = c6388f;
        c6391i.typeCase_ = 3;
    }

    /* JADX INFO: renamed from: v */
    public static C6390h m14250v() {
        return (C6390h) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6389g.f28129a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6391i();
            case 2:
                return new C6390h(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002=\u0000\u0003<\u0000", new Object[]{"type_", "typeCase_", C6385c.class, C6388f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6391i.class) {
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
