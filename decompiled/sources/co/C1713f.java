package co;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: co.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1713f extends AbstractC3455h0 {
    public static final int BLIND_FPT_SIGNATURE_FIELD_NUMBER = 1;
    private static final C1713f DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private AbstractC3458i blindFptSignature_ = AbstractC3458i.f19210b;

    static {
        C1713f c1713f = new C1713f();
        DEFAULT_INSTANCE = c1713f;
        AbstractC3455h0.m10574q(C1713f.class, c1713f);
    }

    /* JADX INFO: renamed from: t */
    public static C1713f m3550t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1712e.f6752a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1713f();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"blindFptSignature_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1713f.class) {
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
    public final AbstractC3458i m3551s() {
        return this.blindFptSignature_;
    }
}
