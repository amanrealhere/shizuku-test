package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: ho.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5436f extends AbstractC3455h0 {
    private static final C5436f DEFAULT_INSTANCE;
    public static final int ORIGIN_PRE_ENCRYPTED_RESPONSE_CHUNK_FIELD_NUMBER = 4;
    public static final int ORIGIN_RESPONSE_CHUNK_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int RESPONSE_HEADER_FIELD_NUMBER = 2;
    public static final int RESPONSE_NONCE_FIELD_NUMBER = 1;
    public static final int RESPONSE_TRAILER_FIELD_NUMBER = 5;
    private int messageTypeCase_ = 0;
    private Object messageType_;

    static {
        C5436f c5436f = new C5436f();
        DEFAULT_INSTANCE = c5436f;
        AbstractC3455h0.m10574q(C5436f.class, c5436f);
    }

    /* JADX INFO: renamed from: E */
    public static C5436f m12969E(byte[] bArr) {
        return (C5436f) AbstractC3455h0.m10571n(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: renamed from: s */
    public static C5436f m12970s() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m12971A() {
        return this.messageTypeCase_ == 3;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m12972B() {
        return this.messageTypeCase_ == 2;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m12973C() {
        return this.messageTypeCase_ == 1;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m12974D() {
        return this.messageTypeCase_ == 5;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5434d.f25148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5436f();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001=\u0000\u0002=\u0000\u0003=\u0000\u0004=\u0000\u0005=\u0000", new Object[]{"messageType_", "messageTypeCase_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5436f.class) {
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
    public final EnumC5435e m12975t() {
        int i11 = this.messageTypeCase_;
        if (i11 == 0) {
            return EnumC5435e.MESSAGETYPE_NOT_SET;
        }
        if (i11 == 1) {
            return EnumC5435e.RESPONSE_NONCE;
        }
        if (i11 == 2) {
            return EnumC5435e.RESPONSE_HEADER;
        }
        if (i11 == 3) {
            return EnumC5435e.ORIGIN_RESPONSE_CHUNK;
        }
        if (i11 == 4) {
            return EnumC5435e.ORIGIN_PRE_ENCRYPTED_RESPONSE_CHUNK;
        }
        if (i11 != 5) {
            return null;
        }
        return EnumC5435e.RESPONSE_TRAILER;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m12976u() {
        return this.messageTypeCase_ == 4 ? (AbstractC3458i) this.messageType_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3458i m12977v() {
        return this.messageTypeCase_ == 3 ? (AbstractC3458i) this.messageType_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC3458i m12978w() {
        return this.messageTypeCase_ == 2 ? (AbstractC3458i) this.messageType_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC3458i m12979x() {
        return this.messageTypeCase_ == 1 ? (AbstractC3458i) this.messageType_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC3458i m12980y() {
        return this.messageTypeCase_ == 5 ? (AbstractC3458i) this.messageType_ : AbstractC3458i.f19210b;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m12981z() {
        return this.messageTypeCase_ == 4;
    }
}
