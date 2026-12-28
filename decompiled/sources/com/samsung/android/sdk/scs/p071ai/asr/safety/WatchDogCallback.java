package com.samsung.android.sdk.scs.p071ai.asr.safety;

/* JADX INFO: loaded from: classes2.dex */
@FunctionalInterface
public interface WatchDogCallback {
    public static final WatchDogCallback doNothing = new C2953c();

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0() {
    }

    void onTimeoutDetected();
}
