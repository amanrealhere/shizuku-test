package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: ho.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5452v extends AbstractC3455h0 {
    public static final int BYTES_VALUE_FIELD_NUMBER = 2;
    private static final C5452v DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 1;
    private int kindCase_ = 0;
    private Object kind_;

    static {
        C5452v c5452v = new C5452v();
        DEFAULT_INSTANCE = c5452v;
        AbstractC3455h0.m10574q(C5452v.class, c5452v);
    }

    /* JADX INFO: renamed from: t */
    public static C5452v m12999t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5451u.f25157a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5452v();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȼ\u0000\u0002=\u0000", new Object[]{"kind_", "kindCase_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5452v.class) {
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
    public final AbstractC3458i m13000s() {
        return this.kindCase_ == 2 ? (AbstractC3458i) this.kind_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: u */
    public final String m13001u() {
        return this.kindCase_ == 1 ? (String) this.kind_ : "";
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13002v() {
        return this.kindCase_ == 2;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13003w() {
        return this.kindCase_ == 1;
    }
}
