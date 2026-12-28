package com.samsung.android.spen.pen.setting;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0007H&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\fH&J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016H&R\u0018\u0010\u0017\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerPopup;", "", "getCurrentColor", "", "hsv", "", "setCurrentColor", "", "hsvColor", "setRecentColors", "recentColors", "numOfColor", "", "show", ExtensionConst.VALUE_SCS_OP_CLOSE, "dismiss", "setOrientationMode", "requestOrientation", "setColorPickerEyedropperButtonListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$PickerEyedropperButtonListener;", "setColorPickerChangeListener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$ColorPickerChangedListener;", "viewMode", "getViewMode", "()I", "setViewMode", "(I)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenColorPickerPopup {
    void close();

    void dismiss();

    boolean getCurrentColor(float[] hsv);

    int getViewMode();

    void setColorPickerChangeListener(SpenColorPickerPopup.ColorPickerChangedListener listener);

    void setColorPickerEyedropperButtonListener(SpenColorPickerPopup.PickerEyedropperButtonListener listener);

    void setCurrentColor(float[] hsvColor);

    void setOrientationMode(int requestOrientation);

    void setRecentColors(float[] recentColors, int numOfColor);

    void setViewMode(int i11);

    void show();
}
