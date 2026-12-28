package bo;

import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.List;

/* JADX INFO: renamed from: bo.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1169m0 extends AbstractC3455h0 {
    private static final C1169m0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String key_ = "";
    private InterfaceC3483o0 value_ = C3472l1.f19239e;

    static {
        C1169m0 c1169m0 = new C1169m0();
        DEFAULT_INSTANCE = c1169m0;
        AbstractC3455h0.m10574q(C1169m0.class, c1169m0);
    }

    /* JADX INFO: renamed from: s */
    public static void m2835s(C1169m0 c1169m0, String str) {
        c1169m0.getClass();
        str.getClass();
        c1169m0.key_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m2836t(C1169m0 c1169m0, List list) {
        InterfaceC3483o0 interfaceC3483o0 = c1169m0.value_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c1169m0.value_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        AbstractC3426a.m10431a(list, c1169m0.value_);
    }

    /* JADX INFO: renamed from: u */
    public static C1167l0 m2837u() {
        return (C1167l0) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1163j0.f5033a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1169m0();
            case 2:
                return new C1167l0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002Ț", new Object[]{"key_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1169m0.class) {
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
