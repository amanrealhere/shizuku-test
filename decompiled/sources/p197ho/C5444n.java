package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ho.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5444n extends AbstractC3455h0 {
    private static final C5444n DEFAULT_INSTANCE;
    public static final int METHOD_TYPE_FIELD_NUMBER = 2;
    public static final int ORIGIN_REQUEST_HEADER_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PATH_FIELD_NUMBER = 1;
    private C3432b1 originRequestHeader_ = C3432b1.f19166b;
    private String path_ = "";
    private String methodType_ = "";

    static {
        C5444n c5444n = new C5444n();
        DEFAULT_INSTANCE = c5444n;
        AbstractC3455h0.m10574q(C5444n.class, c5444n);
    }

    /* JADX INFO: renamed from: s */
    public static void m12989s(C5444n c5444n, String str) {
        c5444n.getClass();
        str.getClass();
        c5444n.path_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12990t(C5444n c5444n, String str) {
        c5444n.getClass();
        str.getClass();
        c5444n.methodType_ = str;
    }

    /* JADX INFO: renamed from: u */
    public static C3432b1 m12991u(C5444n c5444n) {
        C3432b1 c3432b1 = c5444n.originRequestHeader_;
        if (!c3432b1.f19167a) {
            c5444n.originRequestHeader_ = c3432b1.m10444c();
        }
        return c5444n.originRequestHeader_;
    }

    /* JADX INFO: renamed from: v */
    public static C5442l m12992v() {
        return (C5442l) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5441k.f25151a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5444n();
            case 2:
                return new C5442l(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032", new Object[]{"path_", "methodType_", "originRequestHeader_", AbstractC5443m.f25152a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5444n.class) {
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
