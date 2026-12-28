package jo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: jo.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6168f extends AbstractC3455h0 {
    private static final C6168f DEFAULT_INSTANCE;
    public static final int LTT_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_LTT_FIELD_NUMBER = 2;
    private AbstractC3458i ltt_;
    private AbstractC3458i publicMetadataLtt_;

    static {
        C6168f c6168f = new C6168f();
        DEFAULT_INSTANCE = c6168f;
        AbstractC3455h0.m10574q(C6168f.class, c6168f);
    }

    public C6168f() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.ltt_ = c3454h;
        this.publicMetadataLtt_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m13959s(C6168f c6168f, C3454h c3454h) {
        c6168f.getClass();
        c3454h.getClass();
        c6168f.ltt_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m13960t(C6168f c6168f, C3454h c3454h) {
        c6168f.getClass();
        c6168f.publicMetadataLtt_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static C6168f m13961u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static C6167e m13962v() {
        return (C6167e) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6166d.f27490a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6168f();
            case 2:
                return new C6167e(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\n", new Object[]{"ltt_", "publicMetadataLtt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6168f.class) {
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
