package p616zn;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p088d9.C3977g;

/* JADX INFO: renamed from: zn.n */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC13159n implements InterfaceC3463j0 {
    PK_FORMAT_UNSPECIFIED(0),
    PK_FORMAT_SEC1_UNCOMPRESSED(1),
    PK_FORMAT_X509_CERT_DER(2),
    PK_FORMAT_SPKI_DER(3),
    UNRECOGNIZED(-1);

    public static final int PK_FORMAT_SEC1_UNCOMPRESSED_VALUE = 1;
    public static final int PK_FORMAT_SPKI_DER_VALUE = 3;
    public static final int PK_FORMAT_UNSPECIFIED_VALUE = 0;
    public static final int PK_FORMAT_X509_CERT_DER_VALUE = 2;
    private static final InterfaceC3467k0 internalValueMap = new C3977g(23);
    private final int value;

    EnumC13159n(int i11) {
        this.value = i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3463j0
    /* JADX INFO: renamed from: a */
    public final int mo2163a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
