package com.samsung.android.spen.pen.setting.colorpalette;

import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003J\u001e\u0010\t\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0003R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "", "hsvColor", "", "<init>", "([F)V", WiggleAnimationConfig.KEY_COLORINT, "(Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;)V", "hsv", "setColor", "", "", "hue", "", "saturation", "value", "getColor", "out", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenHSVColor {
    private final float[] hsv;

    public SpenHSVColor(float[] fArr) {
        this.hsv = new float[]{0.0f, 0.0f, 0.0f};
        if (fArr != null) {
            setColor(fArr);
        }
    }

    public final boolean getColor(float[] out) {
        AbstractC6405j.m14278f(out, "out");
        if (out.length < 3) {
            return false;
        }
        System.arraycopy(this.hsv, 0, out, 0, 3);
        return true;
    }

    public final boolean setColor(float[] hsvColor) {
        AbstractC6405j.m14278f(hsvColor, "hsvColor");
        if (hsvColor.length < 3) {
            return false;
        }
        System.arraycopy(hsvColor, 0, this.hsv, 0, 3);
        return true;
    }

    public final void setColor(float hue, float saturation, float value) {
        float[] fArr = this.hsv;
        fArr[0] = hue;
        fArr[1] = saturation;
        fArr[2] = value;
    }

    public SpenHSVColor(SpenHSVColor color) {
        AbstractC6405j.m14278f(color, "color");
        float[] fArr = {0.0f, 0.0f, 0.0f};
        this.hsv = fArr;
        color.getColor(fArr);
    }
}
