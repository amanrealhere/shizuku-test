package com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class IdleTask extends RecognitionTask<Boolean> {
    private static final String TAG = "IdleTask";

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.d(TAG, "connected");
        complete(Boolean.TRUE);
    }
}
