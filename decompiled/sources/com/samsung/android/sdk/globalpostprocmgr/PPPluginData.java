package com.samsung.android.sdk.globalpostprocmgr;

import android.content.ContentValues;

/* JADX INFO: loaded from: classes2.dex */
public class PPPluginData implements IGPPDBInterface.IPluginColumns {
    private String mDescription;
    private final long mId;
    private String mName;
    private int mType;
    private long mUpdateTime;
    private long mVersion;

    public PPPluginData(long j11, String str, int i11, String str2, long j12, long j13) {
        this.mId = j11;
        this.mName = str;
        this.mType = i11;
        this.mDescription = str2;
        this.mVersion = j12;
        this.mUpdateTime = j13;
    }

    public ContentValues getContentValue() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.mName);
        contentValues.put("type", Integer.valueOf(this.mType));
        contentValues.put("description", this.mDescription);
        contentValues.put("version", Long.valueOf(this.mVersion));
        contentValues.put("update_time", Long.valueOf(this.mUpdateTime));
        return contentValues;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getName() {
        return this.mName;
    }

    public int getType() {
        return this.mType;
    }

    public long getUpdateTime() {
        return this.mUpdateTime;
    }

    public long getVersion() {
        return this.mVersion;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setType(int i11) {
        this.mType = i11;
    }

    public void setUpdateTime(long j11) {
        this.mUpdateTime = j11;
    }

    public void setVersion(long j11) {
        this.mVersion = j11;
    }

    public String toString() {
        return "PPPluginData{mId=" + this.mId + ", mName='" + this.mName + "', mType=" + this.mType + ", mDescription='" + this.mDescription + "', mVersion=" + this.mVersion + ", mUpdateTime=" + this.mUpdateTime + '}';
    }
}
