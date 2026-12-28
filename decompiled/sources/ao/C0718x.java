package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: ao.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C0718x extends AbstractC3455h0 {
    public static final int CERTIFICATE_CHAIN_FIELD_NUMBER = 1;
    public static final int CERTIFICATE_CREATED_AT_FIELD_NUMBER = 2;
    private static final C0718x DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private InterfaceC3483o0 certificateChain_ = C3472l1.f19239e;
    private C3520y1 certificateCreatedAt_;

    static {
        C0718x c0718x = new C0718x();
        DEFAULT_INSTANCE = c0718x;
        AbstractC3455h0.m10574q(C0718x.class, c0718x);
    }

    /* JADX INFO: renamed from: s */
    public static void m2204s(C0718x c0718x, Iterable iterable) {
        InterfaceC3483o0 interfaceC3483o0 = c0718x.certificateChain_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c0718x.certificateChain_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        AbstractC3426a.m10431a(iterable, c0718x.certificateChain_);
    }

    /* JADX INFO: renamed from: t */
    public static void m2205t(C0718x c0718x, C3520y1 c3520y1) {
        c0718x.getClass();
        c0718x.certificateCreatedAt_ = c3520y1;
        c0718x.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static C0717w m2206u() {
        return (C0717w) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0716v.f3499a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0718x();
            case 2:
                return new C0717w(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001c\u0002ဉ\u0000", new Object[]{"bitField0_", "certificateChain_", "certificateCreatedAt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0718x.class) {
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
