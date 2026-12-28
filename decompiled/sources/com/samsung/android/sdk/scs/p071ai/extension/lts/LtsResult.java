package com.samsung.android.sdk.scs.p071ai.extension.lts;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.Result;

/* JADX INFO: loaded from: classes2.dex */
public class LtsResult {
    private String content;
    private boolean isSuccess;
    private int progressCount;
    private int progressRate;
    private Task<Result> task;
    private int tokenCount;
    private int totalCount;

    public LtsResult(String str, boolean z9) {
        this.progressCount = 0;
        this.totalCount = 0;
        this.progressRate = 0;
        this.tokenCount = 0;
        this.task = null;
        this.content = str;
        this.isSuccess = z9;
    }

    public String getContent() {
        return this.content;
    }

    public int getProgressCount() {
        return this.progressCount;
    }

    public int getProgressRate() {
        return this.progressRate;
    }

    public Task<Result> getTask() {
        return this.task;
    }

    public int getTokenCount() {
        return this.tokenCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void increaseRepeatCount() {
        int i11 = this.progressCount + 1;
        this.progressCount = i11;
        int i12 = this.totalCount;
        this.progressRate = i12 == 0 ? 100 : (int) ((i11 / i12) * 100.0f);
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setProgressRate(int i11) {
        this.progressRate = i11;
    }

    public void setSuccess(boolean z9) {
        this.isSuccess = z9;
    }

    public void setTask(Task<Result> task) {
        this.task = task;
    }

    public void setTokenCount(int i11) {
        this.tokenCount = i11;
    }

    public void setTotalCount(int i11) {
        this.totalCount = i11;
    }

    public LtsResult(int i11, String str, boolean z9) {
        this.progressCount = 0;
        this.progressRate = 0;
        this.tokenCount = 0;
        this.task = null;
        this.content = str;
        this.isSuccess = z9;
        this.totalCount = i11;
    }
}
