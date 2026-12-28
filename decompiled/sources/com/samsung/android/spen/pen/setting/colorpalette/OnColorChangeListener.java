package com.samsung.android.spen.pen.setting.colorpalette;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/OnColorChangeListener;", "", "onColorChanged", "", "info", "", "hsvColor", "", "gradientColor", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface OnColorChangeListener {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void onColorChanged(OnColorChangeListener onColorChangeListener, int i11, int[] gradientColor) {
            AbstractC6405j.m14278f(gradientColor, "gradientColor");
        }
    }

    void onColorChanged(int info, float[] hsvColor);

    void onColorChanged(int info, int[] gradientColor);
}
