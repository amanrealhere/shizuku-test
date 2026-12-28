package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ao.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0695c extends AbstractC3455h0 {
    public static final int APP_ID_FIELD_NUMBER = 1;
    public static final int APP_NAME_FIELD_NUMBER = 3;
    public static final int APP_VERSION_FIELD_NUMBER = 4;
    private static final C0695c DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 5;
    private String appId_ = "";
    private String packageName_ = "";
    private String appName_ = "";
    private String appVersion_ = "";
    private String sdkVersion_ = "";

    static {
        C0695c c0695c = new C0695c();
        DEFAULT_INSTANCE = c0695c;
        AbstractC3455h0.m10574q(C0695c.class, c0695c);
    }

    /* JADX INFO: renamed from: C */
    public static C0693b m2152C() {
        return (C0693b) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: s */
    public static void m2153s(C0695c c0695c, String str) {
        c0695c.getClass();
        c0695c.appId_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2154t(C0695c c0695c, String str) {
        c0695c.getClass();
        c0695c.appVersion_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static void m2155u(C0695c c0695c) {
        c0695c.getClass();
        c0695c.sdkVersion_ = "0.0.60";
    }

    /* JADX INFO: renamed from: v */
    public static void m2156v(C0695c c0695c, String str) {
        c0695c.getClass();
        str.getClass();
        c0695c.packageName_ = str;
    }

    /* JADX INFO: renamed from: w */
    public static void m2157w(C0695c c0695c, String str) {
        c0695c.getClass();
        c0695c.appName_ = str;
    }

    /* JADX INFO: renamed from: A */
    public final String m2158A() {
        return this.packageName_;
    }

    /* JADX INFO: renamed from: B */
    public final String m2159B() {
        return this.sdkVersion_;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0691a.f3490a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0695c();
            case 2:
                return new C0693b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"appId_", "packageName_", "appName_", "appVersion_", "sdkVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0695c.class) {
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

    /* JADX INFO: renamed from: x */
    public final String m2160x() {
        return this.appId_;
    }

    /* JADX INFO: renamed from: y */
    public final String m2161y() {
        return this.appName_;
    }

    /* JADX INFO: renamed from: z */
    public final String m2162z() {
        return this.appVersion_;
    }
}
