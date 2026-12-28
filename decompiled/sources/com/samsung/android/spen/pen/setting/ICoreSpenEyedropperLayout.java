package com.samsung.android.spen.pen.setting;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.setting.eyedropper.SpenEyedropperLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&R\u0018\u0010\u0010\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0012\u0010\u0017\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0012\u0010\u0019\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenEyedropperLayout;", "", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/eyedropper/SpenEyedropperLayout$ActionListener;", "setRotation", "show", "animation", "", "hide", "movePosition", "startMargin", "", "topMargin", WiggleAnimationConfig.KEY_COLORINT, "getColor", "()I", "setColor", "(I)V", "positionX", "getPositionX", "positionY", "getPositionY", "visibility", "getVisibility", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenEyedropperLayout {
    void close();

    int getColor();

    int getPositionX();

    int getPositionY();

    int getVisibility();

    void hide(boolean animation);

    void movePosition(int startMargin, int topMargin);

    void setActionListener(SpenEyedropperLayout.ActionListener listener);

    void setColor(int i11);

    void setRotation();

    void show();

    void show(boolean animation);
}
