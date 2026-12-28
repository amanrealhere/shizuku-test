package x20;

/* JADX INFO: renamed from: x20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11603a {

    /* JADX INFO: renamed from: d */
    public static final C11603a f44936d = new C11603a(128, 11, 7, 32, 32, "faest_128s");

    /* JADX INFO: renamed from: e */
    public static final C11603a f44937e = new C11603a(128, 16, 8, 32, 32, "faest_128f");

    /* JADX INFO: renamed from: f */
    public static final C11603a f44938f = new C11603a(192, 16, 12, 48, 40, "faest_192s");

    /* JADX INFO: renamed from: g */
    public static final C11603a f44939g = new C11603a(192, 24, 8, 48, 40, "faest_192f");

    /* JADX INFO: renamed from: h */
    public static final C11603a f44940h = new C11603a(256, 22, 6, 48, 48, "faest_256s");

    /* JADX INFO: renamed from: i */
    public static final C11603a f44941i = new C11603a(256, 32, 8, 48, 48, "faest_256f");

    /* JADX INFO: renamed from: j */
    public static final C11603a f44942j = new C11603a(128, 11, 7, 32, 32, "faest_em_128s");

    /* JADX INFO: renamed from: k */
    public static final C11603a f44943k = new C11603a(128, 16, 8, 32, 32, "faest_em_128f");

    /* JADX INFO: renamed from: l */
    public static final C11603a f44944l = new C11603a(192, 16, 8, 48, 48, "faest_em_192s");

    /* JADX INFO: renamed from: m */
    public static final C11603a f44945m = new C11603a(192, 24, 8, 48, 48, "faest_em_192f");

    /* JADX INFO: renamed from: n */
    public static final C11603a f44946n = new C11603a(256, 22, 6, 64, 64, "faest_em_256s");

    /* JADX INFO: renamed from: o */
    public static final C11603a f44947o = new C11603a(256, 32, 8, 64, 64, "faest_em_256f");

    /* JADX INFO: renamed from: a */
    public final String f44948a;

    /* JADX INFO: renamed from: b */
    public final int f44949b;

    /* JADX INFO: renamed from: c */
    public final int f44950c;

    public C11603a(int i11, int i12, int i13, int i14, int i15, String str) {
        this.f44948a = str;
        int i16 = i11 - i13;
        int i17 = i16 % i12;
        int i18 = i16 / i12;
        this.f44949b = i14;
        this.f44950c = i15;
    }
}
