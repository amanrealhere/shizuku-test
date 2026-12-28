package p312n1;

/* JADX INFO: renamed from: n1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7442e {

    /* JADX INFO: renamed from: a */
    public static final float[] f31142a;

    /* JADX INFO: renamed from: b */
    public static final float[] f31143b;

    /* JADX INFO: renamed from: c */
    public static final C7455r f31144c;

    /* JADX INFO: renamed from: d */
    public static final C7455r f31145d;

    /* JADX INFO: renamed from: e */
    public static final C7455r f31146e;

    /* JADX INFO: renamed from: f */
    public static final C7455r f31147f;

    /* JADX INFO: renamed from: g */
    public static final C7455r f31148g;

    /* JADX INFO: renamed from: h */
    public static final C7455r f31149h;

    /* JADX INFO: renamed from: i */
    public static final C7455r f31150i;

    /* JADX INFO: renamed from: j */
    public static final C7455r f31151j;

    /* JADX INFO: renamed from: k */
    public static final C7455r f31152k;

    /* JADX INFO: renamed from: l */
    public static final C7455r f31153l;

    /* JADX INFO: renamed from: m */
    public static final C7455r f31154m;

    /* JADX INFO: renamed from: n */
    public static final C7455r f31155n;

    /* JADX INFO: renamed from: o */
    public static final C7455r f31156o;

    /* JADX INFO: renamed from: p */
    public static final C7455r f31157p;

    /* JADX INFO: renamed from: q */
    public static final C7449l f31158q;

    /* JADX INFO: renamed from: r */
    public static final C7449l f31159r;

    /* JADX INFO: renamed from: s */
    public static final C7455r f31160s;

    /* JADX INFO: renamed from: t */
    public static final C7450m f31161t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC7440c[] f31162u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f31142a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f31143b = fArr2;
        C7456s c7456s = new C7456s(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C7456s c7456s2 = new C7456s(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C7457t c7457t = AbstractC7448k.f31174d;
        C7455r c7455r = new C7455r("sRGB IEC61966-2.1", fArr, c7457t, c7456s, 0);
        f31144c = c7455r;
        C7455r c7455r2 = new C7455r("sRGB IEC61966-2.1 (Linear)", fArr, c7457t, 1.0d, 0.0f, 1.0f, 1);
        f31145d = c7455r2;
        C7455r c7455r3 = new C7455r("scRGB-nl IEC 61966-2-2:2003", fArr, c7457t, null, new C7441d(0), new C7441d(1), -0.799f, 2.399f, c7456s, 2);
        f31146e = c7455r3;
        C7455r c7455r4 = new C7455r("scRGB IEC 61966-2-2:2003", fArr, c7457t, 1.0d, -0.5f, 7.499f, 3);
        f31147f = c7455r4;
        C7455r c7455r5 = new C7455r("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c7457t, new C7456s(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f31148g = c7455r5;
        C7455r c7455r6 = new C7455r("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c7457t, new C7456s(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f31149h = c7455r6;
        C7455r c7455r7 = new C7455r("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C7457t(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f31150i = c7455r7;
        C7455r c7455r8 = new C7455r("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c7457t, c7456s, 7);
        f31151j = c7455r8;
        C7455r c7455r9 = new C7455r("NTSC (1953)", fArr2, AbstractC7448k.f31171a, new C7456s(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f31152k = c7455r9;
        C7455r c7455r10 = new C7455r("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c7457t, new C7456s(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f31153l = c7455r10;
        C7455r c7455r11 = new C7455r("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c7457t, 2.2d, 0.0f, 1.0f, 10);
        f31154m = c7455r11;
        C7455r c7455r12 = new C7455r("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC7448k.f31172b, new C7456s(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f31155n = c7455r12;
        C7457t c7457t2 = AbstractC7448k.f31173c;
        C7455r c7455r13 = new C7455r("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c7457t2, 1.0d, -65504.0f, 65504.0f, 12);
        f31156o = c7455r13;
        C7455r c7455r14 = new C7455r("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c7457t2, 1.0d, -65504.0f, 65504.0f, 13);
        f31157p = c7455r14;
        C7449l c7449l = new C7449l(AbstractC7439b.f31134b, "Generic XYZ", 14, 1);
        f31158q = c7449l;
        long j11 = AbstractC7439b.f31135c;
        C7449l c7449l2 = new C7449l(j11, "Generic L*a*b*", 15, 0);
        f31159r = c7449l2;
        C7455r c7455r15 = new C7455r("None", fArr, c7457t, c7456s2, 16);
        f31160s = c7455r15;
        C7450m c7450m = new C7450m(17, j11, "Oklab");
        f31161t = c7450m;
        f31162u = new AbstractC7440c[]{c7455r, c7455r2, c7455r3, c7455r4, c7455r5, c7455r6, c7455r7, c7455r8, c7455r9, c7455r10, c7455r11, c7455r12, c7455r13, c7455r14, c7449l, c7449l2, c7455r15, c7450m};
    }
}
