package com.samsung.android.spen.pen.painting;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.document.ISpenPaintingDoc;
import com.samsung.android.spen.pen.document.SpenHistoryUpdateInfo;
import com.samsung.android.spen.pen.engine.SpenColorPickerListener;
import com.samsung.android.spen.pen.paintingcore.ICoreSpenPaintingPositioner;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H&J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H&J\u001a\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020!H&J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020!H&J\b\u0010'\u001a\u00020!H&J\u001f\u0010(\u001a\u00020\u00052\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010*H&¢\u0006\u0002\u0010,J\u001f\u0010-\u001a\u00020\u00052\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010*H&¢\u0006\u0002\u0010,J\b\u0010.\u001a\u00020\u0005H&J\b\u0010/\u001a\u00020!H&J\u001a\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0010H&J*\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u0010H&R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u0004\u0018\u00010\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006;"}, m14256d2 = {"Lcom/samsung/android/spen/pen/painting/ICoreSpenPaintingSurfaceView;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "penSettingInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "getPenSettingInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "setPenSettingInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;)V", "eraserSettingInfo", "getEraserSettingInfo", "setEraserSettingInfo", "blankColor", "", "getBlankColor", "()I", "setBlankColor", "(I)V", "positioner", "Lcom/samsung/android/spen/pen/paintingcore/ICoreSpenPaintingPositioner;", "getPositioner", "()Lcom/samsung/android/spen/pen/paintingcore/ICoreSpenPaintingPositioner;", "setColorPickerListener", "listener", "Lcom/samsung/android/spen/pen/engine/SpenColorPickerListener;", "getToolTypeAction", "toolType", "setToolTypeAction", CommandContract.KEY_ACTION, "setPaintingDoc", "", "paintingDoc", "Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "isUpdate", "setFrontBufferRenderingEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "clearCurrentLayer", "updateUndo", "userDataList", "", "Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "([Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;)V", "updateRedo", "commitStroke", "requestReadyForSave", "captureLayer", "Landroid/graphics/Bitmap;", "ratio", "", "layerId", "getValidRect", "Landroid/graphics/RectF;", "lMargin", "tMargin", "rMargin", "bMargin", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenPaintingSurfaceView {
    Bitmap captureLayer(float ratio, int layerId);

    boolean clearCurrentLayer();

    void close();

    void commitStroke();

    int getBlankColor();

    ICoreSpenSettingPenInfo getEraserSettingInfo();

    ICoreSpenSettingPenInfo getPenSettingInfo();

    ICoreSpenPaintingPositioner getPositioner();

    int getToolTypeAction(int toolType);

    RectF getValidRect(int lMargin, int tMargin, int rMargin, int bMargin);

    View getView();

    boolean requestReadyForSave();

    void setBlankColor(int i11);

    void setColorPickerListener(SpenColorPickerListener listener);

    void setEraserSettingInfo(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo);

    boolean setFrontBufferRenderingEnabled(boolean enabled);

    boolean setPaintingDoc(ISpenPaintingDoc paintingDoc, boolean isUpdate);

    void setPenSettingInfo(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo);

    void setToolTypeAction(int toolType, int action);

    void updateRedo(SpenHistoryUpdateInfo[] userDataList);

    void updateUndo(SpenHistoryUpdateInfo[] userDataList);
}
