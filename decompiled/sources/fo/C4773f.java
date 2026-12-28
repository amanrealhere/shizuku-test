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

/* JADX INFO: renamed from: fo.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4773f extends AbstractC3455h0 {
    public static final int CONTENT_PARTS_FIELD_NUMBER = 2;
    private static final C4773f DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 5;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int ROLE_FIELD_NUMBER = 1;
    public static final int TOOL_CALLS_FIELD_NUMBER = 3;
    public static final int TOOL_CALL_ID_FIELD_NUMBER = 4;
    private int bitField0_;
    private InterfaceC3483o0 contentParts_;
    private String name_;
    private String toolCallId_;
    private InterfaceC3483o0 toolCalls_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String role_ = "";

    static {
        C4773f c4773f = new C4773f();
        DEFAULT_INSTANCE = c4773f;
        AbstractC3455h0.m10574q(C4773f.class, c4773f);
    }

    public C4773f() {
        C3472l1 c3472l1 = C3472l1.f19239e;
        this.contentParts_ = c3472l1;
        this.toolCalls_ = c3472l1;
        this.toolCallId_ = "";
        this.name_ = "";
    }

    /* JADX INFO: renamed from: s */
    public static void m12224s(C4773f c4773f, String str) {
        c4773f.getClass();
        str.getClass();
        c4773f.role_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12225t(C4773f c4773f, C4779h c4779h) {
        c4773f.getClass();
        InterfaceC3483o0 interfaceC3483o0 = c4773f.contentParts_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c4773f.contentParts_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        c4773f.contentParts_.add(c4779h);
    }

    /* JADX INFO: renamed from: u */
    public static C4767d m12226u() {
        return (C4767d) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4773f();
            case 2:
                return new C4767d(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004ለ\u0000\u0005ለ\u0001\u00062", new Object[]{"bitField0_", "role_", "contentParts_", C4779h.class, "toolCalls_", C4824w.class, "toolCallId_", "name_", "extraFields_", AbstractC4770e.f23153a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4773f.class) {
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
