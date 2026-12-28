package jo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: jo.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6177o extends AbstractC3455h0 {
    public static final int BLIND_SIGNATURE_FIELD_NUMBER = 2;
    private static final C6177o DEFAULT_INSTANCE;
    public static final int MESSAGE_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private String messageId_ = "";
    private AbstractC3458i blindSignature_ = AbstractC3458i.f19210b;

    static {
        C6177o c6177o = new C6177o();
        DEFAULT_INSTANCE = c6177o;
        AbstractC3455h0.m10574q(C6177o.class, c6177o);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6176n.f27494a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6177o();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"messageId_", "blindSignature_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6177o.class) {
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
    public final AbstractC3458i m13981s() {
        return this.blindSignature_;
    }

    /* JADX INFO: renamed from: t */
    public final String m13982t() {
        return this.messageId_;
    }
}
