package com.sec.spac.shaded.google.protobuf;

import java.util.Objects;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3516x0 extends AbstractC3455h0 {
    private static final C3516x0 DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private InterfaceC3483o0 values_ = C3472l1.f19239e;

    static {
        C3516x0 c3516x0 = new C3516x0();
        DEFAULT_INSTANCE = c3516x0;
        AbstractC3455h0.m10574q(C3516x0.class, c3516x0);
    }

    /* JADX INFO: renamed from: s */
    public static void m10749s(C3516x0 c3516x0, C3481n2 c3481n2) {
        c3516x0.getClass();
        Objects.requireNonNull(c3481n2);
        InterfaceC3483o0 interfaceC3483o0 = c3516x0.values_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c3516x0.values_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        c3516x0.values_.add(c3481n2);
    }

    /* JADX INFO: renamed from: t */
    public static C3516x0 m10750t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static C3513w0 m10751v() {
        return (C3513w0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC3510v0.f19279a[enumC3451g0.ordinal()]) {
            case 1:
                return new C3516x0();
            case 2:
                return new C3513w0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", C3481n2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C3516x0.class) {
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

    /* JADX INFO: renamed from: u */
    public final InterfaceC3483o0 m10752u() {
        return this.values_;
    }
}
