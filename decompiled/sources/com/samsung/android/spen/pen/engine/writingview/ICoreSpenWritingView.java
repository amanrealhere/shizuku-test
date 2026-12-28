package com.samsung.android.spen.pen.engine.writingview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.GPPInterfaceKey;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import com.samsung.android.spen.pen.control.ICoreSpenControlObjectManager;
import com.samsung.android.spen.pen.document.ISpenObjectShape;
import com.samsung.android.spen.pen.document.ISpenObjectStroke;
import com.samsung.android.spen.pen.engine.SpenColorPickerListener;
import com.samsung.android.spen.pen.engine.SpenConvertStrokeToShapeListener;
import com.samsung.android.spen.pen.engine.SpenRemoverListener;
import com.samsung.android.spen.pen.engine.SpenToastActionListener;
import com.samsung.android.spen.pen.engine.SpenTouchListener;
import com.samsung.android.spen.pen.engine.deltaZoom.SpenZoomListener;
import com.samsung.android.spen.pen.engine.writingview.document.ICoreSpenWritingDocument;
import com.samsung.android.spen.pen.text.SpenSoftInputListener;
import com.samsung.android.spen.pen.view.contextmenu.SpenContextMenuListener;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0007H&J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J*\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H&J2\u0010\u0016\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0007H&J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0013H&J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!H&J\u0012\u0010\"\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010#H&J\u0012\u0010$\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010%H&J\u0012\u0010&\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010'H&J\u0012\u0010(\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010)H&J\u0012\u0010*\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010+H&J\u0018\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H&J\u0010\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0013H&J\u0010\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0007H&J\u0010\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0007H&J\u0010\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0013H&J\u0010\u00107\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J(\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:H&J \u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0013H&J\u0010\u0010R\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0013H&J\u0010\u0010S\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0010\u0010T\u001a\u00020\u00072\u0006\u0010U\u001a\u00020VH&J\u0010\u0010W\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0010\u0010X\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0007H&J\u0018\u0010X\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0007H&J\u0010\u0010Z\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0012\u0010\\\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010]H&J\u0010\u0010j\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0012\u0010k\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010lH&J\u0012\u0010m\u001a\u00020\u00072\b\u0010n\u001a\u0004\u0018\u00010oH&J\u0010\u0010t\u001a\u00020\u00072\u0006\u0010u\u001a\u00020:H&J\u0010\u0010v\u001a\u00020\u00072\u0006\u0010u\u001a\u00020:H&J \u0010w\u001a\u00020\u00052\u0006\u0010u\u001a\u00020:2\u0006\u0010x\u001a\u00020:2\u0006\u0010y\u001a\u00020:H&J2\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u0013H&J2\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u0013H&J3\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u0013H&J4\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u0013H&J4\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u0013H&J=\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0091\u0001\u001a\u00020\u0007H&J)\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00112\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u0013H&J#\u0010\u0093\u0001\u001a\u00020\u00052\u000e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020o0\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H&J\t\u0010\u0098\u0001\u001a\u00020\u0007H&J\u0019\u0010\u0099\u0001\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0007H&J\u0012\u0010\u009a\u0001\u001a\u00020\u00052\u0007\u0010\u009b\u0001\u001a\u00020\u0013H&J\u0012\u0010\u009c\u0001\u001a\u00020\u00052\u0007\u0010\u009d\u0001\u001a\u00020\u0013H&J)\u0010\u009e\u0001\u001a\u00020\u00052\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:H&J\u0011\u0010\u009f\u0001\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0011\u0010 \u0001\u001a\u00020\u00052\u0006\u0010u\u001a\u00020:H&J$\u0010¡\u0001\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0007\u0010¢\u0001\u001a\u00020\u0013H&J\u0013\u0010£\u0001\u001a\u00020\u00072\b\u0010¤\u0001\u001a\u00030¥\u0001H&J\u0013\u0010¦\u0001\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!H&R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0018\u0010\u001c\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\u0012\u0010B\u001a\u00020:X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010E\u001a\u0004\u0018\u00010FX¦\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0012\u0010K\u001a\u00020:X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010DR\u0012\u0010M\u001a\u00020:X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010DR\u001a\u0010O\u001a\u0004\u0018\u00010FX¦\u000e¢\u0006\f\u001a\u0004\bP\u0010H\"\u0004\bQ\u0010JR\u001a\u0010^\u001a\u0004\u0018\u00010_X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001a\u0010d\u001a\u0004\u0018\u00010eX¦\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0018\u0010p\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010\b\"\u0004\bq\u0010\nR\u0018\u0010r\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\br\u0010\b\"\u0004\bs\u0010\nR\u001a\u0010z\u001a\u0004\u0018\u00010{X¦\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001X¦\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006§\u0001"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "", "getView", "Landroid/view/View;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "isFocusable", "", "()Z", "setFocusable", "(Z)V", "requestFocus", "setDocument", "document", "Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "setBackgroundBitmap", "bitmap", "Landroid/graphics/Bitmap;", "gravity", "", "tileModeX", "tileModeY", "setContentBackgroundBitmap", "includeInPage", "setContentBackgroundColor", WiggleAnimationConfig.KEY_COLORINT, "setHapticSoundEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "isToolTipEnabled", "setToolTipEnabled", "setStrokeToShapeEnabled", "setPreTouchListener", "listener", "Lcom/samsung/android/spen/pen/engine/SpenTouchListener;", "setColorPickerListener", "Lcom/samsung/android/spen/pen/engine/SpenColorPickerListener;", "setRemoverListener", "Lcom/samsung/android/spen/pen/engine/SpenRemoverListener;", "setToastActionListener", "Lcom/samsung/android/spen/pen/engine/SpenToastActionListener;", "setZoomListener", "Lcom/samsung/android/spen/pen/engine/deltaZoom/SpenZoomListener;", "setContextMenuListener", "Lcom/samsung/android/spen/pen/view/contextmenu/SpenContextMenuListener;", "setToolTypeAction", "toolType", CommandContract.KEY_ACTION, "setSelectionType", "type", "setIntersectSelection", "intersect", "setDarkMode", "isDarkMode", "setHighlighterBlendThemeMode", "mode", "setHighlighterAdvancedBlendingEnabled", "setContentRect", "left", "", "top", "right", "bottom", "setStretchContentSize", "enable", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "zoomScale", "getZoomScale", "()F", "delta", "Landroid/graphics/PointF;", "getDelta", "()Landroid/graphics/PointF;", "setDelta", "(Landroid/graphics/PointF;)V", "minZoomScale", "getMinZoomScale", "maxZoomScale", "getMaxZoomScale", "pan", "getPan", "setPan", "getToolTypeAction", "setFrontBufferRenderingEnabled", "setFrontBufferRenderingCaptureWindow", "window", "Landroid/view/Window;", "setInputMethodServiceInkWindowMode", "setPredictionEnabled", "force", "setLongPressEnabled", "setHoldLongPressEnabled", "setSoftInputListener", "Lcom/samsung/android/spen/pen/text/SpenSoftInputListener;", "penSettingInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "getPenSettingInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "setPenSettingInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;)V", "removerSettingInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "getRemoverSettingInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "setRemoverSettingInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;)V", "setEdgeEffectEnabled", "setConvertStrokeToShapeListener", "Lcom/samsung/android/spen/pen/engine/SpenConvertStrokeToShapeListener;", "convertStrokeToShape", "stroke", "Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "isZoomable", "setZoomable", "isScrollable", "setScrollable", "setMaxZoomScale", WiggleAnimationConfig.KEY_SCALE, "setMinZoomScale", "setZoomScale", "pivotX", "pivotY", "contentMatrix", "Landroid/graphics/Matrix;", "getContentMatrix", "()Landroid/graphics/Matrix;", "setContentMatrix", "(Landroid/graphics/Matrix;)V", "controlObjectManager", "Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "getControlObjectManager", "()Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "captureView", "src", "Landroid/graphics/Rect;", "dstWidth", "dstHeight", GPPInterfaceKey.JSON_KEY_OPTION, "captureContent", "captureViewWithRawData", "", "captureContentWithStrokeMask", "backgroundBitmap", "captureOriginalContentWithStrokeMask", "captureObject", "isHighlighter", "captureMosaicMask", "appendDoodleObject", "strokes", "", "shape", "Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "startReplay", "setUnbufferedDispatchEnabled", "setColorTheme", "theme", "onTrimMemory", "level", "setMargin", "setHoverScrollEnabled", "setContentScale", "setContentTransparentBackgroundImage", "tileMode", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setTouchListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenWritingView {
    void appendDoodleObject(List<? extends ISpenObjectStroke> strokes, ISpenObjectShape shape);

    Bitmap captureContent(Rect src, int dstWidth, int dstHeight, int option);

    Bitmap captureContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight);

    Bitmap captureMosaicMask(Rect src, int dstWidth, int dstHeight);

    Bitmap captureObject(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight, boolean isHighlighter);

    Bitmap captureOriginalContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight);

    Bitmap captureView(Rect src, int dstWidth, int dstHeight, int option);

    byte[] captureViewWithRawData(Rect src, int dstWidth, int dstHeight, int option);

    void close();

    boolean convertStrokeToShape(ISpenObjectStroke stroke);

    Matrix getContentMatrix();

    ICoreSpenControlObjectManager getControlObjectManager();

    PointF getDelta();

    float getMaxZoomScale();

    float getMinZoomScale();

    PointF getPan();

    ICoreSpenSettingPenInfo getPenSettingInfo();

    ICoreSpenSettingRemoverInfo getRemoverSettingInfo();

    int getToolTypeAction(int toolType);

    View getView();

    float getZoomScale();

    boolean isFocusable();

    boolean isScrollable();

    boolean isToolTipEnabled();

    boolean isZoomable();

    boolean onTouchEvent(MotionEvent event);

    void onTrimMemory(int level);

    boolean requestFocus();

    void setBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY);

    void setColorPickerListener(SpenColorPickerListener listener);

    void setColorTheme(int theme);

    void setContentBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY, boolean includeInPage);

    void setContentBackgroundColor(int color);

    void setContentMatrix(Matrix matrix);

    void setContentRect(float left, float top, float right, float bottom);

    void setContentScale(float scale);

    void setContentTransparentBackgroundImage(Bitmap bitmap, int gravity, int tileMode);

    void setContextMenuListener(SpenContextMenuListener listener);

    void setConvertStrokeToShapeListener(SpenConvertStrokeToShapeListener listener);

    void setDarkMode(boolean isDarkMode);

    void setDelta(PointF pointF);

    boolean setDocument(ICoreSpenWritingDocument document);

    void setEdgeEffectEnabled(boolean enabled);

    void setFocusable(boolean z9);

    boolean setFrontBufferRenderingCaptureWindow(Window window);

    boolean setFrontBufferRenderingEnabled(boolean enabled);

    void setHapticSoundEnabled(boolean enabled);

    void setHighlighterAdvancedBlendingEnabled(boolean enabled);

    void setHighlighterBlendThemeMode(int mode);

    void setHoldLongPressEnabled(boolean enabled);

    void setHoverScrollEnabled(boolean enabled);

    boolean setInputMethodServiceInkWindowMode(boolean enabled);

    void setIntersectSelection(boolean intersect);

    void setLongPressEnabled(boolean enabled);

    void setMargin(float left, float top, float right, float bottom);

    boolean setMaxZoomScale(float scale);

    boolean setMinZoomScale(float scale);

    void setPan(PointF pointF);

    void setPenSettingInfo(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo);

    void setPreTouchListener(SpenTouchListener listener);

    void setPredictionEnabled(boolean enable);

    void setPredictionEnabled(boolean enable, boolean force);

    void setRemoverListener(SpenRemoverListener listener);

    void setRemoverSettingInfo(ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfo);

    void setScrollable(boolean z9);

    void setSelectionType(int type);

    void setSoftInputListener(SpenSoftInputListener listener);

    void setStretchContentSize(boolean enable, int width, int height);

    void setStrokeToShapeEnabled(boolean enabled);

    void setToastActionListener(SpenToastActionListener listener);

    void setToolTipEnabled(boolean z9);

    void setToolTypeAction(int toolType, int action);

    void setTouchListener(SpenTouchListener listener);

    void setUnbufferedDispatchEnabled(boolean enable, boolean force);

    void setZoomListener(SpenZoomListener listener);

    void setZoomScale(float scale, float pivotX, float pivotY);

    void setZoomable(boolean z9);

    boolean startReplay();
}
