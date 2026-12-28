package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4777g0 extends AbstractC3455h0 {
    public static final int CONTENT_FIELD_NUMBER = 1;
    private static final C4777g0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REFUSAL_FIELD_NUMBER = 3;
    public static final int ROLE_FIELD_NUMBER = 2;
    public static final int TOOL_CALLS_FIELD_NUMBER = 4;
    private int bitField0_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String content_ = "";
    private String role_ = "";
    private String refusal_ = "";
    private InterfaceC3483o0 toolCalls_ = C3472l1.f19239e;

    static {
        C4777g0 c4777g0 = new C4777g0();
        DEFAULT_INSTANCE = c4777g0;
        AbstractC3455h0.m10574q(C4777g0.class, c4777g0);
    }

    /* JADX INFO: renamed from: t */
    public static C4777g0 m12227t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4777g0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004\u001b\u00052", new Object[]{"bitField0_", "content_", "role_", "refusal_", "toolCalls_", C4789k0.class, "extraFields_", AbstractC4774f0.f23155a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4777g0.class) {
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
    public final String m12228s() {
        return this.content_;
    }

    /* JADX INFO: renamed from: u */
    public final Map m12229u() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: v */
    public final String m12230v() {
        return this.refusal_;
    }

    /* JADX INFO: renamed from: w */
    public final String m12231w() {
        return this.role_;
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC3483o0 m12232x() {
        return this.toolCalls_;
    }
}
