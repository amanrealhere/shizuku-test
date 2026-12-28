package com.samsung.android.spen.pen.setting.colorpicker;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerPopup;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 '2\u00020\u0001:\u0003%&'B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup;", "", "context", "Landroid/content/Context;", "viewMode", "", "hsvColor", "", "isSupportEyedropper", "", "<init>", "(Landroid/content/Context;I[FZ)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerPopup;", "getCurrentColor", "hsv", "setCurrentColor", "", "setRecentColors", "recentColors", "numOfColor", "show", ExtensionConst.VALUE_SCS_OP_CLOSE, "dismiss", "setOrientationMode", "requestOrientation", "setColorPickerEyedropperButtonListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$PickerEyedropperButtonListener;", "setColorPickerChangeListener", "mListener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$ColorPickerChangedListener;", "value", "getViewMode", "()I", "setViewMode", "(I)V", "PickerEyedropperButtonListener", "ColorPickerChangedListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenColorPickerPopup {
    public static final int VIEW_MODE_GRADIENT = 1;
    public static final int VIEW_MODE_SWATCH = 2;
    private final ICoreSpenColorPickerPopup coreImpl;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$ColorPickerChangedListener;", "", "onColorChanged", "", WiggleAnimationConfig.KEY_COLORINT, "", "hsvColor", "", "onViewModeChanged", "viewMode", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ColorPickerChangedListener {
        void onColorChanged(int color, float[] hsvColor);

        void onViewModeChanged(int viewMode);
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerPopup$PickerEyedropperButtonListener;", "", "onEyedropperButtonClicked", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface PickerEyedropperButtonListener {
        void onEyedropperButtonClicked();
    }

    public SpenColorPickerPopup(Context context, int i11, float[] hsvColor, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(hsvColor, "hsvColor");
        ICoreSpenColorPickerPopup iCoreSpenColorPickerPopupCreateSpenColorPickerPopup = SpenLoader.INSTANCE.createSpenColorPickerPopup(context, i11, hsvColor, z9);
        if (iCoreSpenColorPickerPopupCreateSpenColorPickerPopup == null) {
            throw new IllegalStateException("SpenColorPickerPopup core is not available");
        }
        this.coreImpl = iCoreSpenColorPickerPopupCreateSpenColorPickerPopup;
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final void dismiss() {
        this.coreImpl.dismiss();
    }

    public final boolean getCurrentColor(float[] hsv) {
        return this.coreImpl.getCurrentColor(hsv);
    }

    public final int getViewMode() {
        return this.coreImpl.getViewMode();
    }

    public final void setColorPickerChangeListener(ColorPickerChangedListener mListener) {
        this.coreImpl.setColorPickerChangeListener(mListener);
    }

    public final void setColorPickerEyedropperButtonListener(PickerEyedropperButtonListener listener) {
        this.coreImpl.setColorPickerEyedropperButtonListener(listener);
    }

    public final void setCurrentColor(float[] hsvColor) {
        this.coreImpl.setCurrentColor(hsvColor);
    }

    public final void setOrientationMode(int requestOrientation) {
        this.coreImpl.setOrientationMode(requestOrientation);
    }

    public final void setRecentColors(float[] recentColors, int numOfColor) {
        AbstractC6405j.m14278f(recentColors, "recentColors");
        this.coreImpl.setRecentColors(recentColors, numOfColor);
    }

    public final void setViewMode(int i11) {
        this.coreImpl.setViewMode(i11);
    }

    public final void show() {
        this.coreImpl.show();
    }
}
