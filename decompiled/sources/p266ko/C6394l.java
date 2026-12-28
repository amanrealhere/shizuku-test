package p266ko;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: ko.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C6394l extends AbstractC3455h0 {
    private static final C6394l DEFAULT_INSTANCE;
    public static final int END_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 1;
    private int typeCase_ = 0;
    private Object type_;

    static {
        C6394l c6394l = new C6394l();
        DEFAULT_INSTANCE = c6394l;
        AbstractC3455h0.m10574q(C6394l.class, c6394l);
    }

    /* JADX INFO: renamed from: u */
    public static C6394l m14251u(byte[] bArr) {
        return (C6394l) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6392j.f28130a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6394l();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001=\u0000\u0002<\u0000", new Object[]{"type_", "typeCase_", C6388f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6394l.class) {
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
    public final AbstractC3458i m14252s() {
        return this.typeCase_ == 1 ? (AbstractC3458i) this.type_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC6393k m14253t() {
        int i11 = this.typeCase_;
        if (i11 == 0) {
            return EnumC6393k.TYPE_NOT_SET;
        }
        if (i11 == 1) {
            return EnumC6393k.PAYLOAD;
        }
        if (i11 != 2) {
            return null;
        }
        return EnumC6393k.END;
    }
}
