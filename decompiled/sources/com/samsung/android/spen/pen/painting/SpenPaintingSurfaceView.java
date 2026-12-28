package com.samsung.android.spen.pen.painting;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.document.SpenHistoryUpdateInfo;
import com.samsung.android.spen.pen.document.SpenPaintingDoc;
import com.samsung.android.spen.pen.engine.SpenColorPickerListener;
import com.samsung.android.spen.pen.paintingcore.ICoreSpenPaintingPositioner;
import com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nJ\u0016\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nJ\u0018\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020+J\u000e\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020+J\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020+J\u001d\u00103\u001a\u00020\u000f2\u0010\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u000105¢\u0006\u0002\u00107J\u001d\u00108\u001a\u00020\u000f2\u0010\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u000105¢\u0006\u0002\u00107J\b\u00109\u001a\u00020\u000fH\u0007J\u0006\u0010:\u001a\u00020+J\u0018\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\nJ(\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006F"}, m14256d2 = {"Lcom/samsung/android/spen/pen/painting/SpenPaintingSurfaceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coreImpl", "Lcom/samsung/android/spen/pen/painting/ICoreSpenPaintingSurfaceView;", "attachCoreView", "", "value", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "penSettingInfo", "getPenSettingInfo", "()Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "setPenSettingInfo", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo;)V", "eraserSettingInfo", "getEraserSettingInfo", "setEraserSettingInfo", "blankColor", "getBlankColor", "()I", "setBlankColor", "(I)V", "positioner", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner;", "getPositioner", "()Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner;", "setColorPickerListener", "listener", "Lcom/samsung/android/spen/pen/engine/SpenColorPickerListener;", "getToolTypeAction", "toolType", "setToolTypeAction", CommandContract.KEY_ACTION, "setPaintingDoc", "", "paintingDoc", "Lcom/samsung/android/spen/pen/document/SpenPaintingDoc;", "isUpdate", "setFrontBufferRenderingEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, ExtensionConst.VALUE_SCS_OP_CLOSE, "clearCurrentLayer", "updateUndo", "userDataList", "", "Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "([Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;)V", "updateRedo", "commitStroke", "requestReadyForSave", "captureLayer", "Landroid/graphics/Bitmap;", "ratio", "", "layerId", "getValidRect", "Landroid/graphics/RectF;", "lMargin", "tMargin", "rMargin", "bMargin", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenPaintingSurfaceView extends FrameLayout {
    private final ICoreSpenPaintingSurfaceView coreImpl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenPaintingSurfaceView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenPaintingSurfaceView iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView = SpenLoader.INSTANCE.createSpenPaintingSurfaceView(context);
        if (iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView == null) {
            throw new IllegalStateException("SpenPaintingSurfaceView core is not available");
        }
        this.coreImpl = iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView;
        attachCoreView();
    }

    private final void attachCoreView() {
        addView(this.coreImpl.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final Bitmap captureLayer(float ratio, int layerId) {
        return this.coreImpl.captureLayer(ratio, layerId);
    }

    public final boolean clearCurrentLayer() {
        return this.coreImpl.clearCurrentLayer();
    }

    public final void close() {
        this.coreImpl.close();
    }

    @InterfaceC6854c
    public final void commitStroke() {
        this.coreImpl.commitStroke();
    }

    public final int getBlankColor() {
        return this.coreImpl.getBlankColor();
    }

    public final SpenSettingPenInfo getEraserSettingInfo() {
        ICoreSpenSettingPenInfo eraserSettingInfo = this.coreImpl.getEraserSettingInfo();
        if (eraserSettingInfo != null) {
            return new SpenSettingPenInfo(eraserSettingInfo);
        }
        return null;
    }

    public final SpenSettingPenInfo getPenSettingInfo() {
        ICoreSpenSettingPenInfo penSettingInfo = this.coreImpl.getPenSettingInfo();
        if (penSettingInfo != null) {
            return new SpenSettingPenInfo(penSettingInfo);
        }
        return null;
    }

    public final SpenIPaintingPositioner getPositioner() {
        ICoreSpenPaintingPositioner positioner = this.coreImpl.getPositioner();
        if (positioner != null) {
            return new SpenPaintingPositioner(positioner);
        }
        return null;
    }

    public final int getToolTypeAction(int toolType) {
        return this.coreImpl.getToolTypeAction(toolType);
    }

    public final RectF getValidRect(int lMargin, int tMargin, int rMargin, int bMargin) {
        return this.coreImpl.getValidRect(lMargin, tMargin, rMargin, bMargin);
    }

    public final boolean requestReadyForSave() {
        return this.coreImpl.requestReadyForSave();
    }

    public final void setBlankColor(int i11) {
        this.coreImpl.setBlankColor(i11);
    }

    public final void setColorPickerListener(SpenColorPickerListener listener) {
        this.coreImpl.setColorPickerListener(listener);
    }

    public final void setEraserSettingInfo(SpenSettingPenInfo spenSettingPenInfo) {
        this.coreImpl.setEraserSettingInfo(spenSettingPenInfo != null ? spenSettingPenInfo.ensureCoreImpl$SPenApi_release() : null);
    }

    public final boolean setFrontBufferRenderingEnabled(boolean enabled) {
        return this.coreImpl.setFrontBufferRenderingEnabled(enabled);
    }

    public final synchronized boolean setPaintingDoc(SpenPaintingDoc paintingDoc, boolean isUpdate) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.coreImpl.setPaintingDoc(paintingDoc != null ? paintingDoc.getCoreImpl() : null, isUpdate);
    }

    public final void setPenSettingInfo(SpenSettingPenInfo spenSettingPenInfo) {
        this.coreImpl.setPenSettingInfo(spenSettingPenInfo != null ? spenSettingPenInfo.ensureCoreImpl$SPenApi_release() : null);
    }

    public final void setToolTypeAction(int toolType, int action) {
        this.coreImpl.setToolTypeAction(toolType, action);
    }

    public final void updateRedo(SpenHistoryUpdateInfo[] userDataList) {
        this.coreImpl.updateRedo(userDataList);
    }

    public final void updateUndo(SpenHistoryUpdateInfo[] userDataList) {
        this.coreImpl.updateUndo(userDataList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenPaintingSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenPaintingSurfaceView iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView = SpenLoader.INSTANCE.createSpenPaintingSurfaceView(context);
        if (iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView != null) {
            this.coreImpl = iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView;
            attachCoreView();
            return;
        }
        throw new IllegalStateException("SpenPaintingSurfaceView core is not available");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenPaintingSurfaceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenPaintingSurfaceView iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView = SpenLoader.INSTANCE.createSpenPaintingSurfaceView(context);
        if (iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView != null) {
            this.coreImpl = iCoreSpenPaintingSurfaceViewCreateSpenPaintingSurfaceView;
            attachCoreView();
            return;
        }
        throw new IllegalStateException("SpenPaintingSurfaceView core is not available");
    }
}
