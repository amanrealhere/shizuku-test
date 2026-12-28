package cz;

/* JADX INFO: renamed from: cz.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3589c {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    public static final C3587b Companion = new C3587b();
    private final int httpCode;

    EnumC3589c(int i11) {
        this.httpCode = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m10821a() {
        return this.httpCode;
    }
}
