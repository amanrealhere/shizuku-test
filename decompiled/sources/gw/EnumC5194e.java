package gw;

/* JADX INFO: renamed from: gw.e */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5194e {
    NON_STABLE_DECLARED(false, false),
    STABLE_DECLARED(true, false),
    NON_STABLE_SYNTHESIZED(false, true),
    STABLE_SYNTHESIZED(true, true);

    public final boolean isStable;
    public final boolean isSynthesized;

    EnumC5194e(boolean z9, boolean z11) {
        this.isStable = z9;
        this.isSynthesized = z11;
    }
}
