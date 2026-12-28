package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: zn.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C13156k extends AbstractC3455h0 {
    private static final C13156k DEFAULT_INSTANCE;
    public static final int IAT_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SIGNATURE_FIELD_NUMBER = 3;
    public static final int VAL_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC3458i iat_;
    private AbstractC3458i signature_;
    private AbstractC3458i val_;

    static {
        C13156k c13156k = new C13156k();
        DEFAULT_INSTANCE = c13156k;
        AbstractC3455h0.m10574q(C13156k.class, c13156k);
    }

    public C13156k() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.val_ = c3454h;
        this.iat_ = c3454h;
        this.signature_ = c3454h;
    }

    /* JADX INFO: renamed from: s */
    public static C13156k m22627s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13155j.f48377a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13156k();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\n\u0003ည\u0000", new Object[]{"bitField0_", "val_", "iat_", "signature_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13156k.class) {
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
    public final AbstractC3458i m22628t() {
        return this.iat_;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m22629u() {
        return this.signature_;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3458i m22630v() {
        return this.val_;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m22631w() {
        return (this.bitField0_ & 1) != 0;
    }
}
