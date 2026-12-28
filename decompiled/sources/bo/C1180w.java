package bo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import p176go.C5146b;

/* JADX INFO: renamed from: bo.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C1180w extends AbstractC3455h0 {
    public static final int ATTESTATIONS_FIELD_NUMBER = 1;
    private static final C1180w DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private InterfaceC3483o0 attestations_ = C3472l1.f19239e;

    static {
        C1180w c1180w = new C1180w();
        DEFAULT_INSTANCE = c1180w;
        AbstractC3455h0.m10574q(C1180w.class, c1180w);
    }

    /* JADX INFO: renamed from: t */
    public static C1180w m2857t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1179v.f5037a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1180w();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"attestations_", C5146b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1180w.class) {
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
    public final InterfaceC3483o0 m2858s() {
        return this.attestations_;
    }
}
