package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4829y0 extends AbstractC3455h0 {
    public static final int COMPLETION_TOKENS_DETAILS_FIELD_NUMBER = 5;
    public static final int COMPLETION_TOKENS_FIELD_NUMBER = 1;
    private static final C4829y0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 6;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PROMPT_TOKENS_DETAILS_FIELD_NUMBER = 4;
    public static final int PROMPT_TOKENS_FIELD_NUMBER = 2;
    public static final int TOTAL_TOKENS_FIELD_NUMBER = 3;
    private int bitField0_;
    private C4819u0 completionTokensDetails_;
    private int completionTokens_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private C4827x0 promptTokensDetails_;
    private int promptTokens_;
    private int totalTokens_;

    static {
        C4829y0 c4829y0 = new C4829y0();
        DEFAULT_INSTANCE = c4829y0;
        AbstractC3455h0.m10574q(C4829y0.class, c4829y0);
    }

    /* JADX INFO: renamed from: u */
    public static C4829y0 m12289u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m12290A() {
        return (this.bitField0_ & 16) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m12291B() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m12292C() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m12293D() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4829y0();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u00062", new Object[]{"bitField0_", "completionTokens_", "promptTokens_", "totalTokens_", "promptTokensDetails_", "completionTokensDetails_", "extraFields_", AbstractC4822v0.f23175a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4829y0.class) {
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

    /* JADX INFO: renamed from: s */
    public final int m12294s() {
        return this.completionTokens_;
    }

    /* JADX INFO: renamed from: t */
    public final C4819u0 m12295t() {
        C4819u0 c4819u0 = this.completionTokensDetails_;
        return c4819u0 == null ? C4819u0.m12271u() : c4819u0;
    }

    /* JADX INFO: renamed from: v */
    public final Map m12296v() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: w */
    public final int m12297w() {
        return this.promptTokens_;
    }

    /* JADX INFO: renamed from: x */
    public final C4827x0 m12298x() {
        C4827x0 c4827x0 = this.promptTokensDetails_;
        return c4827x0 == null ? C4827x0.m12283u() : c4827x0;
    }

    /* JADX INFO: renamed from: y */
    public final int m12299y() {
        return this.totalTokens_;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m12300z() {
        return (this.bitField0_ & 1) != 0;
    }
}
