package jo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: jo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6165c extends AbstractC3455h0 {
    public static final int BLINDED_MESSAGE_FIELD_NUMBER = 2;
    private static final C6165c DEFAULT_INSTANCE;
    public static final int MESSAGE_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_OTT_FIELD_NUMBER = 3;
    private AbstractC3458i blindedMessage_;
    private String messageId_ = "";
    private AbstractC3458i publicMetadataOtt_;

    static {
        C6165c c6165c = new C6165c();
        DEFAULT_INSTANCE = c6165c;
        AbstractC3455h0.m10574q(C6165c.class, c6165c);
    }

    public C6165c() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.blindedMessage_ = c3454h;
        this.publicMetadataOtt_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static void m13955s(C6165c c6165c, String str) {
        c6165c.getClass();
        str.getClass();
        c6165c.messageId_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m13956t(C6165c c6165c, C3454h c3454h) {
        c6165c.getClass();
        c3454h.getClass();
        c6165c.blindedMessage_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m13957u(C6165c c6165c, C3454h c3454h) {
        c6165c.getClass();
        c6165c.publicMetadataOtt_ = c3454h;
    }

    /* JADX INFO: renamed from: v */
    public static C6164b m13958v() {
        return (C6164b) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6163a.f27489a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6165c();
            case 2:
                return new C6164b(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\n", new Object[]{"messageId_", "blindedMessage_", "publicMetadataOtt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6165c.class) {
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
