package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.common.SpenLayoutOrientation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&R\u0018\u0010\u0018\u001a\u00020\u0019X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u00020\bX¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingFavoritePenLayout;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setVisibility", "value", "", "setFavoriteList", "list", "", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "setOnFavoriteDataChangedListener", "listener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnFavoriteDataChangedListener;", "setOnButtonClickListener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnButtonClickListener;", "setOnViewItemClickListener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnViewItemClickListener;", "setPenSettingButton", "", "buttonClickListener", "Landroid/view/View$OnClickListener;", "layoutOrientation", "Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "getLayoutOrientation", "()Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "setLayoutOrientation", "(Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;)V", "selectedItem", "getSelectedItem", "()I", "setSelectedItem", "(I)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingFavoritePenLayout {
    void close();

    SpenLayoutOrientation getLayoutOrientation();

    int getSelectedItem();

    View getView();

    void setFavoriteList(List<? extends ICoreSpenSettingUIPenInfo> list);

    void setLayoutOrientation(SpenLayoutOrientation spenLayoutOrientation);

    void setOnButtonClickListener(SpenSettingFavoritePenLayout.OnButtonClickListener listener);

    void setOnFavoriteDataChangedListener(SpenSettingFavoritePenLayout.OnFavoriteDataChangedListener listener);

    void setOnViewItemClickListener(SpenSettingFavoritePenLayout.OnViewItemClickListener listener);

    boolean setPenSettingButton(View.OnClickListener buttonClickListener);

    void setSelectedItem(int i11);

    void setVisibility(int value);
}
