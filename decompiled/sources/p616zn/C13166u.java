package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: zn.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C13166u extends AbstractC3455h0 {
    public static final int AK_CERTIFICATE_DER_FIELD_NUMBER = 4;
    public static final int AK_PUBLIC_KEY_FIELD_NUMBER = 5;
    public static final int CA_CERTIFICATE_DER_FIELD_NUMBER = 6;
    private static final C13166u DEFAULT_INSTANCE;
    public static final int EK_CERTIFICATE_DER_FIELD_NUMBER = 7;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PCRS_FIELD_NUMBER = 3;
    public static final int QUOTE_FIELD_NUMBER = 1;
    public static final int SIGNATURE_FIELD_NUMBER = 2;
    private AbstractC3458i akCertificateDer_;
    private AbstractC3458i akPublicKey_;
    private AbstractC3458i caCertificateDer_;
    private AbstractC3458i ekCertificateDer_;
    private AbstractC3458i pcrs_;
    private AbstractC3458i quote_;
    private AbstractC3458i signature_;

    static {
        C13166u c13166u = new C13166u();
        DEFAULT_INSTANCE = c13166u;
        AbstractC3455h0.m10574q(C13166u.class, c13166u);
    }

    public C13166u() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.quote_ = c3454h;
        this.signature_ = c3454h;
        this.pcrs_ = c3454h;
        this.akCertificateDer_ = c3454h;
        this.akPublicKey_ = c3454h;
        this.caCertificateDer_ = c3454h;
        this.ekCertificateDer_ = c3454h;
    }

    /* JADX INFO: renamed from: v */
    public static C13166u m22648v() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13165t.f48381a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13166u();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n", new Object[]{"quote_", "signature_", "pcrs_", "akCertificateDer_", "akPublicKey_", "caCertificateDer_", "ekCertificateDer_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13166u.class) {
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
    public final AbstractC3458i m22649s() {
        return this.akCertificateDer_;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC3458i m22650t() {
        return this.akPublicKey_;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m22651u() {
        return this.caCertificateDer_;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC3458i m22652w() {
        return this.ekCertificateDer_;
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC3458i m22653x() {
        return this.pcrs_;
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC3458i m22654y() {
        return this.quote_;
    }

    /* JADX INFO: renamed from: z */
    public final AbstractC3458i m22655z() {
        return this.signature_;
    }
}
