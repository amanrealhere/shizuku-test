package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: bo.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1171n0 extends AbstractC3455h0 {
    private static final C1171n0 DEFAULT_INSTANCE;
    public static final int MODEL_NAME_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PIPELINE_FIELD_NUMBER = 2;
    public static final int USE_CASE_FIELD_NUMBER = 4;
    private int bitField0_;
    private String modelName_ = "";
    private String pipeline_ = "";
    private InterfaceC3483o0 params_ = C3472l1.f19239e;
    private String useCase_ = "";

    static {
        C1171n0 c1171n0 = new C1171n0();
        DEFAULT_INSTANCE = c1171n0;
        AbstractC3455h0.m10574q(C1171n0.class, c1171n0);
    }

    /* JADX INFO: renamed from: s */
    public static void m2838s(C1171n0 c1171n0, String str) {
        c1171n0.getClass();
        str.getClass();
        c1171n0.modelName_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2839t(C1171n0 c1171n0, String str) {
        c1171n0.getClass();
        c1171n0.bitField0_ |= 1;
        c1171n0.pipeline_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m2840u(C1171n0 c1171n0, C1169m0 c1169m0) {
        c1171n0.getClass();
        InterfaceC3483o0 interfaceC3483o0 = c1171n0.params_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c1171n0.params_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        c1171n0.params_.add(c1169m0);
    }

    /* JADX INFO: renamed from: v */
    public static C1165k0 m2841v() {
        return (C1165k0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1163j0.f5033a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1171n0();
            case 2:
                return new C1165k0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ለ\u0000\u0003\u001b\u0004ለ\u0001", new Object[]{"bitField0_", "modelName_", "pipeline_", "params_", C1169m0.class, "useCase_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1171n0.class) {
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
