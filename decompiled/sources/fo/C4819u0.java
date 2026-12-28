package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4819u0 extends AbstractC3455h0 {
    public static final int ACCEPTED_PREDICTION_TOKENS_FIELD_NUMBER = 3;
    public static final int AUDIO_TOKENS_FIELD_NUMBER = 2;
    private static final C4819u0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REASONING_TOKENS_FIELD_NUMBER = 1;
    public static final int REJECTED_PREDICTION_TOKENS_FIELD_NUMBER = 4;
    private int acceptedPredictionTokens_;
    private int audioTokens_;
    private int bitField0_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private int reasoningTokens_;
    private int rejectedPredictionTokens_;

    static {
        C4819u0 c4819u0 = new C4819u0();
        DEFAULT_INSTANCE = c4819u0;
        AbstractC3455h0.m10574q(C4819u0.class, c4819u0);
    }

    /* JADX INFO: renamed from: u */
    public static C4819u0 m12271u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m12272A() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m12273B() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4819u0();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u00052", new Object[]{"bitField0_", "reasoningTokens_", "audioTokens_", "acceptedPredictionTokens_", "rejectedPredictionTokens_", "extraFields_", AbstractC4816t0.f23172a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4819u0.class) {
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
    public final int m12274s() {
        return this.acceptedPredictionTokens_;
    }

    /* JADX INFO: renamed from: t */
    public final int m12275t() {
        return this.audioTokens_;
    }

    /* JADX INFO: renamed from: v */
    public final Map m12276v() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: w */
    public final int m12277w() {
        return this.reasoningTokens_;
    }

    /* JADX INFO: renamed from: x */
    public final int m12278x() {
        return this.rejectedPredictionTokens_;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m12279y() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m12280z() {
        return (this.bitField0_ & 2) != 0;
    }
}
