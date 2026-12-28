package com.samsung.android.lvmmanager.p065ai.runnable;

import com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestRunnable implements Runnable {
    private ConnectorSource mConnectorSource;

    public RequestRunnable(ConnectorSource connectorSource) {
        this.mConnectorSource = connectorSource;
    }

    public void cancel() {
        this.mConnectorSource.cancel();
    }
}
