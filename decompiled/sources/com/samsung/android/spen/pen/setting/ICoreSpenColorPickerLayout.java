package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH&J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\bH&R\u0018\u0010\u0013\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setRecentColors", "recentColors", "", "numOfColor", "", "setOnCloseClickListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$OnCloseClickListener;", "getCurrentColor", "", "hsv", "setCurrentColor", "hsvColor", "viewMode", "getViewMode", "()I", "setViewMode", "(I)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenColorPickerLayout {
    void close();

    boolean getCurrentColor(float[] hsv);

    View getView();

    int getViewMode();

    void setCurrentColor(float[] hsvColor);

    void setOnCloseClickListener(SpenColorPickerLayout.OnCloseClickListener listener);

    void setRecentColors(float[] recentColors, int numOfColor);

    void setViewMode(int i11);
}
