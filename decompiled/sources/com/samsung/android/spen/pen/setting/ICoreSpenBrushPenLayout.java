package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H&¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setPenInfoList", "penInfoList", "", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface$OnActionListener;", "setPenInfo", "", "penName", "", WiggleAnimationConfig.KEY_COLORINT, "", "getPenCount", "getSelectedPenPosition", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenBrushPenLayout {
    void close();

    int getPenCount();

    int getSelectedPenPosition();

    View getView();

    void setActionListener(SpenBrushPenLayoutInterface.OnActionListener listener);

    boolean setPenInfo(String penName, int color);

    void setPenInfoList(List<ICoreSpenSettingPenInfo> penInfoList);
}
