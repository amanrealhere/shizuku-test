package com.samsung.android.sesl.visualeffect.utils;

import android.graphics.Color;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007J1\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ;\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/ColorUtil;", "", "<init>", "()V", "toHexString", "", WiggleAnimationConfig.KEY_COLORINT, "", "update", "originColor", "r", "", "g", "b", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)I", "a", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)I", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    public final String toHexString(int color) {
        String hexString = Integer.toHexString(color);
        AbstractC6405j.m14275c(hexString);
        String upperCase = AbstractC12165o.m21653H(hexString, 8, 'F').toUpperCase(Locale.ROOT);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        return "#".concat(upperCase);
    }

    public final int update(int originColor, Float r5, Float g11, Float b9) {
        return update(originColor, r5, g11, b9, null);
    }

    public final int update(int originColor, Float r5, Float g11, Float b9, Float a11) {
        Color colorValueOf = Color.valueOf(originColor);
        return Color.argb(a11 != null ? a11.floatValue() : colorValueOf.alpha(), r5 != null ? r5.floatValue() : colorValueOf.red(), g11 != null ? g11.floatValue() : colorValueOf.green(), b9 != null ? b9.floatValue() : colorValueOf.blue());
    }
}
