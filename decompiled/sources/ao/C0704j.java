package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C0704j extends AbstractC3455h0 {
    private static final C0704j DEFAULT_INSTANCE;
    public static final int DEVICE_BINARY_VERSION_FIELD_NUMBER = 3;
    public static final int DEVICE_ID_FIELD_NUMBER = 1;
    public static final int DEVICE_MODEL_NAME_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private String deviceId_ = "";
    private String deviceModelName_ = "";
    private String deviceBinaryVersion_ = "";

    static {
        C0704j c0704j = new C0704j();
        DEFAULT_INSTANCE = c0704j;
        AbstractC3455h0.m10574q(C0704j.class, c0704j);
    }

    /* JADX INFO: renamed from: s */
    public static void m2175s(C0704j c0704j, String str) {
        c0704j.getClass();
        c0704j.deviceModelName_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2176t(C0704j c0704j, String str) {
        c0704j.getClass();
        c0704j.deviceBinaryVersion_ = str;
    }

    /* JADX INFO: renamed from: x */
    public static C0703i m2177x() {
        return (C0703i) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0702h.f3494a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0704j();
            case 2:
                return new C0703i(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"deviceId_", "deviceModelName_", "deviceBinaryVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0704j.class) {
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

    /* JADX INFO: renamed from: u */
    public final String m2178u() {
        return this.deviceBinaryVersion_;
    }

    /* JADX INFO: renamed from: v */
    public final String m2179v() {
        return this.deviceId_;
    }

    /* JADX INFO: renamed from: w */
    public final String m2180w() {
        return this.deviceModelName_;
    }
}
