package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: fo.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C4824w extends AbstractC3455h0 {
    private static final C4824w DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    public static final int FUNCTION_FIELD_NUMBER = 4;
    public static final int ID_FIELD_NUMBER = 2;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C4785j function_;
    private int index_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String id_ = "";
    private String type_ = "";

    static {
        C4824w c4824w = new C4824w();
        DEFAULT_INSTANCE = c4824w;
        AbstractC3455h0.m10574q(C4824w.class, c4824w);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4758a.f23147a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4824w();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004ဉ\u0000\u00052", new Object[]{"bitField0_", "index_", "id_", "type_", "function_", "extraFields_", AbstractC4821v.f23174a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4824w.class) {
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
