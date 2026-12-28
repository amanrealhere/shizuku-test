package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4831z0 extends AbstractC3455h0 {
    public static final int CHOICES_FIELD_NUMBER = 2;
    public static final int CREATED_FIELD_NUMBER = 3;
    private static final C4831z0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 9;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int METADATA_FIELD_NUMBER = 8;
    public static final int MODEL_FIELD_NUMBER = 4;
    public static final int OBJECT_FIELD_NUMBER = 6;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int SYSTEM_FINGERPRINT_FIELD_NUMBER = 5;
    public static final int USAGE_FIELD_NUMBER = 7;
    private int bitField0_;
    private long created_;
    private C4798n0 metadata_;
    private C4829y0 usage_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String id_ = "";
    private InterfaceC3483o0 choices_ = C3472l1.f19239e;
    private String model_ = "";
    private String systemFingerprint_ = "";
    private String object_ = "";

    static {
        C4831z0 c4831z0 = new C4831z0();
        DEFAULT_INSTANCE = c4831z0;
        AbstractC3455h0.m10574q(C4831z0.class, c4831z0);
    }

    /* JADX INFO: renamed from: u */
    public static C4831z0 m12306u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final String m12307A() {
        return this.systemFingerprint_;
    }

    /* JADX INFO: renamed from: B */
    public final C4829y0 m12308B() {
        C4829y0 c4829y0 = this.usage_;
        return c4829y0 == null ? C4829y0.m12289u() : c4829y0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m12309C() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m12310D() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4831z0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\u0002\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007ဉ\u0000\bဉ\u0001\t2", new Object[]{"bitField0_", "id_", "choices_", C4765c0.class, "created_", "model_", "systemFingerprint_", "object_", "usage_", "metadata_", "extraFields_", AbstractC4792l0.f23163a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4831z0.class) {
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
    public final InterfaceC3483o0 m12311s() {
        return this.choices_;
    }

    /* JADX INFO: renamed from: t */
    public final long m12312t() {
        return this.created_;
    }

    /* JADX INFO: renamed from: v */
    public final Map m12313v() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: w */
    public final String m12314w() {
        return this.id_;
    }

    /* JADX INFO: renamed from: x */
    public final C4798n0 m12315x() {
        C4798n0 c4798n0 = this.metadata_;
        return c4798n0 == null ? C4798n0.m12254s() : c4798n0;
    }

    /* JADX INFO: renamed from: y */
    public final String m12316y() {
        return this.model_;
    }

    /* JADX INFO: renamed from: z */
    public final String m12317z() {
        return this.object_;
    }
}
