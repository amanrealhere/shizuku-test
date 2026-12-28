package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingBrushLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "penView", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenLayout;", "getPenView", "()Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenLayout;", "colorView", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "getColorView", "()Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "penAlign", "", "getPenAlign", "()I", "colorAlign", "getColorAlign", "setChildLayoutChangedListener", "listener", "Lcom/samsung/android/spen/pen/setting/SpenSettingBrushLayout$ChildLayoutChangedListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingBrushLayout {
    void close();

    int getColorAlign();

    ICoreSpenColorLayout getColorView();

    int getPenAlign();

    ICoreSpenBrushPenLayout getPenView();

    View getView();

    void setChildLayoutChangedListener(SpenSettingBrushLayout.ChildLayoutChangedListener listener);
}
