package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: fo.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4808q1 extends AbstractC3455h0 {
    public static final int B64_JSON_FIELD_NUMBER = 3;
    public static final int CREATED_FIELD_NUMBER = 4;
    public static final int DATA_FIELD_NUMBER = 5;
    private static final C4808q1 DEFAULT_INSTANCE;
    public static final int EVENT_TYPE_FIELD_NUMBER = 1;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 7;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PARTIAL_IMAGE_INDEX_FIELD_NUMBER = 2;
    public static final int USAGE_FIELD_NUMBER = 6;
    private int bitField0_;
    private long created_;
    private int partialImageIndex_;
    private C4805p1 usage_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String eventType_ = "";
    private String b64Json_ = "";
    private InterfaceC3483o0 data_ = C3472l1.f19239e;

    static {
        C4808q1 c4808q1 = new C4808q1();
        DEFAULT_INSTANCE = c4808q1;
        AbstractC3455h0.m10574q(C4808q1.class, c4808q1);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4787j1.f23160a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4808q1();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0001\u0001\u0000\u0001ለ\u0000\u0002င\u0001\u0003ለ\u0002\u0004\u0002\u0005\u001b\u0006ဉ\u0003\u00072", new Object[]{"bitField0_", "eventType_", "partialImageIndex_", "b64Json_", "created_", "data_", C4793l1.class, "usage_", "extraFields_", AbstractC4790k1.f23162a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4808q1.class) {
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
