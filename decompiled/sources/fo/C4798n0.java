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

/* JADX INFO: renamed from: fo.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4798n0 extends AbstractC3455h0 {
    private static final C4798n0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int WEIGHT_VERSION_FIELD_NUMBER = 1;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String weightVersion_ = "";

    static {
        C4798n0 c4798n0 = new C4798n0();
        DEFAULT_INSTANCE = c4798n0;
        AbstractC3455h0.m10574q(C4798n0.class, c4798n0);
    }

    /* JADX INFO: renamed from: s */
    public static C4798n0 m12254s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4798n0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001Ȉ\u00022", new Object[]{"weightVersion_", "extraFields_", AbstractC4795m0.f23164a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4798n0.class) {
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

    /* JADX INFO: renamed from: t */
    public final Map m12255t() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: u */
    public final String m12256u() {
        return this.weightVersion_;
    }
}
