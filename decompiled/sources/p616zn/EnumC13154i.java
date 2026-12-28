package p616zn;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p500v9.C10736h;

/* JADX INFO: renamed from: zn.i */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC13154i implements InterfaceC3463j0 {
    KEY_USE_UNSPECIFIED(0),
    KEY_USE_ENCAPSULATION(1),
    KEY_USE_SIGNING(2),
    UNRECOGNIZED(-1);

    public static final int KEY_USE_ENCAPSULATION_VALUE = 1;
    public static final int KEY_USE_SIGNING_VALUE = 2;
    public static final int KEY_USE_UNSPECIFIED_VALUE = 0;
    private static final InterfaceC3467k0 internalValueMap = new C10736h(22);
    private final int value;

    EnumC13154i(int i11) {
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
