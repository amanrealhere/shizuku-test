package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: zn.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C13161p extends AbstractC3455h0 {
    public static final int CREATED_AT_FIELD_NUMBER = 1;
    private static final C13161p DEFAULT_INSTANCE;
    public static final int ENCAPSULATION_KEY_FIELD_NUMBER = 3;
    public static final int EXPIRED_AT_FIELD_NUMBER = 2;
    public static final int MODEL_NAME_FIELD_NUMBER = 4;
    public static final int MODEL_VERSION_FIELD_NUMBER = 5;
    private static volatile InterfaceC3456h1 PARSER;
    private int bitField0_;
    private C3520y1 createdAt_;
    private C13158m encapsulationKey_;
    private C3520y1 expiredAt_;
    private String modelName_ = "";
    private String modelVersion_ = "";

    static {
        C13161p c13161p = new C13161p();
        DEFAULT_INSTANCE = c13161p;
        AbstractC3455h0.m10574q(C13161p.class, c13161p);
    }

    /* JADX INFO: renamed from: t */
    public static C13161p m22637t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m22638A() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13160o.f48379a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13161p();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004Ȉ\u0005Ȉ", new Object[]{"bitField0_", "createdAt_", "expiredAt_", "encapsulationKey_", "modelName_", "modelVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13161p.class) {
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
    public final C3520y1 m22639s() {
        C3520y1 c3520y1 = this.createdAt_;
        return c3520y1 == null ? C3520y1.m10760u() : c3520y1;
    }

    /* JADX INFO: renamed from: u */
    public final C13158m m22640u() {
        C13158m c13158m = this.encapsulationKey_;
        return c13158m == null ? C13158m.m22632s() : c13158m;
    }

    /* JADX INFO: renamed from: v */
    public final C3520y1 m22641v() {
        C3520y1 c3520y1 = this.expiredAt_;
        return c3520y1 == null ? C3520y1.m10760u() : c3520y1;
    }

    /* JADX INFO: renamed from: w */
    public final String m22642w() {
        return this.modelName_;
    }

    /* JADX INFO: renamed from: x */
    public final String m22643x() {
        return this.modelVersion_;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m22644y() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m22645z() {
        return (this.bitField0_ & 4) != 0;
    }
}
