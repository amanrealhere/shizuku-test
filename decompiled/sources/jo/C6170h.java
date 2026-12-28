package jo;

import ao.C0701g;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: jo.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6170h extends AbstractC3455h0 {
    public static final int CHALLENGE_FIELD_NUMBER = 1;
    private static final C6170h DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private C0701g challenge_;

    static {
        C6170h c6170h = new C6170h();
        DEFAULT_INSTANCE = c6170h;
        AbstractC3455h0.m10574q(C6170h.class, c6170h);
    }

    /* JADX INFO: renamed from: t */
    public static C6170h m13963t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6169g.f27491a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6170h();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "challenge_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6170h.class) {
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
    public final C0701g m13964s() {
        C0701g c0701g = this.challenge_;
        return c0701g == null ? C0701g.m2171u() : c0701g;
    }
}
