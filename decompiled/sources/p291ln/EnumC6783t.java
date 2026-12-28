package p291ln;

import com.google.protobuf.InterfaceC1762a9;
import com.google.protobuf.InterfaceC2000u6;
import p191hb.C5374f;

/* JADX INFO: renamed from: ln.t */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6783t implements InterfaceC1762a9 {
    IN_DETAIL(0),
    BRIEFLY(1),
    UNRECOGNIZED(-1);

    public static final int BRIEFLY_VALUE = 1;
    public static final int IN_DETAIL_VALUE = 0;
    private final int value;
    private static final InterfaceC2000u6 internalValueMap = new C5374f(10);
    private static final EnumC6783t[] VALUES = values();

    EnumC6783t(int i11) {
        this.value = i11;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
