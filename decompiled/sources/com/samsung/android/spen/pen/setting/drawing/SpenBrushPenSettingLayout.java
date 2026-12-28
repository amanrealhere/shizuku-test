package com.samsung.android.spen.pen.setting.drawing;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenSettingLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u001a\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenSettingLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "needSeekBarStroke", "", "<init>", "(Landroid/content/Context;Z)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenSettingLayout;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "setPenInfo", "info", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenSettingLayout$ActionListener;", "setBottomButton", "text", "", "Landroid/view/View$OnClickListener;", "ActionListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenBrushPenSettingLayout extends FrameLayout {
    private final ICoreSpenBrushPenSettingLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH&¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenSettingLayout$ActionListener;", "", "onPenChanged", "", "penName", "", "onSizeChanged", CaptureRoutineContract.Tool.PARAM_SIZE, "", "sizeLevel", "", "onOpacityChanged", WiggleAnimationConfig.KEY_COLORINT, "onDensityChanged", "density", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ActionListener {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class DefaultImpls {
            public static void onPenChanged(ActionListener actionListener, String penName) {
                AbstractC6405j.m14278f(penName, "penName");
            }
        }

        void onDensityChanged(int density);

        void onOpacityChanged(int color);

        void onPenChanged(String penName);

        void onSizeChanged(float size, int sizeLevel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenBrushPenSettingLayout(Context context, boolean z9) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenBrushPenSettingLayout iCoreSpenBrushPenSettingLayoutCreateSpenBrushPenSettingLayout = SpenLoader.INSTANCE.createSpenBrushPenSettingLayout(context, z9);
        if (iCoreSpenBrushPenSettingLayoutCreateSpenBrushPenSettingLayout == null) {
            throw new IllegalStateException("SpenBrushPenSettingLayout core is not available");
        }
        this.coreImpl = iCoreSpenBrushPenSettingLayoutCreateSpenBrushPenSettingLayout;
        addView(iCoreSpenBrushPenSettingLayoutCreateSpenBrushPenSettingLayout.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final void setActionListener(ActionListener listener) {
        this.coreImpl.setActionListener(listener);
    }

    public final void setBottomButton(CharSequence text, View.OnClickListener listener) {
        this.coreImpl.setBottomButton(text, listener);
    }

    public final void setPenInfo(SpenSettingUIPenInfo info) {
        this.coreImpl.setPenInfo(info != null ? info.ensureUiCoreImpl$SPenApi_release() : null);
    }
}
