package p522w9;

/* JADX INFO: renamed from: w9.pb */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC11245pb implements InterfaceC11177m0 {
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

    EnumC11245pb(int i11) {
        this.zzl = i11;
    }

    @Override // p522w9.InterfaceC11177m0
    /* JADX INFO: renamed from: a */
    public final int mo20381a() {
        return this.zzl;
    }
}
