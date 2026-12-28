package com.samsung.android.sdk.globalpostprocmgr;

import android.content.ContentValues;

/* JADX INFO: loaded from: classes2.dex */
public class PPRequestQueueData implements IGPPDBInterface.IRequestQueue {
    private long mDateTime;
    private String mFilePath;
    private long mId;
    private long mMediaID;
    private String mPipelineName;
    private int mPriority;
    private long mSecMediaID;
    private int mStatus;
    private long mUpdateTime;

    public PPRequestQueueData(long j11, String str, String str2, long j12, long j13, int i11, long j14, int i12, long j15) {
        this.mId = j11;
        this.mPipelineName = str;
        this.mFilePath = str2;
        this.mSecMediaID = j12;
        this.mMediaID = j13;
        this.mPriority = i11;
        this.mDateTime = j14;
        this.mStatus = i12;
        this.mUpdateTime = j15;
    }

    public ContentValues getContentValue() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_PIPELINE_NAME, this.mPipelineName);
        contentValues.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_FILE_PATH, this.mFilePath);
        contentValues.put("sec_media_id", Long.valueOf(this.mSecMediaID));
        contentValues.put("media_id", Long.valueOf(this.mMediaID));
        contentValues.put("priority", Integer.valueOf(this.mPriority));
        contentValues.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME, Long.valueOf(this.mDateTime));
        contentValues.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, Integer.valueOf(this.mStatus));
        contentValues.put("update_time", Long.valueOf(this.mUpdateTime));
        return contentValues;
    }

    public long getDateTime() {
        return this.mDateTime;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public long getId() {
        return this.mId;
    }

    public long getMediaID() {
        return this.mMediaID;
    }

    public String getPipelineName() {
        return this.mPipelineName;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public long getSecMediaID() {
        return this.mSecMediaID;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public long getUpdateTime() {
        return this.mUpdateTime;
    }

    public void setDateTime(long j11) {
        this.mDateTime = j11;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public void setId(long j11) {
        this.mId = j11;
    }

    public void setMediaID(long j11) {
        this.mMediaID = j11;
    }

    public void setPipelineName(String str) {
        this.mPipelineName = str;
    }

    public void setPriority(int i11) {
        this.mPriority = i11;
    }

    public void setSecMediaID(long j11) {
        this.mSecMediaID = j11;
    }

    public void setStatus(int i11) {
        this.mStatus = i11;
    }

    public void setUpdateTime(long j11) {
        this.mUpdateTime = j11;
    }

    public String toString() {
        return "PPRequestQueueData{mId=" + this.mId + ", mPipelineName='" + this.mPipelineName + "', mFilePath='" + this.mFilePath + "', mSecMediaID=" + this.mSecMediaID + ", mMediaID=" + this.mMediaID + ", mPriority=" + this.mPriority + ", mDateTime=" + this.mDateTime + ", mStatus=" + this.mStatus + ", mUpdateTime=" + this.mUpdateTime + '}';
    }
}
