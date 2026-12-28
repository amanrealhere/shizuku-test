package com.samsung.android.lvmmanager.utils.logger;

/* JADX INFO: loaded from: classes.dex */
public class LogServerExecutionDuration extends LogItemTemplate {
    private static final int PARAMS_CNT = 1;
    private static final String TAG = "LogServerExecutionDuration";
    private String duration;

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public String getFormat() {
        return "Server Execution Duration: %s ms";
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public int getParamCount() {
        return 1;
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public Object[] getParams() {
        return new Object[]{this.duration};
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public void interpretParams(Object... params) {
        this.duration = this.numberFormat.format(((Long) params[0]).longValue());
    }
}
