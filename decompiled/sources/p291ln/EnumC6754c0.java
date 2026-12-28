package p291ln;

import com.google.protobuf.InterfaceC1988t6;

/* JADX INFO: renamed from: ln.c0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6754c0 implements InterfaceC1988t6 {
    EDITING(1),
    UPSCALING(2),
    SCRIBBLING(4),
    PORTRAIT(5),
    DRAWING(6),
    SKETCH_GUIDED_EDITING(10),
    SKETCH_TO_IMAGE(11),
    CANCEL(3),
    TYPE_NOT_SET(0);

    private final int value;

    EnumC6754c0(int i11) {
        this.value = i11;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
