package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/FrameRateStepper;", "", "baseStartTime", "", "<init>", "(F)V", "lastTime", "", "value", "elapsedTime", "getElapsedTime", "()F", "stepDeltaTime", "step", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class FrameRateStepper {
    private float elapsedTime;
    private long lastTime;

    public FrameRateStepper() {
        this(0.0f, 1, null);
    }

    public final float getElapsedTime() {
        return this.elapsedTime;
    }

    public final float step() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j11 = this.lastTime;
        float f11 = ((float) j11) > 0.0f ? (jUptimeMillis - j11) / 1000.0f : 0.0f;
        this.lastTime = jUptimeMillis;
        float f12 = this.elapsedTime;
        if (f11 > 0.021f) {
            f11 = 0.021f;
        }
        float f13 = f12 + f11;
        this.elapsedTime = f13;
        return f13;
    }

    public final float stepDeltaTime() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j11 = this.lastTime;
        float f11 = ((float) j11) > 0.0f ? (jUptimeMillis - j11) / 1000.0f : 0.0f;
        this.lastTime = jUptimeMillis;
        if (f11 > 0.021f) {
            return 0.021f;
        }
        return f11;
    }

    public FrameRateStepper(float f11) {
        this.elapsedTime = f11;
    }

    public /* synthetic */ FrameRateStepper(float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.0f : f11);
    }
}
