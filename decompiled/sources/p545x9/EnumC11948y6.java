package p545x9;

/* JADX INFO: renamed from: x9.y6 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC11948y6 implements InterfaceC11665b {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int zzl;

    EnumC11948y6(int i11) {
        this.zzl = i11;
    }

    @Override // p545x9.InterfaceC11665b
    /* JADX INFO: renamed from: a */
    public final int mo20952a() {
        return this.zzl;
    }
}
