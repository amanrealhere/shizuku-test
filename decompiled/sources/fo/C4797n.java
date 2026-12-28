package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4797n extends AbstractC3455h0 {
    private static final C4797n DEFAULT_INSTANCE;
    public static final int DETAIL_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int URL_FIELD_NUMBER = 1;
    private String url_ = "";
    private String detail_ = "";

    static {
        C4797n c4797n = new C4797n();
        DEFAULT_INSTANCE = c4797n;
        AbstractC3455h0.m10574q(C4797n.class, c4797n);
    }

    /* JADX INFO: renamed from: s */
    public static void m12251s(C4797n c4797n, String str) {
        c4797n.getClass();
        c4797n.url_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12252t(C4797n c4797n) {
        c4797n.getClass();
        c4797n.detail_ = "high";
    }

    /* JADX INFO: renamed from: u */
    public static C4794m m12253u() {
        return (C4794m) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4797n();
            case 2:
                return new C4794m(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"url_", "detail_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4797n.class) {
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
