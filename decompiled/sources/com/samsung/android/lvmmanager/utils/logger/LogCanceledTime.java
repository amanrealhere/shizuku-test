package com.samsung.android.lvmmanager.utils.logger;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class LogCanceledTime extends LogItemTemplate {
    private static final int PARAMS_CNT = 1;
    private static final String TAG = "LogCanceledTime";
    private String cancelAt;

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public String getFormat() {
        return "Task Canceled at: %s";
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public int getParamCount() {
        return 1;
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public Object[] getParams() {
        return new Object[]{this.cancelAt};
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public void interpretParams(Object... params) {
        this.cancelAt = this.dateFormat.format(new Date(((Long) params[0]).longValue()));
    }
}
