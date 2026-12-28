package com.samsung.android.sdk.globalpostprocmgr;

import android.content.ContentValues;

/* JADX INFO: loaded from: classes2.dex */
public class PPPipelineData implements IGPPDBInterface.IPipelineColumns {
    private long mId;
    private String mName;
    private String mPluginList;
    private int mPriority;
    private long mUpdateTime;
    private long mVersion;

    public PPPipelineData(long j11, String str, String str2, int i11, long j12, long j13) {
        this.mId = j11;
        this.mName = str;
        this.mPluginList = str2;
        this.mPriority = i11;
        this.mVersion = j12;
        this.mUpdateTime = j13;
    }

    public ContentValues getContentValue() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.mName);
        contentValues.put(IGPPDBInterface.IPipelineColumns.FIELD_PIPELINE_LIST, this.mPluginList);
        contentValues.put("priority", Integer.valueOf(this.mPriority));
        contentValues.put("version", Long.valueOf(this.mVersion));
        contentValues.put("update_time", Long.valueOf(this.mUpdateTime));
        return contentValues;
    }

    public long getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public String getPluginList() {
        return this.mPluginList;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public long getUpdateTime() {
        return this.mUpdateTime;
    }

    public long getVersion() {
        return this.mVersion;
    }

    public void setId(long j11) {
        this.mId = j11;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setPluginList(String str) {
        this.mPluginList = str;
    }

    public void setPriority(int i11) {
        this.mPriority = i11;
    }

    public void setUpdateTime(long j11) {
        this.mUpdateTime = j11;
    }

    public void setVersion(long j11) {
        this.mVersion = j11;
    }

    public String toString() {
        return "PPPipelineData{mId=" + this.mId + ", mName='" + this.mName + "', mPluginList='" + this.mPluginList + "', mPriority=" + this.mPriority + ", mVersion=" + this.mVersion + ", mUpdateTime=" + this.mUpdateTime + '}';
    }

    public PPPipelineData(String str, String str2, int i11, long j11, long j12) {
        this.mName = str;
        this.mPluginList = str2;
        this.mPriority = i11;
        this.mVersion = j11;
        this.mUpdateTime = j12;
    }
}
