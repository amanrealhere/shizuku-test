package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: zn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13147b extends AbstractC3455h0 {
    public static final int ATTESTATION_EVIDENCE_FIELD_NUMBER = 3;
    private static final C13147b DEFAULT_INSTANCE;
    public static final int MODE_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REPORT_DATA_FIELD_NUMBER = 2;
    public static final int TRANSPARENCY_PROOF_FIELD_NUMBER = 4;
    private C13149d attestationEvidence_;
    private int bitField0_;
    private int mode_;
    private C13161p reportData_;
    private C13168w transparencyProof_;

    static {
        C13147b c13147b = new C13147b();
        DEFAULT_INSTANCE = c13147b;
        AbstractC3455h0.m10574q(C13147b.class, c13147b);
    }

    /* JADX INFO: renamed from: y */
    public static C13147b m22607y(byte[] bArr) {
        return (C13147b) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13146a.f48374a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13147b();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"bitField0_", "mode_", "reportData_", "attestationEvidence_", "transparencyProof_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13147b.class) {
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
    public final C13149d m22608s() {
        C13149d c13149d = this.attestationEvidence_;
        return c13149d == null ? C13149d.m22614s() : c13149d;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC13150e m22609t() {
        EnumC13150e enumC13150e;
        int i11 = this.mode_;
        if (i11 == 0) {
            enumC13150e = EnumC13150e.ATTESTATION_MODE_UNSPECIFIED;
        } else if (i11 != 1) {
            enumC13150e = i11 != 2 ? null : EnumC13150e.ATTESTATION_MODE_UNATTESTED;
        } else {
            enumC13150e = EnumC13150e.ATTESTATION_MODE_ATTESTED;
        }
        return enumC13150e == null ? EnumC13150e.UNRECOGNIZED : enumC13150e;
    }

    /* JADX INFO: renamed from: u */
    public final C13161p m22610u() {
        C13161p c13161p = this.reportData_;
        return c13161p == null ? C13161p.m22637t() : c13161p;
    }

    /* JADX INFO: renamed from: v */
    public final C13168w m22611v() {
        C13168w c13168w = this.transparencyProof_;
        return c13168w == null ? C13168w.m22656v() : c13168w;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m22612w() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m22613x() {
        return (this.bitField0_ & 4) != 0;
    }
}
