package p266ko;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ko.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6385c extends AbstractC3455h0 {
    private static final C6385c DEFAULT_INSTANCE;
    public static final int OTT_SALT_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_TGT_FIELD_NUMBER = 3;
    public static final int TOKEN_GRANTING_TOKEN_FIELD_NUMBER = 1;
    private AbstractC3458i ottSalt_;
    private AbstractC3458i publicMetadataTgt_;
    private AbstractC3458i tokenGrantingToken_;

    static {
        C6385c c6385c = new C6385c();
        DEFAULT_INSTANCE = c6385c;
        AbstractC3455h0.m10574q(C6385c.class, c6385c);
    }

    public C6385c() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.tokenGrantingToken_ = c3454h;
        this.ottSalt_ = c3454h;
        this.publicMetadataTgt_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m14242s(C6385c c6385c, C3454h c3454h) {
        c6385c.getClass();
        c6385c.tokenGrantingToken_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m14243t(C6385c c6385c, C3454h c3454h) {
        c6385c.getClass();
        c6385c.ottSalt_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m14244u(C6385c c6385c, C3454h c3454h) {
        c6385c.getClass();
        c6385c.publicMetadataTgt_ = c3454h;
    }

    /* JADX INFO: renamed from: v */
    public static C6384b m14245v() {
        return (C6384b) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6383a.f28127a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6385c();
            case 2:
                return new C6384b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n", new Object[]{"tokenGrantingToken_", "ottSalt_", "publicMetadataTgt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6385c.class) {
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
