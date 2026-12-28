package com.samsung.android.spen.pen.setting.drawing;

import android.content.Context;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenTypeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\fH\u0016J\u0012\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenTypeLayout;", "Landroid/widget/FrameLayout;", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface;", "context", "Landroid/content/Context;", "viewMode", "", "<init>", "(Landroid/content/Context;I)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenTypeLayout;", "setPenInfoList", "", "penInfoList", "", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "setPenInfo", "", "penName", "", WiggleAnimationConfig.KEY_COLORINT, "getSelectedPenPosition", "getPenCount", ExtensionConst.VALUE_SCS_OP_CLOSE, "setActionListener", "listener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenLayoutInterface$OnActionListener;", "setViewModeChangeListener", "Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenTypeLayout$OnModeChangeListener;", "OnModeChangeListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenBrushPenTypeLayout extends FrameLayout implements SpenBrushPenLayoutInterface {
    public static final int VIEW_MODE_ITEM = 1;
    public static final int VIEW_MODE_LIST = 2;
    private final ICoreSpenBrushPenTypeLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/drawing/SpenBrushPenTypeLayout$OnModeChangeListener;", "", "onModeChanged", "", "mode", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnModeChangeListener {
        void onModeChanged(int mode);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenBrushPenTypeLayout(Context context, int i11) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenBrushPenTypeLayout iCoreSpenBrushPenTypeLayoutCreateSpenBrushPenTypeLayout = SpenLoader.INSTANCE.createSpenBrushPenTypeLayout(context, i11);
        if (iCoreSpenBrushPenTypeLayoutCreateSpenBrushPenTypeLayout == null) {
            throw new IllegalStateException("SpenBrushPenTypeLayout core is not available");
        }
        this.coreImpl = iCoreSpenBrushPenTypeLayoutCreateSpenBrushPenTypeLayout;
        addView(iCoreSpenBrushPenTypeLayoutCreateSpenBrushPenTypeLayout.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public void close() {
        this.coreImpl.close();
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public int getPenCount() {
        return this.coreImpl.getPenCount();
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public int getSelectedPenPosition() {
        return this.coreImpl.getSelectedPenPosition();
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public void setActionListener(SpenBrushPenLayoutInterface.OnActionListener listener) {
        this.coreImpl.setActionListener(listener);
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public boolean setPenInfo(String penName, int color) {
        return this.coreImpl.setPenInfo(penName, color);
    }

    @Override // com.samsung.android.spen.pen.setting.drawing.SpenBrushPenLayoutInterface
    public void setPenInfoList(List<SpenSettingPenInfo> penInfoList) {
        ArrayList arrayListM15766x0;
        ICoreSpenBrushPenTypeLayout iCoreSpenBrushPenTypeLayout = this.coreImpl;
        if (penInfoList != null) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(penInfoList, 10));
            Iterator<T> it = penInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(((SpenSettingPenInfo) it.next()).ensureCoreImpl$SPenApi_release());
            }
            arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
        } else {
            arrayListM15766x0 = null;
        }
        iCoreSpenBrushPenTypeLayout.setPenInfoList(arrayListM15766x0);
    }

    public final void setViewModeChangeListener(OnModeChangeListener listener) {
        this.coreImpl.setViewModeChangeListener(listener);
    }
}
