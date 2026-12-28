package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: fo.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C4830z extends AbstractC3455h0 {
    private static final C4830z DEFAULT_INSTANCE;
    public static final int MESSAGES_FIELD_NUMBER = 2;
    public static final int MODEL_FIELD_NUMBER = 1;
    public static final int PARALLEL_TOOL_CALLS_FIELD_NUMBER = 7;
    public static final int PARAMETERS_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int STREAM_FIELD_NUMBER = 4;
    public static final int STREAM_OPTIONS_FIELD_NUMBER = 8;
    public static final int TOOLS_FIELD_NUMBER = 5;
    public static final int TOOL_CHOICE_FIELD_NUMBER = 6;
    private int bitField0_;
    private InterfaceC3483o0 messages_;
    private boolean parallelToolCalls_;
    private C4803p streamOptions_;
    private boolean stream_;
    private C4826x toolChoice_;
    private InterfaceC3483o0 tools_;
    private C3432b1 parameters_ = C3432b1.f19166b;
    private String model_ = "";

    static {
        C4830z c4830z = new C4830z();
        DEFAULT_INSTANCE = c4830z;
        AbstractC3455h0.m10574q(C4830z.class, c4830z);
    }

    public C4830z() {
        C3472l1 c3472l1 = C3472l1.f19239e;
        this.messages_ = c3472l1;
        this.tools_ = c3472l1;
    }

    /* JADX INFO: renamed from: s */
    public static void m12301s(C4830z c4830z, String str) {
        c4830z.getClass();
        c4830z.model_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12302t(C4830z c4830z, C4773f c4773f) {
        c4830z.getClass();
        InterfaceC3483o0 interfaceC3483o0 = c4830z.messages_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c4830z.messages_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        c4830z.messages_.add(c4773f);
    }

    /* JADX INFO: renamed from: u */
    public static C3432b1 m12303u(C4830z c4830z) {
        C3432b1 c3432b1 = c4830z.parameters_;
        if (!c3432b1.f19167a) {
            c4830z.parameters_ = c3432b1.m10444c();
        }
        return c4830z.parameters_;
    }

    /* JADX INFO: renamed from: v */
    public static void m12304v(C4830z c4830z, boolean z9) {
        c4830z.bitField0_ |= 1;
        c4830z.stream_ = z9;
    }

    /* JADX INFO: renamed from: w */
    public static C4764c m12305w() {
        return (C4764c) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4830z();
            case 2:
                return new C4764c(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0001\u0002\u0000\u0001Ȉ\u0002\u001b\u00032\u0004ဇ\u0000\u0005\u001b\u0006ဉ\u0001\u0007ဇ\u0002\bဉ\u0003", new Object[]{"bitField0_", "model_", "messages_", C4773f.class, "parameters_", AbstractC4800o.f23166a, "stream_", "tools_", C4818u.class, "toolChoice_", "parallelToolCalls_", "streamOptions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4830z.class) {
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
