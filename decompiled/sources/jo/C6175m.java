package jo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import fo.C4813s0;

/* JADX INFO: renamed from: jo.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6175m extends AbstractC3455h0 {
    private static final C6175m DEFAULT_INSTANCE;
    public static final int OTT_BLINDED_SIGNATURES_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TOTAL_ISSUED_FIELD_NUMBER = 2;
    public static final int TOTAL_REQUESTED_FIELD_NUMBER = 1;
    private InterfaceC3483o0 ottBlindedSignatures_ = C3472l1.f19239e;
    private int totalIssued_;
    private int totalRequested_;

    static {
        C6175m c6175m = new C6175m();
        DEFAULT_INSTANCE = c6175m;
        AbstractC3455h0.m10574q(C6175m.class, c6175m);
    }

    /* JADX INFO: renamed from: s */
    public static C6175m m13977s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6174l.f27493a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6175m();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002\u0004\u0003\u001b", new Object[]{"totalRequested_", "totalIssued_", "ottBlindedSignatures_", C6177o.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6175m.class) {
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
    public final InterfaceC3483o0 m13978t() {
        return this.ottBlindedSignatures_;
    }

    /* JADX INFO: renamed from: u */
    public final int m13979u() {
        return this.totalIssued_;
    }

    /* JADX INFO: renamed from: v */
    public final int m13980v() {
        return this.totalRequested_;
    }
}
