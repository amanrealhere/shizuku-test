package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class IdleTask extends RecognitionTask<Boolean> {
    public IdleTask() {
        super("IdleTask");
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(this.TAG, "connected");
        complete(Boolean.TRUE);
    }
}
