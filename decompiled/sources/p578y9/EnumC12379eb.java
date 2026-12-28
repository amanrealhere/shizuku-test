package p578y9;

/* JADX INFO: renamed from: y9.eb */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC12379eb implements InterfaceC12332c0 {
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

    EnumC12379eb(int i11) {
        this.zzl = i11;
    }

    @Override // p578y9.InterfaceC12332c0
    /* JADX INFO: renamed from: a */
    public final int mo21860a() {
        return this.zzl;
    }
}
