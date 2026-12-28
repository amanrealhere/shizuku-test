package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0017H&J\b\u0010\u001a\u001a\u00020\u001bH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingRemoverLayout;", "", "info", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "getInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "setInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;)V", "setRemoverInfoChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/ISpenSettingRemover$RemoverInfoChangedListener;", "setRemoverListener", "Lcom/samsung/android/spen/pen/setting/ISpenSettingRemover$EventListener;", "setTitle", "text", "", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "getView", "Landroid/view/View;", "getVisibility", "", "setVisibility", "value", "isShown", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingRemoverLayout {
    void close();

    ICoreSpenSettingRemoverInfo getInfo();

    View getView();

    int getVisibility();

    boolean isShown();

    void setInfo(ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfo);

    void setRemoverInfoChangedListener(ISpenSettingRemover.RemoverInfoChangedListener listener);

    void setRemoverListener(ISpenSettingRemover.EventListener listener);

    void setSelfClosedListener(SpenSelfClosedListener listener);

    void setTitle(CharSequence text);

    void setVisibility(int value);
}
