package p467u2;

/* JADX INFO: renamed from: u2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10003d {

    /* JADX INFO: renamed from: a */
    public static final float f40934a;

    /* JADX INFO: renamed from: b */
    public static final float f40935b;

    /* JADX INFO: renamed from: c */
    public static final float f40936c;

    static {
        m19282a(0.0f);
        m19282a(0.5f);
        f40934a = 0.5f;
        m19282a(-1.0f);
        f40935b = -1.0f;
        m19282a(1.0f);
        f40936c = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static void m19282a(float f11) {
        if ((0.0f > f11 || f11 > 1.0f) && f11 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
