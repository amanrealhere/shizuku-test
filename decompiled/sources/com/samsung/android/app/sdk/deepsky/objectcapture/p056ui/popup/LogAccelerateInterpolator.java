package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.view.animation.Interpolator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/LogAccelerateInterpolator;", "Landroid/view/animation/Interpolator;", "<init>", "()V", "base", "", "logScale", "", "computeLog", "t", "getInterpolation", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LogAccelerateInterpolator implements Interpolator {
    private static final String TAG = "LogAccelerateInterpolator";
    private final int base = 100;
    private final float logScale = 1.0f / computeLog(1.0f, 100);

    private final float computeLog(float t5, int base) {
        return (float) (((double) 1) - Math.pow(base, -t5));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float t5) {
        float f11 = 1;
        return f11 - (computeLog(f11 - t5, this.base) * this.logScale);
    }
}
