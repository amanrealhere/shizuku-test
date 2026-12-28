package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4827x0 extends AbstractC3455h0 {
    public static final int AUDIO_TOKENS_FIELD_NUMBER = 3;
    public static final int CACHED_TOKENS_FIELD_NUMBER = 1;
    private static final C4827x0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private int audioTokens_;
    private int bitField0_;
    private int cachedTokens_;
    private C3432b1 extraFields_ = C3432b1.f19166b;

    static {
        C4827x0 c4827x0 = new C4827x0();
        DEFAULT_INSTANCE = c4827x0;
        AbstractC3455h0.m10574q(C4827x0.class, c4827x0);
    }

    /* JADX INFO: renamed from: u */
    public static C4827x0 m12283u() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4827x0();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0001\u0000\u0000\u0001င\u0000\u00022\u0003င\u0001", new Object[]{"bitField0_", "cachedTokens_", "extraFields_", AbstractC4825w0.f23176a, "audioTokens_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4827x0.class) {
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
    public final int m12284s() {
        return this.audioTokens_;
    }

    /* JADX INFO: renamed from: t */
    public final int m12285t() {
        return this.cachedTokens_;
    }

    /* JADX INFO: renamed from: v */
    public final Map m12286v() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m12287w() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m12288x() {
        return (this.bitField0_ & 1) != 0;
    }
}
