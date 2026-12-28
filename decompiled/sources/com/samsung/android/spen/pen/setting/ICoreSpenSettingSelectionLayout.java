package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0017J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\tH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0012H&J\b\u0010\u0015\u001a\u00020\u0016H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout;", "", "info", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "getInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "setInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;)V", "setSelectionInfoChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout$SelectionInfoChangedListener;", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "getView", "Landroid/view/View;", "getVisibility", "", "setVisibility", "value", "isShown", "", "SelectionInfoChangedListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingSelectionLayout {

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout$SelectionInfoChangedListener;", "", "onSelectionInfoChanged", "", "selectionInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface SelectionInfoChangedListener {
        void onSelectionInfoChanged(ICoreSpenSettingSelectionInfo selectionInfo);
    }

    void close();

    ICoreSpenSettingSelectionInfo getInfo();

    View getView();

    int getVisibility();

    boolean isShown();

    void setInfo(ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfo);

    void setSelectionInfoChangedListener(SelectionInfoChangedListener listener);

    void setSelfClosedListener(SpenSelfClosedListener listener);

    void setVisibility(int value);
}
