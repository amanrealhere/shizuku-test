package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4779h extends AbstractC3455h0 {
    public static final int AUDIO_DATA_FIELD_NUMBER = 5;
    private static final C4779h DEFAULT_INSTANCE;
    public static final int IMAGE_DATA_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TEXT_DATA_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VIDEO_DATA_FIELD_NUMBER = 4;
    private Object data_;
    private int dataCase_ = 0;
    private String type_ = "";

    static {
        C4779h c4779h = new C4779h();
        DEFAULT_INSTANCE = c4779h;
        AbstractC3455h0.m10574q(C4779h.class, c4779h);
    }

    /* JADX INFO: renamed from: s */
    public static void m12233s(C4779h c4779h, String str) {
        c4779h.getClass();
        str.getClass();
        c4779h.type_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12234t(C4779h c4779h, C4809r c4809r) {
        c4779h.getClass();
        c4779h.data_ = c4809r;
        c4779h.dataCase_ = 2;
    }

    /* JADX INFO: renamed from: u */
    public static void m12235u(C4779h c4779h, C4797n c4797n) {
        c4779h.getClass();
        c4779h.data_ = c4797n;
        c4779h.dataCase_ = 3;
    }

    /* JADX INFO: renamed from: v */
    public static C4776g m12236v() {
        return (C4776g) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4779h();
            case 2:
                return new C4776g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"data_", "dataCase_", "type_", C4809r.class, C4797n.class, C4828y.class, C4761b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4779h.class) {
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
