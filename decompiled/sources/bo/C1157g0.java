package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: bo.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1157g0 extends AbstractC3455h0 {
    public static final int CLIENT_PACKAGE_NAME_FIELD_NUMBER = 2;
    private static final C1157g0 DEFAULT_INSTANCE;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 4;
    public static final int DEVICE_TYPE_FIELD_NUMBER = 5;
    public static final int ORIGIN_PACKAGE_NAME_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private String sdkVersion_ = "";
    private String clientPackageName_ = "";
    private String originPackageName_ = "";
    private String deviceModel_ = "";
    private String deviceType_ = "";

    static {
        C1157g0 c1157g0 = new C1157g0();
        DEFAULT_INSTANCE = c1157g0;
        AbstractC3455h0.m10574q(C1157g0.class, c1157g0);
    }

    /* JADX INFO: renamed from: s */
    public static void m2824s(C1157g0 c1157g0) {
        c1157g0.getClass();
        c1157g0.bitField0_ |= 1;
        c1157g0.sdkVersion_ = "0.0.60";
    }

    /* JADX INFO: renamed from: t */
    public static void m2825t(C1157g0 c1157g0, String str) {
        c1157g0.getClass();
        c1157g0.bitField0_ |= 2;
        c1157g0.clientPackageName_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m2826u(C1157g0 c1157g0, String str) {
        c1157g0.getClass();
        c1157g0.bitField0_ |= 4;
        c1157g0.originPackageName_ = str;
    }

    /* JADX INFO: renamed from: v */
    public static C1155f0 m2827v() {
        return (C1155f0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1153e0.f5027a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1157g0();
            case 2:
                return new C1155f0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004", new Object[]{"bitField0_", "sdkVersion_", "clientPackageName_", "originPackageName_", "deviceModel_", "deviceType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1157g0.class) {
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
