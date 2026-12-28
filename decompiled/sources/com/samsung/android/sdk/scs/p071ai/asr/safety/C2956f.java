package com.samsung.android.sdk.scs.p071ai.asr.safety;

import java.util.function.BooleanSupplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.safety.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2956f implements BooleanSupplier {
    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        return WatchDogService.isWatching();
    }
}
