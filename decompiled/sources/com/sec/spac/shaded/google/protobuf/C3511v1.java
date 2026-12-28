package com.sec.spac.shaded.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3511v1 extends AbstractC3455h0 {
    private static final C3511v1 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private C3432b1 fields_ = C3432b1.f19166b;

    static {
        C3511v1 c3511v1 = new C3511v1();
        DEFAULT_INSTANCE = c3511v1;
        AbstractC3455h0.m10574q(C3511v1.class, c3511v1);
    }

    /* JADX INFO: renamed from: s */
    public static C3432b1 m10744s(C3511v1 c3511v1) {
        C3432b1 c3432b1 = c3511v1.fields_;
        if (!c3432b1.f19167a) {
            c3511v1.fields_ = c3432b1.m10444c();
        }
        return c3511v1.fields_;
    }

    /* JADX INFO: renamed from: t */
    public static C3511v1 m10745t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: v */
    public static C3504t1 m10746v() {
        return (C3504t1) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC3500s1.f19276a[enumC3451g0.ordinal()]) {
            case 1:
                return new C3511v1();
            case 2:
                return new C3504t1(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", AbstractC3508u1.f19278a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C3511v1.class) {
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
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final Map m10747u() {
        return Collections.unmodifiableMap(this.fields_);
    }
}
