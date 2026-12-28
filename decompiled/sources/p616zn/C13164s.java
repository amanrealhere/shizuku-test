package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: zn.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C13164s extends AbstractC3455h0 {
    private static final C13164s DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int QUOTE_FIELD_NUMBER = 1;
    private AbstractC3458i quote_ = AbstractC3458i.f19210b;

    static {
        C13164s c13164s = new C13164s();
        DEFAULT_INSTANCE = c13164s;
        AbstractC3455h0.m10574q(C13164s.class, c13164s);
    }

    /* JADX INFO: renamed from: s */
    public static C13164s m22646s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13163r.f48380a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13164s();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"quote_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13164s.class) {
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
    public final AbstractC3458i m22647t() {
        return this.quote_;
    }
}
