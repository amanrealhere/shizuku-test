package com.samsung.android.sdk.scs.p071ai.language.spac.common;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacComputeOptions {
    private final boolean allowComputeNodeAffinity;

    public static final class Builder {
        private boolean value;

        public Builder allowComputeNodeAffinity(boolean z9) {
            this.value = z9;
            return this;
        }

        public SpacComputeOptions build() {
            return new SpacComputeOptions(0, this.value);
        }
    }

    public /* synthetic */ SpacComputeOptions(int i11, boolean z9) {
        this(z9);
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean allowComputeNodeAffinity() {
        return this.allowComputeNodeAffinity;
    }

    private SpacComputeOptions(boolean z9) {
        this.allowComputeNodeAffinity = z9;
    }
}
