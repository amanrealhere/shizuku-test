package com.samsung.android.lvmmanager.p065ai.connector;

import android.content.Context;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;

/* JADX INFO: loaded from: classes.dex */
public interface ConnectorSource {
    void cancel();

    void request(Context context, AIDelegate.REQ_TYPE reqType, AIDelegate.RequestContent mutableContent, AIDelegate.Callback callback);

    void setTimeoutTime(int ms2);
}
