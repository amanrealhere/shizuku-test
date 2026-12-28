package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.tasks.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2964c implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SttRecognitionTask.ListenerWrapper) obj).release();
    }
}
