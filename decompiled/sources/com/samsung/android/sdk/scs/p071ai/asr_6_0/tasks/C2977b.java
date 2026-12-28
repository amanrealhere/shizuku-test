package com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.tasks.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2977b implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SttRecognitionTask.ListenerWrapper) obj).release();
    }
}
