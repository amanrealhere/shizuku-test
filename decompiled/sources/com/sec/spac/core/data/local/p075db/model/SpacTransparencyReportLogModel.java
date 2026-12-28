package com.sec.spac.core.data.local.p075db.model;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b.\b\u0081\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J¢\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0011HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017¨\u0006?"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/SpacTransparencyReportLogModel;", "", "requestId", "", "createdAtEpochMillis", "", "completedAtEpochMillis", "operation", "workloadType", "model", "stream", "", "executionEnvironment", "inputJson", "inferenceParametersJson", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "errorCode", "", "errorMessage", "attestationsJson", "<init>", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getCreatedAtEpochMillis", "()J", "getCompletedAtEpochMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOperation", "getWorkloadType", "getModel", "getStream", "()Z", "getExecutionEnvironment", "getInputJson", "getInferenceParametersJson", ScpmApiContract.Method.GET_STATUS, "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorMessage", "getAttestationsJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/sec/spac/core/data/local/db/model/SpacTransparencyReportLogModel;", "equals", "other", "hashCode", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpacTransparencyReportLogModel {
    private final String attestationsJson;
    private final Long completedAtEpochMillis;
    private final long createdAtEpochMillis;
    private final Integer errorCode;
    private final String errorMessage;
    private final String executionEnvironment;
    private final String inferenceParametersJson;
    private final String inputJson;
    private final String model;
    private final String operation;
    private final String requestId;
    private final String status;
    private final boolean stream;
    private final String workloadType;

    public SpacTransparencyReportLogModel(String requestId, long j11, Long l11, String operation, String workloadType, String str, boolean z9, String executionEnvironment, String inputJson, String inferenceParametersJson, String status, Integer num, String str2, String attestationsJson) {
        AbstractC6405j.m14278f(requestId, "requestId");
        AbstractC6405j.m14278f(operation, "operation");
        AbstractC6405j.m14278f(workloadType, "workloadType");
        AbstractC6405j.m14278f(executionEnvironment, "executionEnvironment");
        AbstractC6405j.m14278f(inputJson, "inputJson");
        AbstractC6405j.m14278f(inferenceParametersJson, "inferenceParametersJson");
        AbstractC6405j.m14278f(status, "status");
        AbstractC6405j.m14278f(attestationsJson, "attestationsJson");
        this.requestId = requestId;
        this.createdAtEpochMillis = j11;
        this.completedAtEpochMillis = l11;
        this.operation = operation;
        this.workloadType = workloadType;
        this.model = str;
        this.stream = z9;
        this.executionEnvironment = executionEnvironment;
        this.inputJson = inputJson;
        this.inferenceParametersJson = inferenceParametersJson;
        this.status = status;
        this.errorCode = num;
        this.errorMessage = str2;
        this.attestationsJson = attestationsJson;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInferenceParametersJson() {
        return this.inferenceParametersJson;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAttestationsJson() {
        return this.attestationsJson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCompletedAtEpochMillis() {
        return this.completedAtEpochMillis;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWorkloadType() {
        return this.workloadType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getStream() {
        return this.stream;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExecutionEnvironment() {
        return this.executionEnvironment;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInputJson() {
        return this.inputJson;
    }

    public final SpacTransparencyReportLogModel copy(String requestId, long createdAtEpochMillis, Long completedAtEpochMillis, String operation, String workloadType, String model, boolean stream, String executionEnvironment, String inputJson, String inferenceParametersJson, String status, Integer errorCode, String errorMessage, String attestationsJson) {
        AbstractC6405j.m14278f(requestId, "requestId");
        AbstractC6405j.m14278f(operation, "operation");
        AbstractC6405j.m14278f(workloadType, "workloadType");
        AbstractC6405j.m14278f(executionEnvironment, "executionEnvironment");
        AbstractC6405j.m14278f(inputJson, "inputJson");
        AbstractC6405j.m14278f(inferenceParametersJson, "inferenceParametersJson");
        AbstractC6405j.m14278f(status, "status");
        AbstractC6405j.m14278f(attestationsJson, "attestationsJson");
        return new SpacTransparencyReportLogModel(requestId, createdAtEpochMillis, completedAtEpochMillis, operation, workloadType, model, stream, executionEnvironment, inputJson, inferenceParametersJson, status, errorCode, errorMessage, attestationsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpacTransparencyReportLogModel)) {
            return false;
        }
        SpacTransparencyReportLogModel spacTransparencyReportLogModel = (SpacTransparencyReportLogModel) other;
        return AbstractC6405j.m14274b(this.requestId, spacTransparencyReportLogModel.requestId) && this.createdAtEpochMillis == spacTransparencyReportLogModel.createdAtEpochMillis && AbstractC6405j.m14274b(this.completedAtEpochMillis, spacTransparencyReportLogModel.completedAtEpochMillis) && AbstractC6405j.m14274b(this.operation, spacTransparencyReportLogModel.operation) && AbstractC6405j.m14274b(this.workloadType, spacTransparencyReportLogModel.workloadType) && AbstractC6405j.m14274b(this.model, spacTransparencyReportLogModel.model) && this.stream == spacTransparencyReportLogModel.stream && AbstractC6405j.m14274b(this.executionEnvironment, spacTransparencyReportLogModel.executionEnvironment) && AbstractC6405j.m14274b(this.inputJson, spacTransparencyReportLogModel.inputJson) && AbstractC6405j.m14274b(this.inferenceParametersJson, spacTransparencyReportLogModel.inferenceParametersJson) && AbstractC6405j.m14274b(this.status, spacTransparencyReportLogModel.status) && AbstractC6405j.m14274b(this.errorCode, spacTransparencyReportLogModel.errorCode) && AbstractC6405j.m14274b(this.errorMessage, spacTransparencyReportLogModel.errorMessage) && AbstractC6405j.m14274b(this.attestationsJson, spacTransparencyReportLogModel.attestationsJson);
    }

    public final String getAttestationsJson() {
        return this.attestationsJson;
    }

    public final Long getCompletedAtEpochMillis() {
        return this.completedAtEpochMillis;
    }

    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getExecutionEnvironment() {
        return this.executionEnvironment;
    }

    public final String getInferenceParametersJson() {
        return this.inferenceParametersJson;
    }

    public final String getInputJson() {
        return this.inputJson;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getStream() {
        return this.stream;
    }

    public final String getWorkloadType() {
        return this.workloadType;
    }

    public int hashCode() {
        int iM153e = AbstractC0073a.m153e(this.requestId.hashCode() * 31, this.createdAtEpochMillis, 31);
        Long l11 = this.completedAtEpochMillis;
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c((iM153e + (l11 == null ? 0 : l11.hashCode())) * 31, 31, this.operation), 31, this.workloadType);
        String str = this.model;
        int iM14159c2 = AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m151c((iM14159c + (str == null ? 0 : str.hashCode())) * 31, 31, this.stream), 31, this.executionEnvironment), 31, this.inputJson), 31, this.inferenceParametersJson), 31, this.status);
        Integer num = this.errorCode;
        int iHashCode = (iM14159c2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.errorMessage;
        return this.attestationsJson.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.requestId;
        long j11 = this.createdAtEpochMillis;
        Long l11 = this.completedAtEpochMillis;
        String str2 = this.operation;
        String str3 = this.workloadType;
        String str4 = this.model;
        boolean z9 = this.stream;
        String str5 = this.executionEnvironment;
        String str6 = this.inputJson;
        String str7 = this.inferenceParametersJson;
        String str8 = this.status;
        Integer num = this.errorCode;
        String str9 = this.errorMessage;
        String str10 = this.attestationsJson;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("SpacTransparencyReportLogModel(requestId=", str, ", createdAtEpochMillis=", j11);
        sbM19445k.append(", completedAtEpochMillis=");
        sbM19445k.append(l11);
        sbM19445k.append(", operation=");
        sbM19445k.append(str2);
        AbstractC0073a.m146B(sbM19445k, ", workloadType=", str3, ", model=", str4);
        sbM19445k.append(", stream=");
        sbM19445k.append(z9);
        sbM19445k.append(", executionEnvironment=");
        sbM19445k.append(str5);
        AbstractC0073a.m146B(sbM19445k, ", inputJson=", str6, ", inferenceParametersJson=", str7);
        sbM19445k.append(", status=");
        sbM19445k.append(str8);
        sbM19445k.append(", errorCode=");
        sbM19445k.append(num);
        AbstractC0073a.m146B(sbM19445k, ", errorMessage=", str9, ", attestationsJson=", str10);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
