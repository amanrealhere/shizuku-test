package p578y9;

/* JADX INFO: renamed from: y9.te */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC12651te implements InterfaceC12332c0 {
    TYPE_UNKNOWN(0),
    LATIN(1),
    LATIN_AND_CHINESE(2),
    LATIN_AND_DEVANAGARI(3),
    LATIN_AND_JAPANESE(4),
    LATIN_AND_KOREAN(5),
    CREDIT_CARD(6),
    DOCUMENT(7),
    PIXEL_AI(8);

    private final int zzk;

    EnumC12651te(int i11) {
        this.zzk = i11;
    }

    @Override // p578y9.InterfaceC12332c0
    /* JADX INFO: renamed from: a */
    public final int mo21860a() {
        return this.zzk;
    }
}
