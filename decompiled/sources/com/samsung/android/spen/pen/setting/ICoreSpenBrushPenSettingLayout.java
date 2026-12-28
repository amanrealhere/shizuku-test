package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.drawing.SpenBrushPenSettingLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000fH&¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenSettingLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setPenInfo", "info", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenSettingLayout$ActionListener;", "setBottomButton", "text", "", "Landroid/view/View$OnClickListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenBrushPenSettingLayout {
    void close();

    View getView();

    void setActionListener(SpenBrushPenSettingLayout.ActionListener listener);

    void setBottomButton(CharSequence text, View.OnClickListener listener);

    void setPenInfo(ICoreSpenSettingUIPenInfo info);
}
