package io;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import fo.C4813s0;

/* JADX INFO: renamed from: io.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5712k extends AbstractC3455h0 {
    public static final int COMPUTE_CLUSTER_ENDPOINT_FIELD_NUMBER = 5;
    private static final C5712k DEFAULT_INSTANCE;
    public static final int FRAUD_DETECTOR_ENDPOINT_FIELD_NUMBER = 6;
    public static final int IDENTITY_SERVICE_ENDPOINT_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TLOG_ENDPOINT_FIELD_NUMBER = 2;
    public static final int TOKEN_SERVICE_ENDPOINT_FIELD_NUMBER = 4;
    public static final int TUF_ENDPOINT_FIELD_NUMBER = 1;
    private InterfaceC3483o0 computeClusterEndpoint_;
    private InterfaceC3483o0 fraudDetectorEndpoint_;
    private InterfaceC3483o0 identityServiceEndpoint_;
    private InterfaceC3483o0 tlogEndpoint_;
    private InterfaceC3483o0 tokenServiceEndpoint_;
    private InterfaceC3483o0 tufEndpoint_;

    static {
        C5712k c5712k = new C5712k();
        DEFAULT_INSTANCE = c5712k;
        AbstractC3455h0.m10574q(C5712k.class, c5712k);
    }

    public C5712k() {
        C3472l1 c3472l1 = C3472l1.f19239e;
        this.tufEndpoint_ = c3472l1;
        this.tlogEndpoint_ = c3472l1;
        this.identityServiceEndpoint_ = c3472l1;
        this.tokenServiceEndpoint_ = c3472l1;
        this.computeClusterEndpoint_ = c3472l1;
        this.fraudDetectorEndpoint_ = c3472l1;
    }

    /* JADX INFO: renamed from: t */
    public static C5712k m13257t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5711j.f25890a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5712k();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0006\u0000\u0001Ț\u0002Ț\u0003Ț\u0004Ț\u0005Ț\u0006Ț", new Object[]{"tufEndpoint_", "tlogEndpoint_", "identityServiceEndpoint_", "tokenServiceEndpoint_", "computeClusterEndpoint_", "fraudDetectorEndpoint_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5712k.class) {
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
    public final InterfaceC3483o0 m13258s() {
        return this.computeClusterEndpoint_;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC3483o0 m13259u() {
        return this.fraudDetectorEndpoint_;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC3483o0 m13260v() {
        return this.identityServiceEndpoint_;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC3483o0 m13261w() {
        return this.tlogEndpoint_;
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC3483o0 m13262x() {
        return this.tokenServiceEndpoint_;
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC3483o0 m13263y() {
        return this.tufEndpoint_;
    }
}
