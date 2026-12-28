package androidx.core.widget;

/* JADX INFO: renamed from: androidx.core.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0303a {

    /* JADX INFO: renamed from: a */
    public int f1506a;

    /* JADX INFO: renamed from: b */
    public int f1507b;

    /* JADX INFO: renamed from: c */
    public float f1508c;

    /* JADX INFO: renamed from: d */
    public float f1509d;

    /* JADX INFO: renamed from: e */
    public long f1510e;

    /* JADX INFO: renamed from: f */
    public long f1511f;

    /* JADX INFO: renamed from: g */
    public long f1512g;

    /* JADX INFO: renamed from: h */
    public float f1513h;

    /* JADX INFO: renamed from: i */
    public int f1514i;

    /* JADX INFO: renamed from: a */
    public final float m849a(long j11) {
        long j12 = this.f1510e;
        if (j11 < j12) {
            return 0.0f;
        }
        long j13 = this.f1512g;
        if (j13 < 0 || j11 < j13) {
            return ViewOnTouchListenerC0309d.m855b((j11 - j12) / this.f1506a, 0.0f, 1.0f) * 0.5f;
        }
        float f11 = this.f1513h;
        return (ViewOnTouchListenerC0309d.m855b((j11 - j13) / this.f1514i, 0.0f, 1.0f) * f11) + (1.0f - f11);
    }
}
