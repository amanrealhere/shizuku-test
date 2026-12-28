package p616zn;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p457t9.C9781v;

/* JADX INFO: renamed from: zn.e */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC13150e implements InterfaceC3463j0 {
    ATTESTATION_MODE_UNSPECIFIED(0),
    ATTESTATION_MODE_ATTESTED(1),
    ATTESTATION_MODE_UNATTESTED(2),
    UNRECOGNIZED(-1);

    public static final int ATTESTATION_MODE_ATTESTED_VALUE = 1;
    public static final int ATTESTATION_MODE_UNATTESTED_VALUE = 2;
    public static final int ATTESTATION_MODE_UNSPECIFIED_VALUE = 0;
    private static final InterfaceC3467k0 internalValueMap = new C9781v();
    private final int value;

    EnumC13150e(int i11) {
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
