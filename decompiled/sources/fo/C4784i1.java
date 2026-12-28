package fo;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: fo.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4784i1 extends AbstractC3455h0 {
    private static final C4784i1 DEFAULT_INSTANCE;
    public static final int IMAGES_FIELD_NUMBER = 2;
    public static final int MASK_FIELD_NUMBER = 4;
    public static final int MODEL_FIELD_NUMBER = 1;
    public static final int PARAMETERS_FIELD_NUMBER = 6;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PROMPT_FIELD_NUMBER = 3;
    public static final int STREAM_FIELD_NUMBER = 5;
    private int bitField0_;
    private C4778g1 mask_;
    private boolean stream_;
    private C3432b1 parameters_ = C3432b1.f19166b;
    private String model_ = "";
    private InterfaceC3483o0 images_ = C3472l1.f19239e;
    private String prompt_ = "";

    static {
        C4784i1 c4784i1 = new C4784i1();
        DEFAULT_INSTANCE = c4784i1;
        AbstractC3455h0.m10574q(C4784i1.class, c4784i1);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4772e1.f23154a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4784i1();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ\u0004ဉ\u0000\u0005ဇ\u0001\u00062", new Object[]{"bitField0_", "model_", "images_", C4775f1.class, "prompt_", "mask_", "stream_", "parameters_", AbstractC4781h1.f23157a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4784i1.class) {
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
