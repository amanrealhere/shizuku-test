package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4805p1 extends AbstractC3455h0 {
    private static final C4805p1 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 6;
    public static final int INPUT_TOKENS_DETAILS_FIELD_NUMBER = 2;
    public static final int INPUT_TOKENS_FIELD_NUMBER = 1;
    public static final int OUTPUT_TOKENS_DETAILS_FIELD_NUMBER = 5;
    public static final int OUTPUT_TOKENS_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TOTAL_TOKENS_FIELD_NUMBER = 4;
    private int bitField0_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private C4799n1 inputTokensDetails_;
    private int inputTokens_;
    private C4799n1 outputTokensDetails_;
    private int outputTokens_;
    private int totalTokens_;

    static {
        C4805p1 c4805p1 = new C4805p1();
        DEFAULT_INSTANCE = c4805p1;
        AbstractC3455h0.m10574q(C4805p1.class, c4805p1);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4787j1.f23160a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4805p1();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u00062", new Object[]{"bitField0_", "inputTokens_", "inputTokensDetails_", "outputTokens_", "totalTokens_", "outputTokensDetails_", "extraFields_", AbstractC4802o1.f23168a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4805p1.class) {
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
