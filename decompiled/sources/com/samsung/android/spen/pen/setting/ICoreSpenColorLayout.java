package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.setting.colorpalette.OnActionButtonListener;
import com.samsung.android.spen.pen.setting.colorpalette.OnColorChangeListener;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\nH&J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H&J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH&J\u0010\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H&J\u0018\u0010\u0018\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H&J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000fH&J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0011H&¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setOnActionButtonListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpalette/OnActionButtonListener;", "setOnColorChangeListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/OnColorChangeListener;", "setColor", "uiInfo", "", WiggleAnimationConfig.KEY_COLORINT, "", "setPaletteList", "", "palettes", "", "getUiInfo", "type", "getRecentColor", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "setRecentColor", "recentColors", "addRecentColor", "hsvColor", "setUseForBrush", "isUseForBrush", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenColorLayout {
    boolean addRecentColor(float[] hsvColor);

    void close();

    List<SpenHSVColor> getRecentColor();

    int getUiInfo(int type);

    View getView();

    void setColor(int uiInfo, float[] color);

    void setOnActionButtonListener(OnActionButtonListener listener);

    void setOnColorChangeListener(OnColorChangeListener listener);

    boolean setPaletteList(List<Integer> palettes);

    boolean setRecentColor(List<SpenHSVColor> recentColors);

    void setUseForBrush(boolean isUseForBrush);
}
