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

/* JADX INFO: renamed from: fo.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4771e0 extends AbstractC3455h0 {
    public static final int CONTENT_FIELD_NUMBER = 1;
    private static final C4771e0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REFUSAL_FIELD_NUMBER = 2;
    private InterfaceC3483o0 content_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private InterfaceC3483o0 refusal_;

    static {
        C4771e0 c4771e0 = new C4771e0();
        DEFAULT_INSTANCE = c4771e0;
        AbstractC3455h0.m10574q(C4771e0.class, c4771e0);
    }

    public C4771e0() {
        C3472l1 c3472l1 = C3472l1.f19239e;
        this.content_ = c3472l1;
        this.refusal_ = c3472l1;
    }

    /* JADX INFO: renamed from: t */
    public static C4771e0 m12220t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4771e0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0002\u0000\u0001\u001b\u0002\u001b\u00032", new Object[]{"content_", C4804p0.class, "refusal_", C4804p0.class, "extraFields_", AbstractC4768d0.f23152a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4771e0.class) {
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
    public final InterfaceC3483o0 m12221s() {
        return this.content_;
    }

    /* JADX INFO: renamed from: u */
    public final Map m12222u() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC3483o0 m12223v() {
        return this.refusal_;
    }
}
