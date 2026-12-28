package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4765c0 extends AbstractC3455h0 {
    private static final C4765c0 DEFAULT_INSTANCE;
    public static final int DELTA_FIELD_NUMBER = 2;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    public static final int FINISH_REASON_FIELD_NUMBER = 3;
    public static final int INDEX_FIELD_NUMBER = 1;
    public static final int LOGPROBS_FIELD_NUMBER = 4;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private C4777g0 delta_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String finishReason_ = "";
    private int index_;
    private C4771e0 logprobs_;

    static {
        C4765c0 c4765c0 = new C4765c0();
        DEFAULT_INSTANCE = c4765c0;
        AbstractC3455h0.m10574q(C4765c0.class, c4765c0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4765c0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003Ȉ\u0004ဉ\u0001\u00052", new Object[]{"bitField0_", "index_", "delta_", "finishReason_", "logprobs_", "extraFields_", AbstractC4762b0.f23150a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4765c0.class) {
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
    public final C4777g0 m12214s() {
        C4777g0 c4777g0 = this.delta_;
        return c4777g0 == null ? C4777g0.m12227t() : c4777g0;
    }

    /* JADX INFO: renamed from: t */
    public final Map m12215t() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: u */
    public final String m12216u() {
        return this.finishReason_;
    }

    /* JADX INFO: renamed from: v */
    public final int m12217v() {
        return this.index_;
    }

    /* JADX INFO: renamed from: w */
    public final C4771e0 m12218w() {
        C4771e0 c4771e0 = this.logprobs_;
        return c4771e0 == null ? C4771e0.m12220t() : c4771e0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m12219x() {
        return (this.bitField0_ & 2) != 0;
    }
}
