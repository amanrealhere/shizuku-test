package com.samsung.android.sdk.scs.p071ai.asr;

/* JADX INFO: loaded from: classes2.dex */
public class AudioInfo {
    public static final long DURATION_STREAMING = -1;
    private long durationMillis = -1;

    public long getDurationMillis() {
        return this.durationMillis;
    }

    public AudioInfo setDurationMillis(long j11) {
        if (j11 < -1) {
            throw new IllegalArgumentException("durationMillis must be -1 or greater");
        }
        this.durationMillis = j11;
        return this;
    }
}
