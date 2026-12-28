package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ho.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5433c extends AbstractC3455h0 {
    private static final C5433c DEFAULT_INSTANCE;
    public static final int KEY_CONFIG_FIELD_NUMBER = 1;
    public static final int ORIGIN_PRE_ENCRYPTED_REQUEST_CHUNK_FIELD_NUMBER = 4;
    public static final int ORIGIN_REQUEST_CHUNK_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REQUEST_HEADER_FIELD_NUMBER = 2;
    private int messageTypeCase_ = 0;
    private Object messageType_;

    static {
        C5433c c5433c = new C5433c();
        DEFAULT_INSTANCE = c5433c;
        AbstractC3455h0.m10574q(C5433c.class, c5433c);
    }

    /* JADX INFO: renamed from: s */
    public static void m12963s(C5433c c5433c, C5439i c5439i) {
        c5433c.getClass();
        c5433c.messageType_ = c5439i;
        c5433c.messageTypeCase_ = 1;
    }

    /* JADX INFO: renamed from: t */
    public static void m12964t(C5433c c5433c, AbstractC3458i abstractC3458i) {
        c5433c.getClass();
        abstractC3458i.getClass();
        c5433c.messageTypeCase_ = 2;
        c5433c.messageType_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: u */
    public static void m12965u(C5433c c5433c, AbstractC3458i abstractC3458i) {
        c5433c.getClass();
        abstractC3458i.getClass();
        c5433c.messageTypeCase_ = 3;
        c5433c.messageType_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: v */
    public static void m12966v(C5433c c5433c, AbstractC3458i abstractC3458i) {
        c5433c.getClass();
        abstractC3458i.getClass();
        c5433c.messageTypeCase_ = 4;
        c5433c.messageType_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: w */
    public static C5433c m12967w() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static C5432b m12968x() {
        return (C5432b) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5431a.f25147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5433c();
            case 2:
                return new C5432b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002=\u0000\u0003=\u0000\u0004=\u0000", new Object[]{"messageType_", "messageTypeCase_", C5439i.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5433c.class) {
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
