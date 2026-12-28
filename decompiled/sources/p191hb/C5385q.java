package p191hb;

/* JADX INFO: renamed from: hb.q */
/* JADX INFO: loaded from: classes.dex */
public final class C5385q extends AbstractC5389u {

    /* JADX INFO: renamed from: a */
    public final C5387s f24989a;

    /* JADX INFO: renamed from: b */
    public final float f24990b;

    /* JADX INFO: renamed from: c */
    public final float f24991c;

    public C5385q(C5387s c5387s, float f11, float f12) {
        this.f24989a = c5387s;
        this.f24990b = f11;
        this.f24991c = f12;
    }

    /* JADX INFO: renamed from: a */
    public final float m12905a() {
        C5387s c5387s = this.f24989a;
        return (float) Math.toDegrees(Math.atan((c5387s.f25000c - this.f24991c) / (c5387s.f24999b - this.f24990b)));
    }
}
