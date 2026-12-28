package io;

import ao.C0698d0;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: io.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5820m extends AbstractC3455h0 {
    private static final C5820m DEFAULT_INSTANCE;
    public static final int FPT_VALIDATION_POLICY_FIELD_NUMBER = 3;
    public static final int LTT_VALIDATION_POLICY_FIELD_NUMBER = 1;
    public static final int OTT_VALIDATION_POLICY_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TRANSPARENCY_PROOF_FIELD_NUMBER = 4;
    private int bitField0_;
    private C5822o fptValidationPolicy_;
    private C5822o lttValidationPolicy_;
    private C5822o ottValidationPolicy_;
    private C0698d0 transparencyProof_;

    static {
        C5820m c5820m = new C5820m();
        DEFAULT_INSTANCE = c5820m;
        AbstractC3455h0.m10574q(C5820m.class, c5820m);
    }

    /* JADX INFO: renamed from: s */
    public static C5820m m13381s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5819l.f26326a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5820m();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "lttValidationPolicy_", "ottValidationPolicy_", "fptValidationPolicy_", "transparencyProof_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5820m.class) {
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
    public final C5822o m13382t() {
        C5822o c5822o = this.fptValidationPolicy_;
        return c5822o == null ? C5822o.m13386s() : c5822o;
    }

    /* JADX INFO: renamed from: u */
    public final C5822o m13383u() {
        C5822o c5822o = this.lttValidationPolicy_;
        return c5822o == null ? C5822o.m13386s() : c5822o;
    }

    /* JADX INFO: renamed from: v */
    public final C5822o m13384v() {
        C5822o c5822o = this.ottValidationPolicy_;
        return c5822o == null ? C5822o.m13386s() : c5822o;
    }

    /* JADX INFO: renamed from: w */
    public final C0698d0 m13385w() {
        C0698d0 c0698d0 = this.transparencyProof_;
        return c0698d0 == null ? C0698d0.m2164v() : c0698d0;
    }
}
