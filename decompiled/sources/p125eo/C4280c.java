package p125eo;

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

/* JADX INFO: renamed from: eo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4280c extends AbstractC3455h0 {
    public static final int APP_INFO_FIELD_NUMBER = 5;
    public static final int BLINDED_LTT_MESSAGE_FIELD_NUMBER = 3;
    private static final C4280c DEFAULT_INSTANCE;
    public static final int DEVICE_INFO_FIELD_NUMBER = 6;
    public static final int IDP_CREDENTIALS_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_LTT_FIELD_NUMBER = 4;
    public static final int TOKEN_KEY_ID_FIELD_NUMBER = 2;
    private C0695c appInfo_;
    private int bitField0_;
    private AbstractC3458i blindedLttMessage_;
    private C0704j deviceInfo_;
    private C0709o idpCredentials_;
    private AbstractC3458i publicMetadataLtt_;
    private String tokenKeyId_ = "";

    static {
        C4280c c4280c = new C4280c();
        DEFAULT_INSTANCE = c4280c;
        AbstractC3455h0.m10574q(C4280c.class, c4280c);
    }

    public C4280c() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.blindedLttMessage_ = c3454h;
        this.publicMetadataLtt_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m11738s(C4280c c4280c, C0709o c0709o) {
        c4280c.getClass();
        c4280c.idpCredentials_ = c0709o;
        c4280c.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: t */
    public static void m11739t(C4280c c4280c, C0695c c0695c) {
        c4280c.getClass();
        c4280c.appInfo_ = c0695c;
        c4280c.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: u */
    public static void m11740u(C4280c c4280c, C0704j c0704j) {
        c4280c.getClass();
        c4280c.deviceInfo_ = c0704j;
        c4280c.bitField0_ |= 4;
    }

    /* JADX INFO: renamed from: v */
    public static void m11741v(C4280c c4280c, String str) {
        c4280c.getClass();
        str.getClass();
        c4280c.tokenKeyId_ = str;
    }

    /* JADX INFO: renamed from: w */
    public static void m11742w(C4280c c4280c, C3454h c3454h) {
        c4280c.getClass();
        c3454h.getClass();
        c4280c.blindedLttMessage_ = c3454h;
    }

    /* JADX INFO: renamed from: x */
    public static void m11743x(C4280c c4280c, C3454h c3454h) {
        c4280c.getClass();
        c4280c.publicMetadataLtt_ = c3454h;
    }

    /* JADX INFO: renamed from: y */
    public static C4280c m11744y() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static C4279b m11745z() {
        return (C4279b) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4278a.f21538a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4280c();
            case 2:
                return new C4279b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\n\u0004\n\u0005ဉ\u0001\u0006ဉ\u0002", new Object[]{"bitField0_", "idpCredentials_", "tokenKeyId_", "blindedLttMessage_", "publicMetadataLtt_", "appInfo_", "deviceInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4280c.class) {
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
