package com.samsung.android.view.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public class ElasticCustom implements Interpolator {
    private float amplitude;
    private float period;

    public ElasticCustom() {
        this.amplitude = 1.0f;
        this.period = 0.2f;
    }

    private float out(float f11, float f12, float f13) {
        float fAsin;
        if (f11 == 0.0f) {
            return 0.0f;
        }
        if (f11 >= 1.0f) {
            return 1.0f;
        }
        if (f13 == 0.0f) {
            f13 = 0.3f;
        }
        if (f12 == 0.0f || f12 < 1.0f) {
            fAsin = f13 / 4.0f;
            f12 = 1.0f;
        } else {
            fAsin = (float) (Math.asin(1.0f / f12) * (((double) f13) / 6.283185307179586d));
        }
        return (float) ((Math.sin((((double) (f11 - fAsin)) * 6.283185307179586d) / ((double) f13)) * Math.pow(2.0d, (-10.0f) * f11) * ((double) f12)) + 1.0d);
    }

    public float getAmplitude() {
        return this.amplitude;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        return out(f11, this.amplitude, this.period);
    }

    public float getPeriod() {
        return this.period;
    }

    public void setAmplitude(float f11) {
        this.amplitude = f11;
    }

    public void setPeriod(float f11) {
        this.period = f11;
    }

    public ElasticCustom(float f11, float f12) {
        this.amplitude = f11;
        this.period = f12;
    }
}
