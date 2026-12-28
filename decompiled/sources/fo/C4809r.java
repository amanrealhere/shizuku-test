package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4809r extends AbstractC3455h0 {
    private static final C4809r DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    private String text_ = "";

    static {
        C4809r c4809r = new C4809r();
        DEFAULT_INSTANCE = c4809r;
        AbstractC3455h0.m10574q(C4809r.class, c4809r);
    }

    /* JADX INFO: renamed from: s */
    public static void m12262s(C4809r c4809r, String str) {
        c4809r.getClass();
        c4809r.text_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static C4806q m12263t() {
        return (C4806q) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4809r();
            case 2:
                return new C4806q(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"text_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4809r.class) {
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
