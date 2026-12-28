package com.samsung.android.spen.pen.engine.writingview;

import android.content.Context;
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
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0012\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J*\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J2\u0010\u001c\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\u0010\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0012\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010(\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010*\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010.\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00100\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u000101H\u0016J\u0018\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0019H\u0016J\u0010\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0019H\u0016J\u0010\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\fH\u0016J\u0010\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\fH\u0016J\u0010\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u0019H\u0016J\u0010\u0010=\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J(\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020@H\u0016J \u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\f2\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u0019H\u0016J\u0010\u0010X\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0019H\u0016J\u0010\u0010Y\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0016J\u0010\u0010Z\u001a\u00020\f2\u0006\u0010[\u001a\u00020\\H\u0016J\u0010\u0010]\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0016J\u0010\u0010^\u001a\u00020\n2\u0006\u0010E\u001a\u00020\fH\u0016J\u0018\u0010^\u001a\u00020\n2\u0006\u0010E\u001a\u00020\f2\u0006\u0010_\u001a\u00020\fH\u0016J\u0010\u0010`\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0010\u0010a\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0012\u0010b\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010cH\u0016J\u0010\u0010p\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0012\u0010q\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010rH\u0016J\u0012\u0010s\u001a\u00020\f2\b\u0010t\u001a\u0004\u0018\u00010uH\u0016J\u0010\u0010z\u001a\u00020\f2\u0006\u0010{\u001a\u00020@H\u0016J\u0010\u0010|\u001a\u00020\f2\u0006\u0010{\u001a\u00020@H\u0016J \u0010}\u001a\u00020\n2\u0006\u0010{\u001a\u00020@2\u0006\u0010~\u001a\u00020@2\u0006\u0010\u007f\u001a\u00020@H\u0016J2\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016J2\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016J3\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016J4\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u0019H\u0016J4\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u0019H\u0016J=\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u0097\u0001\u001a\u00020\fH\u0016J)\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00192\u0007\u0010\u008e\u0001\u001a\u00020\u0019H\u0016J#\u0010\u0099\u0001\u001a\u00020\n2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020u0\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0016J\t\u0010\u009e\u0001\u001a\u00020\fH\u0016J\u0019\u0010\u009f\u0001\u001a\u00020\n2\u0006\u0010E\u001a\u00020\f2\u0006\u0010_\u001a\u00020\fH\u0016J\u0012\u0010 \u0001\u001a\u00020\n2\u0007\u0010¡\u0001\u001a\u00020\u0019H\u0016J\u0012\u0010¢\u0001\u001a\u00020\n2\u0007\u0010£\u0001\u001a\u00020\u0019H\u0016J)\u0010¤\u0001\u001a\u00020\n2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020@H\u0016J\u0011\u0010¥\u0001\u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0016J\u0011\u0010¦\u0001\u001a\u00020\n2\u0006\u0010{\u001a\u00020@H\u0016J$\u0010§\u0001\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0007\u0010¨\u0001\u001a\u00020\u0019H\u0016J\u0013\u0010©\u0001\u001a\u00020\f2\b\u0010ª\u0001\u001a\u00030«\u0001H\u0016J\u0013\u0010¬\u0001\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\"\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0010R\u0014\u0010H\u001a\u00020@X\u0096D¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020@X\u0096D¢\u0006\b\n\u0000\u001a\u0004\bR\u0010JR\u0014\u0010S\u001a\u00020@X\u0096D¢\u0006\b\n\u0000\u001a\u0004\bT\u0010JR\u001c\u0010U\u001a\u0004\u0018\u00010LX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010N\"\u0004\bW\u0010PR\u001c\u0010d\u001a\u0004\u0018\u00010eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010j\u001a\u0004\u0018\u00010kX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010v\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u000e\"\u0004\bw\u0010\u0010R\u001a\u0010x\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u000e\"\u0004\by\u0010\u0010R\"\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001X\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u00ad\u0001"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/writingview/UnavailableSpenWritingView;", "Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "emptyView", "Landroid/view/View;", "getView", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "value", "", "isFocusable", "()Z", "setFocusable", "(Z)V", "requestFocus", "setDocument", "document", "Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "setBackgroundBitmap", "bitmap", "Landroid/graphics/Bitmap;", "gravity", "", "tileModeX", "tileModeY", "setContentBackgroundBitmap", "includeInPage", "setContentBackgroundColor", WiggleAnimationConfig.KEY_COLORINT, "setHapticSoundEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "isToolTipEnabled", "setToolTipEnabled", "setStrokeToShapeEnabled", "setPreTouchListener", "listener", "Lcom/samsung/android/spen/pen/engine/SpenTouchListener;", "setColorPickerListener", "Lcom/samsung/android/spen/pen/engine/SpenColorPickerListener;", "setRemoverListener", "Lcom/samsung/android/spen/pen/engine/SpenRemoverListener;", "setToastActionListener", "Lcom/samsung/android/spen/pen/engine/SpenToastActionListener;", "setZoomListener", "Lcom/samsung/android/spen/pen/engine/deltaZoom/SpenZoomListener;", "setContextMenuListener", "Lcom/samsung/android/spen/pen/view/contextmenu/SpenContextMenuListener;", "setToolTypeAction", "toolType", CommandContract.KEY_ACTION, "setSelectionType", "type", "setIntersectSelection", "intersect", "setDarkMode", "isDarkMode", "setHighlighterBlendThemeMode", "mode", "setHighlighterAdvancedBlendingEnabled", "setContentRect", "left", "", "top", "right", "bottom", "setStretchContentSize", "enable", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "zoomScale", "getZoomScale", "()F", "delta", "Landroid/graphics/PointF;", "getDelta", "()Landroid/graphics/PointF;", "setDelta", "(Landroid/graphics/PointF;)V", "minZoomScale", "getMinZoomScale", "maxZoomScale", "getMaxZoomScale", "pan", "getPan", "setPan", "getToolTypeAction", "setFrontBufferRenderingEnabled", "setFrontBufferRenderingCaptureWindow", "window", "Landroid/view/Window;", "setInputMethodServiceInkWindowMode", "setPredictionEnabled", "force", "setLongPressEnabled", "setHoldLongPressEnabled", "setSoftInputListener", "Lcom/samsung/android/spen/pen/text/SpenSoftInputListener;", "penSettingInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "getPenSettingInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "setPenSettingInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;)V", "removerSettingInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "getRemoverSettingInfo", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "setRemoverSettingInfo", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;)V", "setEdgeEffectEnabled", "setConvertStrokeToShapeListener", "Lcom/samsung/android/spen/pen/engine/SpenConvertStrokeToShapeListener;", "convertStrokeToShape", "stroke", "Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "isZoomable", "setZoomable", "isScrollable", "setScrollable", "setMaxZoomScale", WiggleAnimationConfig.KEY_SCALE, "setMinZoomScale", "setZoomScale", "pivotX", "pivotY", "contentMatrix", "Landroid/graphics/Matrix;", "getContentMatrix", "()Landroid/graphics/Matrix;", "setContentMatrix", "(Landroid/graphics/Matrix;)V", "controlObjectManager", "Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "getControlObjectManager", "()Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "captureView", "src", "Landroid/graphics/Rect;", "dstWidth", "dstHeight", GPPInterfaceKey.JSON_KEY_OPTION, "captureContent", "captureViewWithRawData", "", "captureContentWithStrokeMask", "backgroundBitmap", "captureOriginalContentWithStrokeMask", "captureObject", "isHighlighter", "captureMosaicMask", "appendDoodleObject", "strokes", "", "shape", "Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "startReplay", "setUnbufferedDispatchEnabled", "setColorTheme", "theme", "onTrimMemory", "level", "setMargin", "setHoverScrollEnabled", "setContentScale", "setContentTransparentBackgroundImage", "tileMode", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setTouchListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class UnavailableSpenWritingView implements ICoreSpenWritingView {
    private Matrix contentMatrix;
    private final ICoreSpenControlObjectManager controlObjectManager;
    private PointF delta;
    private final View emptyView;
    private boolean isScrollable;
    private boolean isToolTipEnabled;
    private boolean isZoomable;
    private final float maxZoomScale;
    private final float minZoomScale;
    private PointF pan;
    private ICoreSpenSettingPenInfo penSettingInfo;
    private ICoreSpenSettingRemoverInfo removerSettingInfo;
    private final float zoomScale;

    public UnavailableSpenWritingView(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.emptyView = new View(context);
        this.zoomScale = 1.0f;
        this.minZoomScale = 1.0f;
        this.maxZoomScale = 1.0f;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void appendDoodleObject(List<? extends ISpenObjectStroke> strokes, ISpenObjectShape shape) {
        AbstractC6405j.m14278f(strokes, "strokes");
        AbstractC6405j.m14278f(shape, "shape");
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureContent(Rect src, int dstWidth, int dstHeight, int option) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureMosaicMask(Rect src, int dstWidth, int dstHeight) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureObject(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight, boolean isHighlighter) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureOriginalContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Bitmap captureView(Rect src, int dstWidth, int dstHeight, int option) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public byte[] captureViewWithRawData(Rect src, int dstWidth, int dstHeight, int option) {
        return null;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void close() {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean convertStrokeToShape(ISpenObjectStroke stroke) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public Matrix getContentMatrix() {
        return this.contentMatrix;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public ICoreSpenControlObjectManager getControlObjectManager() {
        return this.controlObjectManager;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public PointF getDelta() {
        return this.delta;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public float getMaxZoomScale() {
        return this.maxZoomScale;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public float getMinZoomScale() {
        return this.minZoomScale;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public PointF getPan() {
        return this.pan;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public ICoreSpenSettingPenInfo getPenSettingInfo() {
        return this.penSettingInfo;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public ICoreSpenSettingRemoverInfo getRemoverSettingInfo() {
        return this.removerSettingInfo;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public int getToolTypeAction(int toolType) {
        return 0;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    /* JADX INFO: renamed from: getView, reason: from getter */
    public View getEmptyView() {
        return this.emptyView;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public float getZoomScale() {
        return this.zoomScale;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean isFocusable() {
        return this.emptyView.isFocusable();
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    /* JADX INFO: renamed from: isScrollable, reason: from getter */
    public boolean getIsScrollable() {
        return this.isScrollable;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    /* JADX INFO: renamed from: isToolTipEnabled, reason: from getter */
    public boolean getIsToolTipEnabled() {
        return this.isToolTipEnabled;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    /* JADX INFO: renamed from: isZoomable, reason: from getter */
    public boolean getIsZoomable() {
        return this.isZoomable;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean onTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void onTrimMemory(int level) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean requestFocus() {
        return this.emptyView.requestFocus();
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setColorPickerListener(SpenColorPickerListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setColorTheme(int theme) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY, boolean includeInPage) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentBackgroundColor(int color) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentMatrix(Matrix matrix) {
        this.contentMatrix = matrix;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentRect(float left, float top, float right, float bottom) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentScale(float scale) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContentTransparentBackgroundImage(Bitmap bitmap, int gravity, int tileMode) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setContextMenuListener(SpenContextMenuListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setConvertStrokeToShapeListener(SpenConvertStrokeToShapeListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setDarkMode(boolean isDarkMode) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setDelta(PointF pointF) {
        this.delta = pointF;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setDocument(ICoreSpenWritingDocument document) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setEdgeEffectEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setFocusable(boolean z9) {
        this.emptyView.setFocusable(z9);
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setFrontBufferRenderingCaptureWindow(Window window) {
        AbstractC6405j.m14278f(window, "window");
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setFrontBufferRenderingEnabled(boolean enabled) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setHapticSoundEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setHighlighterAdvancedBlendingEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setHighlighterBlendThemeMode(int mode) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setHoldLongPressEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setHoverScrollEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setInputMethodServiceInkWindowMode(boolean enabled) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setIntersectSelection(boolean intersect) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setLongPressEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setMargin(float left, float top, float right, float bottom) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setMaxZoomScale(float scale) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean setMinZoomScale(float scale) {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setPan(PointF pointF) {
        this.pan = pointF;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setPenSettingInfo(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo) {
        this.penSettingInfo = iCoreSpenSettingPenInfo;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setPreTouchListener(SpenTouchListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setPredictionEnabled(boolean enable) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setRemoverListener(SpenRemoverListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setRemoverSettingInfo(ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfo) {
        this.removerSettingInfo = iCoreSpenSettingRemoverInfo;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setScrollable(boolean z9) {
        this.isScrollable = z9;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setSelectionType(int type) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setSoftInputListener(SpenSoftInputListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setStretchContentSize(boolean enable, int width, int height) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setStrokeToShapeEnabled(boolean enabled) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setToastActionListener(SpenToastActionListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setToolTipEnabled(boolean z9) {
        this.isToolTipEnabled = z9;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setToolTypeAction(int toolType, int action) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setTouchListener(SpenTouchListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setUnbufferedDispatchEnabled(boolean enable, boolean force) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setZoomListener(SpenZoomListener listener) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setZoomScale(float scale, float pivotX, float pivotY) {
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setZoomable(boolean z9) {
        this.isZoomable = z9;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public boolean startReplay() {
        return false;
    }

    @Override // com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView
    public void setPredictionEnabled(boolean enable, boolean force) {
    }
}
