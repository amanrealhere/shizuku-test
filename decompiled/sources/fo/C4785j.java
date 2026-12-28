package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4785j extends AbstractC3455h0 {
    public static final int ARGUMENTS_FIELD_NUMBER = 2;
    private static final C4785j DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String name_ = "";
    private String arguments_ = "";

    static {
        C4785j c4785j = new C4785j();
        DEFAULT_INSTANCE = c4785j;
        AbstractC3455h0.m10574q(C4785j.class, c4785j);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4785j();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032", new Object[]{"name_", "arguments_", "extraFields_", AbstractC4782i.f23158a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4785j.class) {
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
