package p266ko;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ko.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6388f extends AbstractC3455h0 {
    private static final C6388f DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;

    static {
        C6388f c6388f = new C6388f();
        DEFAULT_INSTANCE = c6388f;
        AbstractC3455h0.m10574q(C6388f.class, c6388f);
    }

    /* JADX INFO: renamed from: s */
    public static C6387e m14246s() {
        return (C6387e) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6386d.f28128a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6388f();
            case 2:
                return new C6387e(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6388f.class) {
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
