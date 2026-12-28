package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C1175r extends AbstractC3455h0 {
    private static final C1175r DEFAULT_INSTANCE;
    public static final int ONE_TIME_TOKEN_FIELD_NUMBER = 5;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_OTT_FIELD_NUMBER = 6;
    public static final int REQUEST_ID_FIELD_NUMBER = 3;
    public static final int TENANT_INFO_FIELD_NUMBER = 4;
    public static final int WORKLOAD_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC3458i oneTimeToken_;
    private AbstractC3458i publicMetadataOtt_;
    private AbstractC3458i requestId_;
    private C1157g0 tenantInfo_;
    private C1171n0 workload_;

    static {
        C1175r c1175r = new C1175r();
        DEFAULT_INSTANCE = c1175r;
        AbstractC3455h0.m10574q(C1175r.class, c1175r);
    }

    public C1175r() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.requestId_ = c3454h;
        this.oneTimeToken_ = c3454h;
        this.publicMetadataOtt_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m2847s(C1175r c1175r, C1171n0 c1171n0) {
        c1175r.getClass();
        c1175r.workload_ = c1171n0;
        c1175r.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: t */
    public static void m2848t(C1175r c1175r, C3454h c3454h) {
        c1175r.getClass();
        c1175r.publicMetadataOtt_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m2849u(C1175r c1175r, C3454h c3454h) {
        c1175r.getClass();
        c1175r.requestId_ = c3454h;
    }

    /* JADX INFO: renamed from: v */
    public static void m2850v(C1175r c1175r, C1157g0 c1157g0) {
        c1175r.getClass();
        c1175r.tenantInfo_ = c1157g0;
        c1175r.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static void m2851w(C1175r c1175r, C3454h c3454h) {
        c1175r.getClass();
        c1175r.oneTimeToken_ = c3454h;
    }

    /* JADX INFO: renamed from: x */
    public static C1174q m2852x() {
        return (C1174q) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1173p.f5035a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1175r();
            case 2:
                return new C1174q(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0003\n\u0004ဉ\u0001\u0005\n\u0006\n", new Object[]{"bitField0_", "workload_", "requestId_", "tenantInfo_", "oneTimeToken_", "publicMetadataOtt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1175r.class) {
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
