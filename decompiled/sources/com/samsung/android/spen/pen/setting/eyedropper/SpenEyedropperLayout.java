package com.samsung.android.spen.pen.setting.eyedropper;

import android.content.Context;
import android.view.ViewGroup;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenEyedropperLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001:\u0001$B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0011\u0010\"\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010\u001b¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/eyedropper/SpenEyedropperLayout;", "", "context", "Landroid/content/Context;", "canvasLayout", "Landroid/view/ViewGroup;", "startMargin", "", "topMargin", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;II)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenEyedropperLayout;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/eyedropper/SpenEyedropperLayout$ActionListener;", "setRotation", "show", "animation", "", "hide", "movePosition", "value", WiggleAnimationConfig.KEY_COLORINT, "getColor", "()I", "setColor", "(I)V", "positionX", "getPositionX", "positionY", "getPositionY", "visibility", "getVisibility", "ActionListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenEyedropperLayout {
    private final ICoreSpenEyedropperLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/eyedropper/SpenEyedropperLayout$ActionListener;", "", "onHandlerTapped", "", "onCloseButtonClicked", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ActionListener {
        void onCloseButtonClicked();

        void onHandlerTapped();
    }

    public SpenEyedropperLayout(Context context, ViewGroup canvasLayout, int i11, int i12) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(canvasLayout, "canvasLayout");
        ICoreSpenEyedropperLayout iCoreSpenEyedropperLayoutCreateSpenEyedropperLayout = SpenLoader.INSTANCE.createSpenEyedropperLayout(context, canvasLayout, i11, i12);
        if (iCoreSpenEyedropperLayoutCreateSpenEyedropperLayout == null) {
            throw new IllegalStateException("SpenEyedropperLayout core is not available");
        }
        this.coreImpl = iCoreSpenEyedropperLayoutCreateSpenEyedropperLayout;
    }

    public static /* synthetic */ void hide$default(SpenEyedropperLayout spenEyedropperLayout, boolean z9, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hide");
        }
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        spenEyedropperLayout.hide(z9);
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final int getColor() {
        return this.coreImpl.getColor();
    }

    public final int getPositionX() {
        return this.coreImpl.getPositionX();
    }

    public final int getPositionY() {
        return this.coreImpl.getPositionY();
    }

    public final int getVisibility() {
        return this.coreImpl.getVisibility();
    }

    public final void hide() {
        hide$default(this, false, 1, null);
    }

    public final void movePosition(int startMargin, int topMargin) {
        this.coreImpl.movePosition(startMargin, topMargin);
    }

    public final void setActionListener(ActionListener listener) {
        this.coreImpl.setActionListener(listener);
    }

    public final void setColor(int i11) {
        this.coreImpl.setColor(i11);
    }

    public final void setRotation() {
        this.coreImpl.setRotation();
    }

    public final void show() {
        this.coreImpl.show();
    }

    public final void hide(boolean animation) {
        this.coreImpl.hide(animation);
    }

    public final void show(boolean animation) {
        this.coreImpl.show(animation);
    }
}
