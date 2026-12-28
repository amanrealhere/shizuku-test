package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3459i0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3479n0;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3471l0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3475m0;
import p509vt.C10806c;

/* JADX INFO: renamed from: zn.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C13158m extends AbstractC3455h0 {
    private static final C13158m DEFAULT_INSTANCE;
    public static final int FORMAT_FIELD_NUMBER = 3;
    public static final int KEY_BYTES_FIELD_NUMBER = 2;
    public static final int KEY_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int USAGE_FIELD_NUMBER = 4;
    private static final InterfaceC3475m0 usage_converter_ = new C10806c((byte) 0, 22);
    private int format_;
    private AbstractC3458i keyBytes_;
    private AbstractC3458i keyId_;
    private int usageMemoizedSerializedSize;
    private InterfaceC3471l0 usage_;

    static {
        C13158m c13158m = new C13158m();
        DEFAULT_INSTANCE = c13158m;
        AbstractC3455h0.m10574q(C13158m.class, c13158m);
    }

    public C13158m() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.keyId_ = c3454h;
        this.keyBytes_ = c3454h;
        this.usage_ = C3459i0.f19214e;
    }

    /* JADX INFO: renamed from: s */
    public static C13158m m22632s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13157l.f48378a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13158m();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\n\u0002\n\u0003\f\u0004,", new Object[]{"keyId_", "keyBytes_", "format_", "usage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13158m.class) {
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
    public final EnumC13159n m22633t() {
        EnumC13159n enumC13159n;
        int i11 = this.format_;
        if (i11 == 0) {
            enumC13159n = EnumC13159n.PK_FORMAT_UNSPECIFIED;
        } else if (i11 == 1) {
            enumC13159n = EnumC13159n.PK_FORMAT_SEC1_UNCOMPRESSED;
        } else if (i11 != 2) {
            enumC13159n = i11 != 3 ? null : EnumC13159n.PK_FORMAT_SPKI_DER;
        } else {
            enumC13159n = EnumC13159n.PK_FORMAT_X509_CERT_DER;
        }
        return enumC13159n == null ? EnumC13159n.UNRECOGNIZED : enumC13159n;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m22634u() {
        return this.keyBytes_;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3458i m22635v() {
        return this.keyId_;
    }

    /* JADX INFO: renamed from: w */
    public final C3479n0 m22636w() {
        return new C3479n0(this.usage_, usage_converter_);
    }
}
