package p044c4;

/* JADX INFO: renamed from: c4.j */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1539j {
    TOP(false, 0.0f),
    BOTTOM(true, 180.0f);

    private final boolean mCanUseExtendedGradient;
    private final float mRotationDegrees;

    EnumC1539j(boolean z9, float f11) {
        this.mCanUseExtendedGradient = z9;
        this.mRotationDegrees = f11;
    }

    /* JADX INFO: renamed from: a */
    public final float m3417a() {
        return this.mRotationDegrees;
    }
}
