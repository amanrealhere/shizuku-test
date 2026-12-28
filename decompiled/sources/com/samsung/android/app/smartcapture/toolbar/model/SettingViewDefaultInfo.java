package com.samsung.android.app.smartcapture.toolbar.model;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class SettingViewDefaultInfo {

    /* JADX INFO: renamed from: a */
    public static final String[] f17698a = {SpenPenManager.SPEN_FOUNTAIN_PEN, SpenPenManager.SPEN_OBLIQUE_PEN, "com.samsung.android.sdk.pen.pen.preload.InkPen2", SpenPenManager.SPEN_PENCIL2, SpenPenManager.SPEN_BRUSH_PEN, SpenPenManager.SPEN_MOSAIC_PEN};

    /* JADX INFO: renamed from: b */
    public static final int[] f17699b = {R.drawable.draw_fountain_pen, R.drawable.draw_calligraphy_pen, R.drawable.draw_pen, R.drawable.draw_pencil, R.drawable.draw_brush, R.drawable.draw_mosaic};

    /* JADX INFO: renamed from: c */
    public static final int[] f17700c = {R.drawable.draw_fountain_pen_color, R.drawable.draw_calligraphy_pen_color, R.drawable.draw_pen_color, R.drawable.draw_pencil_color, R.drawable.draw_brush_color, 0};

    /* JADX INFO: renamed from: d */
    public static final int[] f17701d = {R.drawable.draw_marker};

    /* JADX INFO: renamed from: e */
    public static final int[] f17702e = {R.drawable.draw_marker_color};

    /* JADX INFO: renamed from: f */
    public static final String[] f17703f = {"com.samsung.android.sdk.pen.pen.preload.Marker4"};

    /* JADX INFO: renamed from: g */
    public static final float[] f17704g = {40.0f, 16.0f, 10.0f, 10.0f, 20.0f, 20.0f};

    /* JADX INFO: renamed from: h */
    public static final int[] f17705h = {30, 30, 30, 50, 30, 50};

    /* JADX INFO: renamed from: i */
    public static final int[] f17706i = {-15448065, -15448065, -15448065, -1726724097, -15448065, 2133140773};

    /* JADX INFO: renamed from: j */
    public static final float[][] f17707j = {new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}};

    /* JADX INFO: renamed from: k */
    public static final int[] f17708k = {0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: l */
    public static final float[] f17709l = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 15.0f};

    /* JADX INFO: renamed from: m */
    public static final float[] f17710m = {40.0f};

    /* JADX INFO: renamed from: n */
    public static final int[] f17711n = {50};

    /* JADX INFO: renamed from: o */
    public static final int[] f17712o = {1930708991};

    /* JADX INFO: renamed from: p */
    public static final float[] f17713p = {0.0f};

    /* JADX INFO: renamed from: q */
    public static final float[][] f17714q = {new float[]{0.0f, 0.0f, 0.0f}};

    /* JADX INFO: renamed from: r */
    public static final int[] f17715r = {0};

    /* JADX INFO: renamed from: a */
    public static boolean m8321a(SpenSettingUIPenInfo spenSettingUIPenInfo, SpenSettingUIPenInfo spenSettingUIPenInfo2) {
        if (spenSettingUIPenInfo == spenSettingUIPenInfo2) {
            return true;
        }
        return spenSettingUIPenInfo != null && spenSettingUIPenInfo2 != null && Objects.equals(spenSettingUIPenInfo.getName(), spenSettingUIPenInfo2.getName()) && spenSettingUIPenInfo.getSizeLevel() == spenSettingUIPenInfo2.getSizeLevel() && spenSettingUIPenInfo.getColor() == spenSettingUIPenInfo2.getColor() && spenSettingUIPenInfo.getParticleDensity() == spenSettingUIPenInfo2.getParticleDensity() && spenSettingUIPenInfo.getParticleSize() == spenSettingUIPenInfo2.getParticleSize() && spenSettingUIPenInfo.isFixedWidth() == spenSettingUIPenInfo2.isFixedWidth() && Arrays.equals(spenSettingUIPenInfo.getHsv(), spenSettingUIPenInfo2.getHsv());
    }
}
