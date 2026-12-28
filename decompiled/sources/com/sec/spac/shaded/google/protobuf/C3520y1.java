package com.sec.spac.shaded.google.protobuf;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.y1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3520y1 extends AbstractC3455h0 {
    private static final C3520y1 DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static {
        C3520y1 c3520y1 = new C3520y1();
        DEFAULT_INSTANCE = c3520y1;
        AbstractC3455h0.m10574q(C3520y1.class, c3520y1);
    }

    /* JADX INFO: renamed from: s */
    public static void m10758s(C3520y1 c3520y1, long j11) {
        c3520y1.seconds_ = j11;
    }

    /* JADX INFO: renamed from: t */
    public static void m10759t(C3520y1 c3520y1, int i11) {
        c3520y1.nanos_ = i11;
    }

    /* JADX INFO: renamed from: u */
    public static C3520y1 m10760u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static C3517x1 m10761x() {
        return (C3517x1) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: y */
    public static C3520y1 m10762y(byte[] bArr) {
        return (C3520y1) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC3514w1.f19282a[enumC3451g0.ordinal()]) {
            case 1:
                return new C3520y1();
            case 2:
                return new C3517x1(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C3520y1.class) {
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
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m10763v() {
        return this.nanos_;
    }

    /* JADX INFO: renamed from: w */
    public final long m10764w() {
        return this.seconds_;
    }
}
