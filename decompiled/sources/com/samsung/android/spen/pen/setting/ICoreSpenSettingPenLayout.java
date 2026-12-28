package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener;
import com.samsung.android.spen.pen.setting.common.SpenColorSource;
import com.samsung.android.spen.pen.setting.common.SpenLayoutOrientation;
import com.samsung.android.spen.pen.setting.pencommon.SpenPenInfoChangedListener;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nH&J\u0018\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015H&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u001eH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0017H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0017H&J\u001c\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001eH&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u001e\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H&J\u0012\u00101\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u000102H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u000205H&J\b\u00106\u001a\u00020\u0010H&J\u0010\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0010H&J\b\u00109\u001a\u00020\u0017H&¨\u0006:"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingPenLayout;", "", "setPenInfoChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/pencommon/SpenPenInfoChangedListener;", "setPaletteActionButtonListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenPaletteActionButtonListener;", "setPenInfoList", "uiInfoList", "", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "setInfo", "info", "setPalette", "paletteList", "", "setRecentColor", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "setRecentColorChangedListener", "Lcom/samsung/android/spen/pen/setting/SpenRecentColorChangedListener;", "setCurrentColor", "", "colorSource", "Lcom/samsung/android/spen/pen/setting/common/SpenColorSource;", "hsvColor", "", "setFavoriteButton", "buttonClickListener", "Landroid/view/View$OnClickListener;", "setChangeViewModeButtonListener", "setFavoriteButtonChecked", "isChecked", "setHeaderVisibility", "isVisible", "addActionButton", "text", "", "setLayoutOrientation", IParameterKey.SRC_ORIENT, "Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "addRecentColor", "setCustomPatternSizes", "penName", "", "patternSizes", "", "", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "getView", "Landroid/view/View;", "getVisibility", "setVisibility", "value", "isShown", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingPenLayout {
    void addActionButton(CharSequence text, View.OnClickListener listener);

    void addRecentColor(float[] hsvColor);

    void close();

    View getView();

    int getVisibility();

    boolean isShown();

    void setChangeViewModeButtonListener(View.OnClickListener listener);

    boolean setCurrentColor(SpenColorSource colorSource, float[] hsvColor);

    boolean setCustomPatternSizes(String penName, List<Float> patternSizes);

    boolean setFavoriteButton(View.OnClickListener buttonClickListener);

    void setFavoriteButtonChecked(boolean isChecked);

    void setHeaderVisibility(boolean isVisible);

    void setInfo(ICoreSpenSettingUIPenInfo info);

    void setLayoutOrientation(SpenLayoutOrientation orientation);

    void setPalette(List<Integer> paletteList);

    void setPaletteActionButtonListener(SpenPaletteActionButtonListener listener);

    void setPenInfoChangedListener(SpenPenInfoChangedListener listener);

    void setPenInfoList(List<ICoreSpenSettingUIPenInfo> uiInfoList);

    void setRecentColor(List<SpenHSVColor> recentList);

    void setRecentColorChangedListener(SpenRecentColorChangedListener listener);

    void setSelfClosedListener(SpenSelfClosedListener listener);

    void setVisibility(int value);
}
