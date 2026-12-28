package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: zn.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C13149d extends AbstractC3455h0 {
    private static final C13149d DEFAULT_INSTANCE;
    public static final int NONCE_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TDX_FIELD_NUMBER = 3;
    public static final int TEE_PLATFORM_FIELD_NUMBER = 1;
    public static final int TPM_FIELD_NUMBER = 4;
    private int bitField0_;
    private C13156k nonce_;
    private C13164s tdx_;
    private int teePlatform_;
    private C13166u tpm_;

    static {
        C13149d c13149d = new C13149d();
        DEFAULT_INSTANCE = c13149d;
        AbstractC3455h0.m10574q(C13149d.class, c13149d);
    }

    /* JADX INFO: renamed from: s */
    public static C13149d m22614s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13148c.f48375a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13149d();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"bitField0_", "teePlatform_", "nonce_", "tdx_", "tpm_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13149d.class) {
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
    public final C13156k m22615t() {
        C13156k c13156k = this.nonce_;
        return c13156k == null ? C13156k.m22627s() : c13156k;
    }

    /* JADX INFO: renamed from: u */
    public final C13164s m22616u() {
        C13164s c13164s = this.tdx_;
        return c13164s == null ? C13164s.m22646s() : c13164s;
    }

    /* JADX INFO: renamed from: v */
    public final EnumC13162q m22617v() {
        EnumC13162q enumC13162q;
        int i11 = this.teePlatform_;
        if (i11 != 0) {
            enumC13162q = i11 != 1 ? null : EnumC13162q.TEE_PLATFORM_INTEL_TDX;
        } else {
            enumC13162q = EnumC13162q.TEE_PLATFORM_UNSPECIFIED;
        }
        return enumC13162q == null ? EnumC13162q.UNRECOGNIZED : enumC13162q;
    }

    /* JADX INFO: renamed from: w */
    public final C13166u m22618w() {
        C13166u c13166u = this.tpm_;
        return c13166u == null ? C13166u.m22648v() : c13166u;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m22619x() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m22620y() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m22621z() {
        return (this.bitField0_ & 4) != 0;
    }
}
