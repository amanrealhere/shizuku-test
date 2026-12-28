package com.samsung.android.sdk.globalpostprocmgr;

import android.os.Bundle;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public interface IGPPProcessingListener {
    void onTaskCompleted(Message message);

    void onTaskError();

    void onTaskProcessing(int i11, int i12);

    void onTaskRejected();

    void onTaskStopped();

    void onTaskSubmitted(Bundle bundle);
}
