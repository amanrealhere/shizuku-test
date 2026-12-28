package com.samsung.android.motionphoto.utils.p066ex;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/XMPInformation;", "", "primaryPadding", "", "motionphotoLength", "", "(IJ)V", "getMotionphotoLength", "()J", "setMotionphotoLength", "(J)V", "getPrimaryPadding", "()I", "setPrimaryPadding", "(I)V", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class XMPInformation {
    private long motionphotoLength;
    private int primaryPadding;

    public XMPInformation(int i11, long j11) {
        this.primaryPadding = i11;
        this.motionphotoLength = j11;
    }

    public final long getMotionphotoLength() {
        return this.motionphotoLength;
    }

    public final int getPrimaryPadding() {
        return this.primaryPadding;
    }

    public final void setMotionphotoLength(long j11) {
        this.motionphotoLength = j11;
    }

    public final void setPrimaryPadding(int i11) {
        this.primaryPadding = i11;
    }
}
