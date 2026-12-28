package com.samsung.android.spen.pen.setting.drawing;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0013J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface;", "", "setPenInfoList", "", "penInfoList", "", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "setPenInfo", "", "penName", "", WiggleAnimationConfig.KEY_COLORINT, "", "getSelectedPenPosition", "getPenCount", ExtensionConst.VALUE_SCS_OP_CLOSE, "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface$OnActionListener;", "OnActionListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenBrushPenLayoutInterface {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface$OnActionListener;", "", "onPenClicked", "", "name", "", "isSelected", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnActionListener {
        void onPenClicked(String name, boolean isSelected);
    }

    void close();

    int getPenCount();

    int getSelectedPenPosition();

    void setActionListener(OnActionListener listener);

    boolean setPenInfo(String penName, int color);

    void setPenInfoList(List<SpenSettingPenInfo> penInfoList);
}
