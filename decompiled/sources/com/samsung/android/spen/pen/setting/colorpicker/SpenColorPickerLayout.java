package com.samsung.android.spen.pen.setting.colorpicker;

import android.content.Context;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 $2\u00020\u0001:\u0005 !\"#$B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\fJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0018\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "mode", "", "hsvColor", "", "supportEyedropper", "", "<init>", "(Landroid/content/Context;I[FZ)V", "(Landroid/content/Context;I[F)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerLayout;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "getCurrentColor", "hsv", "setCurrentColor", "setOnCloseClickListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$OnCloseClickListener;", "setRecentColors", "recentColors", "numOfColor", "value", "viewMode", "getViewMode", "()I", "setViewMode", "(I)V", "PickerActionListener", "PickerChangedListener", "OnCloseClickListener", "PickerEyedropperActionListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenColorPickerLayout extends FrameLayout {
    public static final int VIEW_MODE_GRADIENT = 1;
    public static final int VIEW_MODE_SWATCH = 2;
    private final ICoreSpenColorPickerLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$OnCloseClickListener;", "", "onCloseButtonClick", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnCloseClickListener {
        void onCloseButtonClick();
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$PickerActionListener;", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface PickerActionListener {
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$PickerChangedListener;", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface PickerChangedListener {
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpicker/SpenColorPickerLayout$PickerEyedropperActionListener;", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface PickerEyedropperActionListener {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenColorPickerLayout(Context context, int i11, float[] fArr, boolean z9) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenColorPickerLayout iCoreSpenColorPickerLayoutCreateSpenColorPickerLayout = SpenLoader.INSTANCE.createSpenColorPickerLayout(context, i11, fArr, z9);
        if (iCoreSpenColorPickerLayoutCreateSpenColorPickerLayout == null) {
            throw new IllegalStateException("SpenColorPickerLayout core is not available");
        }
        this.coreImpl = iCoreSpenColorPickerLayoutCreateSpenColorPickerLayout;
        addView(iCoreSpenColorPickerLayoutCreateSpenColorPickerLayout.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final boolean getCurrentColor(float[] hsv) {
        return this.coreImpl.getCurrentColor(hsv);
    }

    public final int getViewMode() {
        return this.coreImpl.getViewMode();
    }

    public final void setCurrentColor(float[] hsvColor) {
        this.coreImpl.setCurrentColor(hsvColor);
    }

    public final void setOnCloseClickListener(OnCloseClickListener listener) {
        this.coreImpl.setOnCloseClickListener(listener);
    }

    public final void setRecentColors(float[] recentColors, int numOfColor) {
        this.coreImpl.setRecentColors(recentColors, numOfColor);
    }

    public final void setViewMode(int i11) {
        this.coreImpl.setViewMode(i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenColorPickerLayout(Context context, int i11, float[] fArr) {
        this(context, i11, fArr, false);
        AbstractC6405j.m14278f(context, "context");
    }
}
