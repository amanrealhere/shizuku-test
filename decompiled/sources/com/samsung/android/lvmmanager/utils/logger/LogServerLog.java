package com.samsung.android.lvmmanager.utils.logger;

import com.samsung.android.lvmmanager.utils.JSONUtil;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LogServerLog extends LogItemTemplate {
    private static final int PARAMS_CNT = 1;
    private static final String TAG = "LogServerLog";
    private long serverExecutionDuration;
    private String serverLog;
    private long serverUploadDuration;

    public class NetworkLatency {
        public long downloadDuration;
        public long networkLatency;
        public long uploadDuration;

        public NetworkLatency(long networkLatency, long uploadDuration, long downloadDuration) {
            this.networkLatency = networkLatency;
            this.uploadDuration = uploadDuration;
            this.downloadDuration = downloadDuration;
        }
    }

    public LogServerLog() {
        this.visible = false;
    }

    private void parseLog(String serverLog) {
        if (StringUtil.isNullOrEmpty(serverLog)) {
            LogFilter.m8460i(TAG, "@parseLog, server log is null or empty");
            return;
        }
        JSONObject jsonObject = JSONUtil.getJsonObject(serverLog);
        this.serverExecutionDuration = JSONUtil.getLongFromJson(jsonObject, "scsServerLatency");
        this.serverUploadDuration = JSONUtil.getLongFromJson(jsonObject, "dataReceivedElapsedTime");
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public String getFormat() {
        return "Server log:" + System.lineSeparator() + " %s";
    }

    public NetworkLatency getNetworkLatency(long serverToLvmTime, long lvmToServerTime) {
        long j11 = (serverToLvmTime - lvmToServerTime) - this.serverExecutionDuration;
        long j12 = this.serverUploadDuration;
        return new NetworkLatency(j11, j12, j11 - j12);
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public int getParamCount() {
        return 1;
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public Object[] getParams() {
        return new Object[]{this.serverLog};
    }

    public long getServerExecutionDuration() {
        return this.serverExecutionDuration;
    }

    @Override // com.samsung.android.lvmmanager.utils.logger.LogItemTemplate
    public void interpretParams(Object... params) {
        String str = (String) params[0];
        this.serverLog = str;
        parseLog(str);
    }
}
