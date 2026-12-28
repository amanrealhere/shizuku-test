package co;

import ao.C0695c;
import ao.C0704j;
import ao.C0709o;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: co.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1711d extends AbstractC3455h0 {
    public static final int APP_INFO_FIELD_NUMBER = 6;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 8;
    public static final int APP_USAGE_DATA_FIELD_NUMBER = 5;
    public static final int BLINDED_FPT_MESSAGE_FIELD_NUMBER = 3;
    private static final C1711d DEFAULT_INSTANCE;
    public static final int DEVICE_INFO_FIELD_NUMBER = 7;
    public static final int IDP_CREDENTIALS_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_FPT_FIELD_NUMBER = 4;
    public static final int TOKEN_KEY_ID_FIELD_NUMBER = 2;
    private C0695c appInfo_;
    private String appInstanceId_;
    private String appUsageData_;
    private int bitField0_;
    private AbstractC3458i blindedFptMessage_;
    private C0704j deviceInfo_;
    private C0709o idpCredentials_;
    private AbstractC3458i publicMetadataFpt_;
    private String tokenKeyId_ = "";

    static {
        C1711d c1711d = new C1711d();
        DEFAULT_INSTANCE = c1711d;
        AbstractC3455h0.m10574q(C1711d.class, c1711d);
    }

    public C1711d() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.blindedFptMessage_ = c3454h;
        this.publicMetadataFpt_ = c3454h;
        this.appUsageData_ = "";
        this.appInstanceId_ = "";
    }

    /* JADX INFO: renamed from: A */
    public static C1711d m3540A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: B */
    public static C1710c m3541B() {
        return (C1710c) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: s */
    public static void m3542s(C1711d c1711d, C0709o c0709o) {
        c1711d.getClass();
        c1711d.idpCredentials_ = c0709o;
        c1711d.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: t */
    public static void m3543t(C1711d c1711d) {
        c1711d.getClass();
        c1711d.appUsageData_ = "";
    }

    /* JADX INFO: renamed from: u */
    public static void m3544u(C1711d c1711d, C0695c c0695c) {
        c1711d.getClass();
        c1711d.appInfo_ = c0695c;
        c1711d.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: v */
    public static void m3545v(C1711d c1711d, C0704j c0704j) {
        c1711d.getClass();
        c1711d.deviceInfo_ = c0704j;
        c1711d.bitField0_ |= 4;
    }

    /* JADX INFO: renamed from: w */
    public static void m3546w(C1711d c1711d, String str) {
        c1711d.getClass();
        str.getClass();
        c1711d.appInstanceId_ = str;
    }

    /* JADX INFO: renamed from: x */
    public static void m3547x(C1711d c1711d, String str) {
        c1711d.getClass();
        str.getClass();
        c1711d.tokenKeyId_ = str;
    }

    /* JADX INFO: renamed from: y */
    public static void m3548y(C1711d c1711d, C3454h c3454h) {
        c1711d.getClass();
        c3454h.getClass();
        c1711d.blindedFptMessage_ = c3454h;
    }

    /* JADX INFO: renamed from: z */
    public static void m3549z(C1711d c1711d, C3454h c3454h) {
        c1711d.getClass();
        c1711d.publicMetadataFpt_ = c3454h;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1709b.f6751a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1711d();
            case 2:
                return new C1710c(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\n\u0004\n\u0005Ȉ\u0006ဉ\u0001\u0007ဉ\u0002\bȈ", new Object[]{"bitField0_", "idpCredentials_", "tokenKeyId_", "blindedFptMessage_", "publicMetadataFpt_", "appUsageData_", "appInfo_", "deviceInfo_", "appInstanceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1711d.class) {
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
