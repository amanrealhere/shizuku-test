package com.samsung.android.spen.pen.setting.colorpalette;

import android.content.Context;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenColorLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0001%B1\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fB\u0019\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019J\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010!\u001a\u00020\b2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u000e\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "recentList", "", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "isSupportEyedropper", "", "isUseForBrush", "<init>", "(Landroid/content/Context;Ljava/util/List;ZZ)V", "(Landroid/content/Context;Ljava/util/List;Z)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "(Landroid/content/Context;Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;)V", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setOnActionButtonListener", "listener", "Lcom/samsung/android/spen/pen/setting/colorpalette/OnActionButtonListener;", "setOnColorChangeListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/OnColorChangeListener;", "setColor", "uiInfo", "", WiggleAnimationConfig.KEY_COLORINT, "", "setPaletteList", "palettes", "getUiInfo", "type", "getRecentColor", "setRecentColor", "recentColors", "addRecentColor", "hsvColor", "OnColorChangeListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenColorLayout extends FrameLayout {
    private final ICoreSpenColorLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorLayout$OnColorChangeListener;", "Lcom/samsung/android/spen/pen/setting/colorpalette/OnColorChangeListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnColorChangeListener extends com.samsung.android.spen.pen.setting.colorpalette.OnColorChangeListener {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class DefaultImpls {
            public static void onColorChanged(OnColorChangeListener onColorChangeListener, int i11, int[] gradientColor) {
                AbstractC6405j.m14278f(gradientColor, "gradientColor");
                com.samsung.android.spen.pen.setting.colorpalette.OnColorChangeListener.DefaultImpls.onColorChanged(onColorChangeListener, i11, gradientColor);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenColorLayout(Context context, List<SpenHSVColor> list, boolean z9, boolean z11) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenColorLayout iCoreSpenColorLayoutCreateSpenColorLayout = SpenLoader.INSTANCE.createSpenColorLayout(context, list, z9, z11);
        if (iCoreSpenColorLayoutCreateSpenColorLayout == null) {
            throw new IllegalStateException("SpenColorLayout core is not available");
        }
        this.coreImpl = iCoreSpenColorLayoutCreateSpenColorLayout;
        addView(iCoreSpenColorLayoutCreateSpenColorLayout.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final boolean addRecentColor(float[] hsvColor) {
        AbstractC6405j.m14278f(hsvColor, "hsvColor");
        return this.coreImpl.addRecentColor(hsvColor);
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final List<SpenHSVColor> getRecentColor() {
        return this.coreImpl.getRecentColor();
    }

    public final int getUiInfo(int type) {
        return this.coreImpl.getUiInfo(type);
    }

    public final void setColor(int uiInfo, float[] color) {
        AbstractC6405j.m14278f(color, "color");
        this.coreImpl.setColor(uiInfo, color);
    }

    public final void setOnActionButtonListener(OnActionButtonListener listener) {
        this.coreImpl.setOnActionButtonListener(listener);
    }

    public final void setOnColorChangeListener(com.samsung.android.spen.pen.setting.colorpalette.OnColorChangeListener listener) {
        this.coreImpl.setOnColorChangeListener(listener);
    }

    public final boolean setPaletteList(List<Integer> palettes) {
        AbstractC6405j.m14278f(palettes, "palettes");
        return this.coreImpl.setPaletteList(palettes);
    }

    public final boolean setRecentColor(List<SpenHSVColor> recentColors) {
        return this.coreImpl.setRecentColor(recentColors);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenColorLayout(Context context, List<SpenHSVColor> list, boolean z9) {
        this(context, list, z9, false);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenColorLayout(Context context, ICoreSpenColorLayout coreImpl) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
        addView(coreImpl.getView(), new FrameLayout.LayoutParams(-1, -1));
    }
}
