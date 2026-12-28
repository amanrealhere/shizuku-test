package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3459i0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3471l0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4804p0 extends AbstractC3455h0 {
    public static final int BYTES_FIELD_NUMBER = 3;
    private static final C4804p0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    public static final int LOGPROB_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TOKEN_FIELD_NUMBER = 1;
    public static final int TOP_LOGPROBS_FIELD_NUMBER = 4;
    private double logprob_;
    private int bytesMemoizedSerializedSize = -1;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String token_ = "";
    private InterfaceC3471l0 bytes_ = C3459i0.f19214e;
    private InterfaceC3483o0 topLogprobs_ = C3472l1.f19239e;

    static {
        C4804p0 c4804p0 = new C4804p0();
        DEFAULT_INSTANCE = c4804p0;
        AbstractC3455h0.m10574q(C4804p0.class, c4804p0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4804p0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0002\u0000\u0001Ȉ\u0002\u0000\u0003'\u0004\u001b\u00052", new Object[]{"token_", "logprob_", "bytes_", "topLogprobs_", C4810r0.class, "extraFields_", AbstractC4801o0.f23167a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4804p0.class) {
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
    public final InterfaceC3471l0 m12257s() {
        return this.bytes_;
    }

    /* JADX INFO: renamed from: t */
    public final Map m12258t() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: u */
    public final double m12259u() {
        return this.logprob_;
    }

    /* JADX INFO: renamed from: v */
    public final String m12260v() {
        return this.token_;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC3483o0 m12261w() {
        return this.topLogprobs_;
    }
}
