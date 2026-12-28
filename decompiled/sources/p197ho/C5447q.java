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

/* JADX INFO: renamed from: ho.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5447q extends AbstractC3455h0 {
    private static final C5447q DEFAULT_INSTANCE;
    public static final int ORIGIN_RESPONSE_HEADER_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private C3432b1 originResponseHeader_ = C3432b1.f19166b;

    static {
        C5447q c5447q = new C5447q();
        DEFAULT_INSTANCE = c5447q;
        AbstractC3455h0.m10574q(C5447q.class, c5447q);
    }

    /* JADX INFO: renamed from: t */
    public static C5447q m12993t(byte[] bArr) {
        return (C5447q) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5445o.f25153a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5447q();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"originResponseHeader_", AbstractC5446p.f25154a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5447q.class) {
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
    public final Map m12994s() {
        return Collections.unmodifiableMap(this.originResponseHeader_);
    }
}
