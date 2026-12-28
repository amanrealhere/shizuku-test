package p291ln;

import com.google.protobuf.InterfaceC1762a9;
import com.google.protobuf.InterfaceC2000u6;
import p088d9.C3977g;

/* JADX INFO: renamed from: ln.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6753c implements InterfaceC1762a9 {
    ADD(0),
    APPEND(1),
    REMOVE(2),
    UNRECOGNIZED(-1);

    public static final int ADD_VALUE = 0;
    public static final int APPEND_VALUE = 1;
    public static final int REMOVE_VALUE = 2;
    private final int value;
    private static final InterfaceC2000u6 internalValueMap = new C3977g(10);
    private static final EnumC6753c[] VALUES = values();

    EnumC6753c(int i11) {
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
