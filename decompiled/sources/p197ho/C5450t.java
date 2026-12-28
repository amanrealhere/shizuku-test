package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: ho.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5450t extends AbstractC3455h0 {
    private static final C5450t DEFAULT_INSTANCE;
    public static final int ORIGIN_GRPC_MESSAGE_FIELD_NUMBER = 2;
    public static final int ORIGIN_GRPC_STATUS_FIELD_NUMBER = 1;
    public static final int ORIGIN_RESPONSE_TRAILER_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER;
    private int originGrpcStatus_;
    private C3432b1 originResponseTrailer_ = C3432b1.f19166b;
    private String originGrpcMessage_ = "";

    static {
        C5450t c5450t = new C5450t();
        DEFAULT_INSTANCE = c5450t;
        AbstractC3455h0.m10574q(C5450t.class, c5450t);
    }

    /* JADX INFO: renamed from: v */
    public static C5450t m12995v(byte[] bArr) {
        return (C5450t) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5448r.f25155a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5450t();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0004\u0002Ȉ\u00032", new Object[]{"originGrpcStatus_", "originGrpcMessage_", "originResponseTrailer_", AbstractC5449s.f25156a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5450t.class) {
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
    public final String m12996s() {
        return this.originGrpcMessage_;
    }

    /* JADX INFO: renamed from: t */
    public final int m12997t() {
        return this.originGrpcStatus_;
    }

    /* JADX INFO: renamed from: u */
    public final Map m12998u() {
        return Collections.unmodifiableMap(this.originResponseTrailer_);
    }
}
