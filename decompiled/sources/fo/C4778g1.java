package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4778g1 extends AbstractC3455h0 {
    public static final int BYTES_BASE64_ENCODED_FIELD_NUMBER = 3;
    private static final C4778g1 DEFAULT_INSTANCE;
    public static final int FILE_ID_FIELD_NUMBER = 1;
    public static final int IMAGE_URL_FIELD_NUMBER = 2;
    public static final int MIME_TYPE_FIELD_NUMBER = 4;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private String fileId_ = "";
    private String imageUrl_ = "";
    private String bytesBase64Encoded_ = "";
    private String mimeType_ = "";

    static {
        C4778g1 c4778g1 = new C4778g1();
        DEFAULT_INSTANCE = c4778g1;
        AbstractC3455h0.m10574q(C4778g1.class, c4778g1);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4772e1.f23154a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4778g1();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003", new Object[]{"bitField0_", "fileId_", "imageUrl_", "bytesBase64Encoded_", "mimeType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4778g1.class) {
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
